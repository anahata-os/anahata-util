/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.io;

import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class AnahataSerializationUtils {
    public static final String HTTP_HEADER = "x-anahata-serialization";

    public static SerializationType readHeader(HttpServletRequest request) {
        SerializationType ret = null;
        String serialization = request.getHeader(HTTP_HEADER);
        if (serialization != null) {
            ret = SerializationType.valueOf(serialization);
        }
        return ret;
    }
}
