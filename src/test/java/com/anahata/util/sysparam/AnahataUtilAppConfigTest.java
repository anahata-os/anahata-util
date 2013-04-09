package com.anahata.util.sysparam;

import com.anahata.util.env.ApplicationEnvironment;
import java.util.Properties;
import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Unit tests for AnahataUtilAppConfig.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class AnahataUtilAppConfigTest {
    @Test
    public void testGetAppTitle() {
        final Properties props = makeProps("Yarayara", "1.2.3", "108", "20130409-1105", "yyyyMMdd-HHmm",
                ApplicationEnvironment.BUILD);
        AnahataUtilAppConfig config = new AnahataUtilAppConfig(props);
        assertEquals("BUILD Yarayara v1.2.3 b108", config.getAppTitle());
        
        // Test Beta for SNAPSHOT.
        
        props.put("application.version", "1.1.1-SNAPSHOT");
        config = new AnahataUtilAppConfig(props);
        assertEquals("BUILD Yarayara v1.1.1-Beta b108", config.getAppTitle());
        
        // Test drop last zero.
        
        props.put("application.version", "1.1.0");
        config = new AnahataUtilAppConfig(props);
        assertEquals("BUILD Yarayara v1.1 b108", config.getAppTitle());
        
        // Test no env name or build number in prod.
        
        props.put("application.environment", ApplicationEnvironment.PROD.name());
        config = new AnahataUtilAppConfig(props);
        assertEquals("Yarayara v1.1", config.getAppTitle());
    }
    
    private Properties makeProps(String appName, String version, String buildNumber, String buildTimestamp,
            String buildTimestampFormat, ApplicationEnvironment env) {
        Properties props = new Properties();
        props.put("application.name", appName);
        props.put("application.version", version);
        props.put("application.build.number", buildNumber);
        props.put("application.build.timestamp", buildTimestamp);
        props.put("application.build.timestamp.format", buildTimestampFormat);
        props.put("application.environment", env.name());
        return props;
    }
}
