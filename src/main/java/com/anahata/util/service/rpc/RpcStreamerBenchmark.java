/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.service.rpc;

import com.anahata.util.service.rpc.RpcStreamer.CompressionType;
import com.anahata.util.service.rpc.RpcStreamer.SerializationType;
import lombok.AllArgsConstructor;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor
public class RpcStreamerBenchmark {
    private RpcStreamer streamer;

    long fastest = Long.MAX_VALUE;

    private String fastestDesc = "";

    private long smallest = Long.MAX_VALUE;

    private String smallestDesc = "";

    private Object test;

    private long smallestTime;

    private long fastestSize;

    public RpcStreamerBenchmark(RpcStreamer streamer, Object test) {
        this.streamer = streamer;
        this.test = test;

    }

    public void run() {
        fastest = Long.MAX_VALUE;
        fastestDesc = "";
        smallest = Long.MAX_VALUE;
        smallestDesc = "";

        for (SerializationType st : SerializationType.values()) {
            for (CompressionType ct : CompressionType.values()) {

                streamer.setSerializationType(st);
                streamer.setCompressionType(ct);
                try {
                    long singleTs = System.currentTimeMillis();
                    byte[] b = streamer.serializeCompress(test);
                    singleTs = System.currentTimeMillis() - singleTs;
                    //log.debug(streamer + " took " + singleTs);
                    if (b.length < smallest) {
                        smallest = b.length;
                        smallestDesc = streamer.toString();
                        smallestTime = singleTs;
                    }
                    if (singleTs < fastest) {
                        fastest = singleTs;
                        fastestDesc = streamer.toString();
                        fastestSize = b.length;
                    }

                } catch (Exception e) {
                    System.out.println("Could not ser/unser: " + streamer);
                    e.printStackTrace();
                }
            }
        }
    }

    @Override
    public String toString() {
        return "RpcStreamerBenchmark{" + "fastest=" + fastest + ", fastestDesc=" + fastestDesc + ", smallest=" + smallest + ", smallestDesc=" + smallestDesc + ", smallestTime=" + smallestTime + ", fastestSize=" + fastestSize + '}';
    }
}
