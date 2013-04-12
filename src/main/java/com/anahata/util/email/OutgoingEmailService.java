/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.email;


import com.anahata.util.sysparam.OutgoingEmailConfig;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.mail.EmailException;
import org.apache.commons.mail.HtmlEmail;

/**
 * Email delivery methods.
 * 
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@NoArgsConstructor
@AllArgsConstructor
public class OutgoingEmailService {

    @Getter
    @Setter(AccessLevel.PROTECTED)
    private OutgoingEmailConfig config;
            
    public void sendEmail(String subject, String body, String to) throws EmailException {
        HtmlEmail email = new HtmlEmail();
        email.setHostName(getConfig().getHost());
        email.setSmtpPort(getConfig().getPort());
        email.setAuthentication(getConfig().getUser(), getConfig().getPassword());
        email.setSSLOnConnect(getConfig().isSsl());
        email.setFrom(getConfig().getFrom());
        if (getConfig().getSubject() != null) {
            subject = String.format(getConfig().getSubject(), subject);
        }
        email.setSubject(subject);
        email.setMsg(body);
        if (!StringUtils.isEmpty(getConfig().getTo())) {
            email.addTo(getConfig().getTo());
            //System.out.println("Message body: " + body);
            //email.setMsg(body + "\n\n\nMessage would have been delivered to: " + to);        
        } else {
            email.addTo(to);
        }
        email.send();
    }
    
}
