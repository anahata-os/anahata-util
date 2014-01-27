package com.anahata.util.rpc;
/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

import com.anahata.util.cdi.Cdi;
import com.anahata.util.config.OutgoingEmailConfig;
import com.anahata.util.transport.rpc.RpcStreamer;
import com.anahata.util.transport.rpc.RpcStreamer.CompressionType;
import com.anahata.util.transport.rpc.RpcStreamer.SerializationType;
import com.anahata.util.populate.PopulateUtils;
import com.anahata.util.transport.rpc.Rpc;
import com.anahata.util.transport.rpc.RpcStreamerBenchmark;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.*;
import org.apache.commons.compress.compressors.CompressorStreamFactory;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Ignore;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Ignore
public class RpcStreamTest {
    public RpcStreamTest() {
    }

    @Test
    public void testCompressUncompress() throws Exception {

        RpcStreamer streamer = Cdi.get(RpcStreamer.class);

        Random r = new Random();
        byte[] source = new byte[1024];
        for (byte b : source) {
            b = (byte)r.nextInt(255);
        }


        for (CompressionType ct : CompressionType.values()) {
            streamer.setCompressionType(ct);
            try {
                byte[] compressed = streamer.compress(source);
                byte[] decompressed = streamer.uncompress(compressed);
                boolean equalsArrays = Arrays.equals(source, decompressed);
                assertTrue(equalsArrays);
            } catch (Exception e) {
                System.out.println("Could not ser/unser: " + streamer);
                e.printStackTrace();
            }
        }

    }

    @Test
    public void testPerformance() throws Exception {

        List l = new ArrayList();
        for (int i = 0; i < 1000; i++) {
            Object data = PopulateUtils.newInstanceMockFields(TestClass.class, UUID.randomUUID().toString());
            l.add(data);
        }

        RpcStreamer streamer = new RpcStreamer();
        RpcStreamerBenchmark bm = new RpcStreamerBenchmark(streamer, l);
        bm.run();
        System.out.println(bm);
        bm.run();
        System.out.println(bm);
    }

    public static class TestClass implements Serializable {
        public String s1;

        public String s2;

        public Long l1;
    }
}
