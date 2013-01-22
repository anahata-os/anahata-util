package com.anahata.util.error;

import ch.qos.logback.classic.spi.ILoggingEvent;
import com.anahata.util.env.ApplicationEnvironment;
import java.net.InetAddress;
import java.util.Date;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.lang3.Validate;

/**
 * Error detail.
 * 
 * @author Robert Nagajek
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ErrorDetail {
    private String applicationName;
    
    private String applicationVersion;
    
    private Date created;
    
    private String username;
    
    private InetAddress ipAddress;
    
    private String message;
    
    private List<ILoggingEvent> events;
    
    private byte[] screenshot;
    
    private ApplicationEnvironment applicationEnv;
    
    private String device;
    
    private Throwable throwable;
    
    // The attributes below are user modifable.
    
    @Setter
    private String userComments = null;
    
    @Setter
    private boolean sendScreenshot = true;
    
    /**
     * Returns true if a screenshot can be sent. This is the case when a screenshot is present and the user has
     * indicated that it can be sent.
     * 
     * @return true if it can be sent, false if not.
     */
    public boolean canSendScreenshot() {
        return screenshot != null && sendScreenshot;
    }
    
    public static class Builder {
        private ErrorDetail target = new ErrorDetail();
        
        public Builder applicationName(String applicationName) {
            target.applicationName = applicationName;
            return this;
        }
        
        public Builder applicationVersion(String applicationVersion) {
            target.applicationVersion = applicationVersion;
            return this;
        }
        
        public Builder message(String message) {
            target.message = message;
            return this;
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
        
        public Builder applicationEnv(ApplicationEnvironment applicationEnv) {
            Validate.notNull(applicationEnv);
            target.applicationEnv = applicationEnv;
            return this;
        }
        
        public Builder device(String device) {
            Validate.notNull(device);
            target.device = device;
            return this;
        }
        
        public Builder userComments(String userComments) {
            Validate.notNull(userComments);
            target.userComments = userComments;
            return this;
        }
        
        public Builder throwable(Throwable throwable) {
            Validate.notNull(throwable);
            target.throwable = throwable;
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
