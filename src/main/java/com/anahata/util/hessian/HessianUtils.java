/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.hessian;

import com.caucho.hessian.io.Hessian2Input;
import com.caucho.hessian.io.Hessian2Output;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/**
 * Utility classes related to hessian.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class HessianUtils {
    public static byte[] serialize(Object data) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        Hessian2Output out = new Hessian2Output(bos);
        out.startMessage();
        out.writeObject(data);
        out.completeMessage();
        out.close();
        return bos.toByteArray();
    }

    public static Object deSerialize(byte[] data) throws IOException {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        Hessian2Input in = new Hessian2Input(bis);
        in.startMessage();
        Object ret = in.readObject();
        in.completeMessage();
        in.close();
        return ret;
    }

    public static long getDataSize(Object... data) {
        if (data == null) {
            return 0;
        }
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            Hessian2Output out = new Hessian2Output(bos);
            out.startMessage();
            for (Object item : data) {
                out.writeObject(item);
            }
            out.completeMessage();
            out.close();
            return bos.toByteArray().length;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
