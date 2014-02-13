/*
 *  Copyright © - 2014 Anahata Technologies.
 */
package com.anahata.util.transport.rpc.client.impl;

import com.anahata.util.application.JWSUtils;
import com.anahata.util.transport.rpc.client.RpcClientTransport;
import com.anahata.util.transport.rpc.RpcStreamer;
import java.io.IOException;
import java.net.URL;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.registry.infomodel.User;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.httpclient.HttpStatus;

import org.apache.http.HttpHost;
import org.apache.http.StatusLine;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.AuthCache;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.auth.BasicScheme;
import org.apache.http.impl.client.*;
import org.apache.http.protocol.HttpContext;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@ApplicationScoped
@Slf4j
public class CommonsRpcClientTransport implements RpcClientTransport {

    @Inject
    private JWSUtils jwsUtils;

    @Inject
    private RpcStreamer streamer;

    @Getter
    private CloseableHttpClient httpClient;

    @Getter
    private HttpHost targetHost;

    @Setter
    @Getter
    private CredentialsProvider credentialsProvider;

    @PostConstruct
    public void init() {
        targetHost = new HttpHost(jwsUtils.getApplicationHost(), jwsUtils.getApplicationPort(),
                jwsUtils.getApplicationProtocol());
        httpClient = HttpClients.custom().setMaxConnPerRoute(10)/*.setRetryHandler(new HttpRequestRetryHandler() {
                 @Override
                 public boolean retryRequest(IOException exception, int executionCount, HttpContext context) {
                 log.info("Retrying request " + exception + " count " + executionCount + " ctx=" + context);
                 return true;
                 }
                 }).*/.build();
    }

    public CloseableHttpResponse execute(HttpUriRequest method) throws IOException {
        log.debug("executing {}", method);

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
            credentialsProvider.clear();
            return execute(method);
        }
        return resp;
    }

    @Override
    public Object sendReceive(URL url, byte[] data) throws Exception {
        HttpPost post = new HttpPost(url.toURI());
        post.setEntity(new ByteArrayEntity(data));
        try (CloseableHttpResponse res = execute(post)) {
            StatusLine sl = res.getStatusLine();
            if (sl.getStatusCode() == HttpStatus.SC_OK) {
                return streamer.receive(res.getEntity().getContent());
            } else {
                throw new Exception(
                        "Server retured " + sl.getStatusCode() + " " + sl.getReasonPhrase() + " for url" + url);
            }
        }
    }

}
