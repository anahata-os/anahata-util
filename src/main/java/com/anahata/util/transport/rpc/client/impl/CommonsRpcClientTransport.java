/*
 *  Copyright © - 2014 Anahata Technologies.
 */
package com.anahata.util.transport.rpc.client.impl;

import com.anahata.util.application.JWSUtils;
import com.anahata.util.transport.rpc.Rpc;
import com.anahata.util.transport.rpc.client.RpcClientTransport;
import com.anahata.util.transport.rpc.client.RpcClientTransport;
import com.anahata.util.transport.rpc.RpcStreamer;
import com.anahata.util.transport.rpc.RpcStreamer;
import java.io.IOException;
import java.net.URL;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import lombok.Getter;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.http.HttpHost;
import org.apache.http.client.AuthCache;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.BasicAuthCache;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.SystemDefaultCredentialsProvider;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@ApplicationScoped
public class CommonsRpcClientTransport implements RpcClientTransport {

    @Inject
    private JWSUtils jwsUtils;

    @Inject
    private RpcStreamer streamer;

    @Getter
    private CloseableHttpClient httpClient;

    @Getter
    private HttpHost targetHost;

    @Getter
    private HttpClientContext context;

    @PostConstruct
    public void init() {
        targetHost = new HttpHost(jwsUtils.getApplicationHost(), jwsUtils.getApplicationPort(),
                jwsUtils.getApplicationProtocol());
        httpClient = HttpClientBuilder.create().build();
        // Create AuthCache instance
        AuthCache authCache = new BasicAuthCache();

        context = HttpClientContext.create();
        context.setCredentialsProvider(new SystemDefaultCredentialsProvider());
        context.setAuthCache(authCache);
    }

    public CloseableHttpResponse execute(HttpUriRequest method) throws IOException {
        return getHttpClient().execute(method, getContext());
    }

    @Override
    public Object sendReceive(URL url, byte[] data) throws Exception {
        HttpPost post = new HttpPost(url.toURI());
        post.setEntity(new ByteArrayEntity(data));
        try (CloseableHttpResponse res = execute(post)) {
            org.apache.http.StatusLine sl = res.getStatusLine();
            if (sl.getStatusCode() == HttpStatus.SC_OK) {
                return streamer.receive(res.getEntity().getContent());
            } else {
                throw new Exception(
                        "Server retured " + sl.getStatusCode() + " " + sl.getReasonPhrase() + " for url" + url);
            }
        }
    }

}
