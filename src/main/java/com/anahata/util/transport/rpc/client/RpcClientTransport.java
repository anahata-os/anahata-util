/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.transport.rpc.client;

import com.anahata.util.transport.rpc.Rpc;
import com.anahata.util.transport.rpc.RpcStreamer;
import java.io.InputStream;
import java.net.URL;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public interface RpcClientTransport {
    public Object sendReceive(RpcStreamer streamer, URL url, Rpc req) throws Exception;
}
