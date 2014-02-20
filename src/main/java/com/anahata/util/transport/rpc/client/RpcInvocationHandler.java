/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.transport.rpc.client;

import com.anahata.util.transport.rpc.client.RpcClientTransport;
import com.anahata.util.cdi.Cdi;
import com.anahata.util.transport.rpc.RcpError;
import com.anahata.util.transport.rpc.Rpc;
import com.anahata.util.transport.rpc.RpcException;
import com.anahata.util.transport.rpc.RpcStreamer;
import java.io.DataOutputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.net.*;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.StatusLine;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.CloseableHttpClient;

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

    private RpcClientTransport transport;

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        if (method.getDeclaringClass().equals(Object.class)) {
            return method.invoke(this, args);
        }
        Rpc req = new Rpc(clazz, method, args);

        RpcStreamer streamer = Cdi.get(RpcStreamer.class);

        byte[] serializedCompressed = streamer.serializeCompress(req);

        Object resp = transport.sendReceive(streamer, url, serializedCompressed);

        if (resp instanceof RcpError) {
            ((RcpError)resp).doThrow();
        }

        return resp;
    }
}
