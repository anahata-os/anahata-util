/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.email;


import com.anahata.util.mime.MimeUtils;
import com.anahata.util.sysparam.OutgoingEmailConfig;
import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.activation.DataSource;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
public class OutgoingEmailService {

    private static final Pattern IMAGE_SRC_PATTERN = Pattern.compile("<IMG\\s.*SRC=\".+\\.....?\"", Pattern.CASE_INSENSITIVE);
    
    @Getter
    @Setter(AccessLevel.PROTECTED)
    private OutgoingEmailConfig config;
    
    public void sendEmail(String subject, String body, String to) throws EmailException {
        sendEmail(subject, body, to, null);
    }
    public void sendEmail(String subject, String body, String to, File imageDir) throws EmailException {
        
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
        if (!StringUtils.isEmpty(getConfig().getTo())) {
            email.addTo(getConfig().getTo());
            //System.out.println("Message body: " + body);
            //email.setMsg(body + "\n\n\nMessage would have been delivered to: " + to);        
        } else {
            email.addTo(to);
        }
        
        if (imageDir != null) {
            
            Matcher m = IMAGE_SRC_PATTERN.matcher(body);
            while (m.find()) {
                String substring = body.substring(m.start(), m.end());
                int fileNameStart = StringUtils.indexOfIgnoreCase(substring, "SRC=\"") + 5;
                int fileNameEnd = StringUtils.indexOfIgnoreCase(substring, "\"", fileNameStart);
                String fileName = substring.substring(fileNameStart, fileNameEnd);                
                File image = new File(imageDir, fileName);                                
                String cid = email.embed(image);
                log.debug("Embedding image:{} with cid:{} ", image, cid);
                String replaced=substring.substring(0,fileNameStart) + "cid:" + cid + "\"";
                body = body.replace(substring, replaced);
            }
        }
        
        email.setHtmlMsg(body);
        email.send();
    }
    
}
