package com.anahata.util.error;

import ch.qos.logback.classic.spi.ILoggingEvent;
import com.anahata.util.sysparam.AnahataUtilConfig;
import java.io.Serializable;
import java.util.Date;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import org.apache.commons.lang3.Validate;
import org.apache.commons.mail.EmailException;
import org.apache.commons.mail.HtmlEmail;

/**
 * Manage recording application errors by sending an email.
 * 
 * @author Robert Nagajek
 */
@ApplicationScoped
public class ErrorServiceEmail implements ErrorService, Serializable {
    @Inject
    private AnahataUtilConfig config;
    
    @Override
    public void lodge(ErrorDetail error) throws ErrorLodgementException {
        Validate.notNull(error, "error is required");
        
        try {
            HtmlEmail email = new HtmlEmail();
            email.setHostName(config.getErrorEmailHost());
            email.setSmtpPort(config.getErrorEmailSmtpPort());
            email.setAuthentication(config.getErrorEmailUser(), config.getErrorEmailPassword());
            email.setSSLOnConnect(true);
            email.setFrom(config.getErrorEmailFrom());
            email.setSubject(error.getMessage());
            
            StringBuilder sb = new StringBuilder("Error encountered. Details:<br/><br/>");
            sb.append("<table>");
            row(sb, "Device", error.getDevice());
            row(sb, "Environment", error.getErrorEnv().toString());
            row(sb, "Date/Time", error.getCreated().toString());
            row(sb, "User", error.getUsername());
            
            if (error.getIpAddress() != null) {
                row(sb, "IP Address", error.getIpAddress().getHostAddress());
            }
            
            sb.append("</table>");
            sb.append("<br/>");
            sb.append("<table>");
            
            if (error.getEvents() != null) {
                for (ILoggingEvent event : error.getEvents()) {
                    sb.append("<tr>");
                    cell(sb, new Date(event.getTimeStamp()).toString());
                    cell(sb, event.getLevel().toString());
                    cell(sb, event.getLoggerName());
                    cell(sb, event.getFormattedMessage());
                    sb.append("</tr>");
                }
            }
            
            sb.append("</table>");
            email.setMsg(sb.toString());
            email.addTo(config.getErrorEmailTo());
            email.send();
        } catch (EmailException e) {
            throw new ErrorLodgementException(e);
        }
    }
    
    private void row(StringBuilder sb, String label, String value) {
        sb.append("<tr>");
        cell(sb, label);
        cell(sb, value);
        sb.append("</tr>");
    }
    
    private void cell(StringBuilder sb, String value) {
        sb.append("<td>").append(value).append("</td>");
    }
}
