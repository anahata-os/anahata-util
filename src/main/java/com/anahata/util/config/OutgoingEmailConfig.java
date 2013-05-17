package com.anahata.util.config;

import com.anahata.util.props.StructuredProperties;
import java.util.Properties;
import lombok.Getter;
import org.apache.commons.lang3.Validate;

/**
 * Configuration for sending emails. Requires the following properties to be passed to the constructor:
 *
 * <ul>
 *   <li>host</li>
 *   <li>port</li>
 *   <li>ssl</li>
 *   <li>user</li>
 *   <li>password</li>
 *   <li>from</li>
 *   <li>to</li>
 *   <li>cc</li>
 *   <li>subject</li>
 * </ul>
 *
 * @author Pablo Rodriguez <pablo@anahata-it.com.au>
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
     * @param props  The properties. Required.
     * @param prefix the prefix the property names start with.
     * @throws NullPointerException If props is null.
     */
    public OutgoingEmailConfig(Properties props, String prefix) {
        Validate.notNull(props);
        StructuredProperties sprops = new StructuredProperties(props, prefix);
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
