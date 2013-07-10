/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.hessian;

import com.caucho.hessian.io.Hessian2Output;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/**
 * Utility classes related to hessian.
 * 
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class HessianUtils {
    public static long getDataSize(Object... data) throws IOException {
        if (data == null) {
            return 0;
        }
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        Hessian2Output out = new Hessian2Output(bos);
        out.startMessage();        
        for (Object item: data) {            
            out.writeObject(item);    
        }
        out.completeMessage();
        out.close();
        return bos.toByteArray().length;
    }
}
