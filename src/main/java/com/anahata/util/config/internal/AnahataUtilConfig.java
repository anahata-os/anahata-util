package com.anahata.util.config.internal;

import com.anahata.util.io.CompressionType;
import com.anahata.util.io.SerializationType;
import com.anahata.util.props.StructuredProperties;
import com.anahata.util.transport.TransportLayer;
import java.io.Serializable;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import lombok.Getter;

/**
 * Configuration for anahata-util. Currently has no items.
 *
 * @author Robert Nagajek
 */
@ApplicationScoped
public class AnahataUtilConfig implements Serializable {
    @Inject
    private ApplicationPropertiesFactory appProps;

    @Getter
    private String nonJwsApplicationUrl;

    @Getter
    private boolean autoLogin;
    
    @Getter
    private String autoLoginUser;

    @Getter
    private String autoLoginPassword;
    
    @Getter
    private TransportLayer transportLayer;

    @Getter
    private CompressionType rpcCompression;

    @Getter
    private SerializationType rpcSerialization;

    @Getter
    private String ejbTransportModuleName;

    @Getter
    private boolean transportLogging;

    @Getter
    private int jmsPort;

    @PostConstruct
    void postConstruct() {
        final StructuredProperties props = new StructuredProperties(appProps.getAppProperties(),
                AnahataUtilConstants.ANAHATA_UTIL_PROPS_PREFIX);
        nonJwsApplicationUrl = props.getString("nonjws.application.url", null);
        autoLogin = props.getBoolean("security.autologin", false);
        autoLoginUser = props.getString("security.autologin.user", null);
        autoLoginPassword = props.getString("security.autologin.password", null);
        transportLayer = props.getEnum(TransportLayer.class, "transport.layer", TransportLayer.RPC);

        rpcCompression = props.getEnum(CompressionType.class, "transport.layer.rpc.compression", CompressionType.XZ);
        rpcSerialization = props.getEnum(SerializationType.class, "transport.layer.rpc.serialization",
                SerializationType.KRYO);
        jmsPort = props.getInteger("transport.jms.port", 7676);
        ejbTransportModuleName = props.getString("transport.layer.ejb.module.name", null);

        transportLogging = props.getBoolean("transport.logging", false);
    }
}
