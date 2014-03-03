/*
 *  Copyright © - 2014 Anahata Technologies.
 */
package com.anahata.util.transport.rpc.client.impl;

import com.anahata.util.application.JWSUtils;
import com.anahata.util.io.AnahataCompressionUtils;
import com.anahata.util.io.AnahataSerializationUtils;
import com.anahata.util.transport.rpc.Rpc;
import com.anahata.util.transport.rpc.client.RpcClientTransport;
import com.anahata.util.transport.rpc.RpcStreamer;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Instance;
import javax.inject.Inject;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.httpclient.HttpStatus;

import org.apache.http.HttpHost;
import org.apache.http.StatusLine;
import org.apache.http.client.AuthCache;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.entity.InputStreamEntity;
import org.apache.http.impl.auth.BasicScheme;
import org.apache.http.impl.client.*;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@ApplicationScoped
@Slf4j
public class CommonsRpcClientTransport implements RpcClientTransport {

    @Inject
    private JWSUtils jwsUtils;

    @Getter
    private CloseableHttpClient httpClient;

    @Getter
    private HttpHost targetHost;

    @Inject
    @RpcCredentialsProvider
    private Instance<CredentialsProvider> credentialsProviderFactory;

    @PostConstruct
    public void init() {
        targetHost = new HttpHost(jwsUtils.getApplicationHost(), jwsUtils.getApplicationPort(),
                jwsUtils.getApplicationProtocol());
        httpClient = HttpClients.custom().setMaxConnPerRoute(20).build();
    }

    public CloseableHttpResponse execute(HttpUriRequest method) throws IOException {
        log.trace("executing {}", method);

        CredentialsProvider credentialsProvider = credentialsProviderFactory.isUnsatisfied() ? null : credentialsProviderFactory.get();
        if (credentialsProvider == null) {
            log.info("No credentials provider found via CDI @RpcCredentialsProvider");
        }
        //preemtpive auth
        AuthCache authCache = new BasicAuthCache();
        BasicScheme basicAuth = new BasicScheme();
        authCache.put(targetHost, basicAuth);
        HttpClientContext context = HttpClientContext.create();
        context.setCredentialsProvider(credentialsProvider);
        context.setAuthCache(authCache);
        context.getAuthCache().put(targetHost, basicAuth);

        CloseableHttpResponse resp = getHttpClient().execute(method, context);
        StatusLine sl = resp.getStatusLine();
        if (sl.getStatusCode() == HttpStatus.SC_UNAUTHORIZED) {
            resp.close();
            if (credentialsProvider != null) {
                credentialsProvider.clear();
                return execute(method);
            } else {
                throw new IOException("HTTP Unauthorized and no credentials provider has been set on" + this);
            }
        }
        return resp;
    }

    @Override
    public Object sendReceive(RpcStreamer streamer, URL url, Rpc req) throws Exception {
        //InputStream is = streamer.streamToInputStream(req);
        byte[] barr = streamer.stream(req);
        HttpPost post = new HttpPost(url.toURI());
        post.setEntity(new ByteArrayEntity(barr));
        post.addHeader(AnahataCompressionUtils.HEADER, streamer.getCompressionType().name());
        post.addHeader(AnahataSerializationUtils.HEADER, streamer.getSerializationType().name());
        try (CloseableHttpResponse res = execute(post)) {
            StatusLine sl = res.getStatusLine();
            if (sl.getStatusCode() == HttpStatus.SC_OK) {
                return streamer.receiveStreaming(res.getEntity().getContent());
            } else {
                throw new Exception(
                        "Server retured " + sl.getStatusCode() + " " + sl.getReasonPhrase() + " for url" + url);
            }
        }
    }

}
