package com.anahata.util.sysparam;

import com.anahata.util.props.StructuredProperties;
import java.util.Properties;
import lombok.Getter;
import org.apache.commons.lang3.Validate;

/**
 * Basic Configuration for sending emails.
 * 
 * <ul>
 *   <li>host</li>
 *   <li>smtpport</li>
 *   <li>ssl</li>
 *   <li>user</li>
 *   <li>password</li>
 *   <li>from</li>
 *   <li>to</li>
 
 * </ul>
 *
 * @author Pablo Rodriguez
 */
@Getter
public class OutgoingEmailConfig {
    
    private String host;

    private int port;
    
    private boolean ssl;

    private String user;

    private String password;
    
    private String subject;

    private String from;

    private String to;
    
    private String cc;
    
    private String bcc;
    
    
    /**
     * Construct with properties, which are required.
     * 
     * @param props The properties. Required.
     * @param preffix the preffix the property names start with.
     * @throws NullPointerException If props is null.
     */
    public OutgoingEmailConfig(Properties props, String preffix) {
        Validate.notNull(props);
        StructuredProperties sprops = new StructuredProperties(props, preffix);
        host = sprops.getString("host");
        port = sprops.getInteger("port");
        ssl = sprops.getBoolean("ssl");
        user = sprops.getString("user");
        password = sprops.getString("password");
        from = sprops.getString("from");
        to = sprops.getString("to");
        cc = sprops.getString("cc");
        subject = sprops.getString("subject");
    }
    
}
