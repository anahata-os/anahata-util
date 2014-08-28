/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.io;

import javax.jms.JMSException;
import javax.jms.Message;
import javax.servlet.http.HttpServletRequest;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AnahataSerializationUtils {
    public static final String HEADER = "AnahataSerialization";

    public static SerializationType readHeader(HttpServletRequest request) {
        return parse(request.getHeader(HEADER));
    }

    public static SerializationType readHeader(Message message) throws JMSException {
        return parse(message.getStringProperty(HEADER));
    }

    public static SerializationType parse(String serialization) {
        SerializationType ret = null;
        if (serialization != null) {
            ret = SerializationType.valueOf(serialization);
        }
        return ret;
    }
}
