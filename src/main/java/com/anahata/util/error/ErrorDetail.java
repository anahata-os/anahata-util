package com.anahata.util.error;

import ch.qos.logback.classic.spi.ILoggingEvent;
import java.net.InetAddress;
import java.util.Date;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 * Error detail.
 * 
 * @author Robert Nagajek
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ErrorDetail {
    private Date created;
    
    private String username;
    
    private InetAddress ipAddress;
    
    private String message;
    
    private List<ILoggingEvent> events;
    
    private byte[] screenshot;
    
    private ErrorEnvironment errorEnv;
    
    private String device;
    
    public static class Builder {
        private ErrorDetail target;
        
        public Builder(String message) {
            Validate.notNull(message, "A message is required");
            target = new ErrorDetail();
            target.message = message;
        }
        
        public Builder created(Date created) {
            target.created = created;
            return this;
        }
        
        public Builder username(String username) {
            Validate.notNull(username);
            target.username = username;
            return this;
        }
        
        public Builder ipAddress(InetAddress ipAddress) {
            Validate.notNull(ipAddress);
            target.ipAddress = ipAddress;
            return this;
        }
        
        public Builder events(List<ILoggingEvent> events) {
            Validate.notNull(events);
            target.events = events;
            return this;
        }
        
        public Builder screenshot(byte[] screenshot) {
            Validate.notNull(screenshot);
            target.screenshot = screenshot;
            return this;
        }
        
        public Builder errorEnv(ErrorEnvironment errorEnv) {
            Validate.notNull(errorEnv);
            target.errorEnv = errorEnv;
            return this;
        }
        
        public Builder device(String device) {
            Validate.notNull(device);
            target.device = device;
            return this;
        }
        
        public ErrorDetail build() {
            if (target.created == null) {
                target.created = new Date();
            }
            
            return target;
        }
    }
}
