/*
 * Copyright 2016 Anahata.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.anahata.util.jms;

import java.util.Enumeration;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Convenience JMS methods.
 * 
 * @author pablo
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AnahataJmsUtils {
    
    /**
     * Converts the properties of a jms message to string.
     * @param message
     * @return
     * @throws JMSException 
     */
    public static String propertiesToString(Message message) throws JMSException {
        StringBuilder sb = new StringBuilder();
        Enumeration<String> e = message.getPropertyNames();        
        boolean first = true;
        while (e.hasMoreElements()) {
            if (!first) {
                sb.append("\n");
            }
            String pn = e.nextElement();
            sb.append(pn).append("=").append(message.getStringProperty(pn));            
        }
        return sb.toString();
    }
}
