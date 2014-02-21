/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.transport.rpc.client.impl;

import com.anahata.util.io.AnahataCompressionUtils;
import com.anahata.util.io.AnahataSerializationUtils;
import com.anahata.util.transport.rpc.client.RpcClientTransport;
import com.anahata.util.transport.rpc.RpcException;
import com.anahata.util.transport.rpc.RpcStreamer;
import java.io.DataOutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@ApplicationScoped
@Slf4j
public class JavaSeRpcClientTransport implements RpcClientTransport {

    @Override
    public Object sendReceive(RpcStreamer streamer, URL url, byte[] rpc) throws Exception {
        log.trace("Preparing post of {}", rpc);

        Object ret;
        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection)url.openConnection();
        } catch (ConnectException e) {
            throw new RpcException("Exception connecting to " + url, e);
        }
        connection.setDoInput(true);
        connection.setDoOutput(true);
        connection.setRequestMethod("POST");
        log.trace("Setting Content-Length: {}", rpc.length);
        connection.addRequestProperty("Content-Length", String.valueOf(rpc.length));
        connection.addRequestProperty("Content-Type", "application/octet-stream");
        connection.addRequestProperty(AnahataCompressionUtils.HTTP_HEADER, streamer.getCompressionType().name());
        connection.addRequestProperty(AnahataSerializationUtils.HTTP_HEADER, streamer.getSerializationType().name());
        //connection.addRequestProperty("Content-Encoding", "...");
        connection.setAllowUserInteraction(true);
        try {
            connection.connect();
        } catch (Exception e) {
            throw new RpcException("Exception connecting to " + url, e);
        }

        try (DataOutputStream dstream = new DataOutputStream(connection.getOutputStream())) {
            dstream.write(rpc);
        }
        connection.getOutputStream().flush();

        log.trace("Connected to {} POSTed {} bytes", url, rpc);
        ret = streamer.receive(connection.getInputStream());
        connection.disconnect();

        return ret;
    }

}
