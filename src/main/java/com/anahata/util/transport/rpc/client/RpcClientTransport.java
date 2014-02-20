/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.transport.rpc.client;

import com.anahata.util.transport.rpc.RpcStreamer;
import java.net.URL;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public interface RpcClientTransport {
    public Object sendReceive(RpcStreamer streamer, URL url, byte[] rpc) throws Exception;
}
