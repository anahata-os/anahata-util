/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.email;

import com.anahata.util.mime.MimeUtils;
import com.anahata.util.sysparam.OutgoingEmailConfig;
import java.io.*;
import java.util.HashMap;
import java.util.Map;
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
import org.apache.commons.mail.EmailAttachment;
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
    private static final Pattern IMAGE_SRC_PATTERN = Pattern.compile("<IMG\\s.*SRC=\".+\\.....?\"",
            Pattern.CASE_INSENSITIVE);

    @Getter
    @Setter(AccessLevel.PROTECTED)
    private OutgoingEmailConfig config;

    /**
     * Sends an email.
     * 
     * @param subject the email subject.
     * @param body the email body.
     * @param to the to address.
     * @throws EmailException 
     */
    public void sendEmail(String subject, String body, String to) throws EmailException {        
        sendEmail(subject, body, to, null, null);
    }

    /**
     * Sends an image replacing embedding images referenced in the email body.
     * 
     * @param subject the email subject
     * @param body the email body
     * @param to the to address
     * @param imageDir the directory containining the images referenced in the email body
     * @param attachments the attachments. optional.
     * @throws EmailException 
     */
    public void sendEmail(String subject, String body, String to, File imageDir, ByteArrayAttachment... attachments) throws EmailException {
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
        } else {
            email.addTo(to);
        }
        
        if (!StringUtils.isEmpty((getConfig().getCc()))) {
            email.addCc(getConfig().getCc());
        }
        if (!StringUtils.isEmpty((getConfig().getBcc()))) {
            email.addBcc(getConfig().getBcc());
        }

        if (imageDir != null) {

            Matcher m = IMAGE_SRC_PATTERN.matcher(body);
            Map<String, String> replacements = new HashMap<>();
            while (m.find()) {
                String substring = body.substring(m.start(), m.end());
                int fileNameStart = StringUtils.indexOfIgnoreCase(substring, "SRC=\"") + 5;
                int fileNameEnd = StringUtils.indexOfIgnoreCase(substring, "\"", fileNameStart);
                String fileName = substring.substring(fileNameStart, fileNameEnd);
                File image = new File(imageDir, fileName);
                log.debug("Embedding image:{} with fileName:{} ", image, fileName);
                String cid = email.embed(image);
                String replacement = substring.substring(0, fileNameStart) + "cid:" + cid + "\"";
                replacements.put(substring, replacement);
            }
            
            for (String key: replacements.keySet()) {
                body = body.replace(key, replacements.get(key));
            }
            
        }

        email.setHtmlMsg(body);
        
        for (final ByteArrayAttachment attachment: attachments) {            
            email.attach(new DataSource() {
                @Override
                public InputStream getInputStream() throws IOException {
                    return new ByteArrayInputStream(attachment.getData());
                }

                @Override
                public OutputStream getOutputStream() throws IOException {
                    throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
                }

                @Override
                public String getContentType() {
                    try {
                        return MimeUtils.getMimeType(attachment.getData(), attachment.getName());
                    } catch (Exception e) {
                        log.error("Error computing attachments mime type", e);
                        throw new RuntimeException(e);
                    }
                }

                @Override
                public String getName() {
                    return attachment.getName();
                }
            }, attachment.getName(), "");
        }
        
        email.send();
    }
    
}
