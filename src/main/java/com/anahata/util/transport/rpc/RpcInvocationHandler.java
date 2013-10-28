/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.transport.rpc;

import com.anahata.util.cdi.Cdi;
import java.io.DataOutputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.net.*;
import javax.inject.Inject;
import lombok.AllArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.UsernamePasswordCredentials;
import org.apache.commons.httpclient.auth.AuthScope;
import org.apache.commons.httpclient.methods.ByteArrayRequestEntity;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.SerializationUtils;

/**
 * JDK proxy InvocationHandler for RPC calls.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor
@Slf4j
public class RpcInvocationHandler implements InvocationHandler {
    private URL url;

    private Class clazz;

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        if (method.getDeclaringClass().equals(Object.class)) {
            return method.invoke(this, args);
        }
        Rpc req = new Rpc(clazz, method, args);

        Object resp = sendReceive(url, req);

        if (resp instanceof RcpError) {
            ((RcpError)resp).doThrow();
        }

        return resp;
    }

    private Object sendReceive(URL url, Rpc rpc) throws Exception {

        log.trace("Preparing post of {}", rpc);

        RpcStreamer streamer = Cdi.get(RpcStreamer.class);
        Object ret;
        byte[] serializedCompressed = streamer.serializeCompress(rpc);
        streamer.serialize(rpc);
        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection)url.openConnection();
        } catch (ConnectException e) {
            throw new RpcException("Exception connecting to " + url, e);
        }
        connection.setDoInput(true);
        connection.setDoOutput(true);
        connection.setRequestMethod("POST");
        log.trace("Setting Content-Length: {}", serializedCompressed.length);
        connection.addRequestProperty("Content-Length", String.valueOf(serializedCompressed.length));
        connection.addRequestProperty("Content-Type", "application/octet-stream");
        //connection.addRequestProperty("Content-Encoding", "...");
        connection.setAllowUserInteraction(true);
        try {
            connection.connect();
        } catch (Exception e) {
            throw new RpcException("Exception connecting to " + url, e);
        }

        try (DataOutputStream dstream = new DataOutputStream(connection.getOutputStream())) {
            dstream.write(serializedCompressed);
        }
        connection.getOutputStream().flush();

        log.trace("Connected to {} POSTed {} bytes", url, serializedCompressed);
        ret = streamer.receive(connection.getInputStream());
        connection.disconnect();

        return ret;
    }
    //    public static byte[] postViaLegacyCommonsHttpClient(URL url, byte[] ser) throws Exception {
//
//        PostMethod post = new PostMethod(url.toString());
//        URLConnection.setDefaultAllowUserInteraction(true);
//        post.setRequestEntity(new ByteArrayRequestEntity(ser));
//        HttpClient client = new HttpClient();
//        client.getState().setCredentials(AuthScope.ANY, new UsernamePasswordCredentials("test", "123456"));
//        client.executeMethod(post);
//        byte[] ret = post.getResponseBody();
//        post.releaseConnection();
//        return ret;
//
//    }
}
