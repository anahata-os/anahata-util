/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.transport.rpc.client;

import com.anahata.util.transport.rpc.client.RpcClientTransport;
import com.anahata.util.cdi.Cdi;
import com.anahata.util.transport.rpc.RcpError;
import com.anahata.util.transport.rpc.Rpc;
import com.anahata.util.transport.rpc.RpcStreamer;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.net.*;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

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
        if (log.isTraceEnabled()) {
            log.trace("RpcInvocationHandler entry {} {}.{} with {} bytes of args data", method.getReturnType(),
                    method.getDeclaringClass().getSimpleName(),
                    method.getName());
        }

        if (method.getDeclaringClass().equals(Object.class)) {
            return method.invoke(this, args);
        }
        Rpc req = new Rpc(clazz, method, args);

        RpcStreamer streamer = Cdi.get(RpcStreamer.class);

        long ts = System.currentTimeMillis();
        Object resp = transport.sendReceive(streamer, url, req);
        ts = System.currentTimeMillis() - ts;
        log.debug("Full round trip for {} took {}", method, ts);

        if (resp instanceof RcpError) {
            ((RcpError)resp).doThrow();
        }

        return resp;
    }
}
