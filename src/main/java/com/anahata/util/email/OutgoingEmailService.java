/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.email;

import com.anahata.util.mime.MimeUtils;
import com.anahata.util.config.OutgoingEmailConfig;
import com.sun.mail.smtp.SMTPSSLTransport;
import java.io.*;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.activation.CommandMap;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.activation.MailcapCommandMap;
import javax.mail.internet.MimeMessage;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.mail.EmailAttachment;
import org.apache.commons.mail.EmailException;
import org.apache.commons.mail.HtmlEmail;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.MultiPartEmail;
import org.apache.commons.mail.resolver.DataSourceBaseResolver;
import org.apache.commons.mail.resolver.DataSourceFileResolver;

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
     * @param from    the from email address. optional. if not provided will be taken from the config.
     * @param subject the email subject.
     * @param body    the email body.
     * @param to      the to address.
     * @throws EmailException
     */
    public void sendEmail(String from, String subject, String body, String to) throws EmailException {
        sendEmail(from, subject, body, to, null);
    }

    /**
     * Sends an image replacing embedding images referenced in the email body.
     *
     * @param from        the from email address. optional. if not provided will be taken from the config.
     * @param subject     the email subject
     * @param body        the email body
     * @param to          the to address
     * @param imageDir    the directory containining the images referenced in the email body
     * @param attachments the attachments. optional.
     * @throws EmailException
     */
    public void sendEmail(String from, String subject, String body, String to, final File imageDir,
            ByteArrayAttachment... attachments) throws EmailException {

        Class class1 = com.sun.mail.handlers.image_jpeg.class;
        Class class2 = SMTPSSLTransport.class;

        System.out.println(
                class1 + ".getProtectionDomain().getCodeSource().getLocation():" + class1.getProtectionDomain().getCodeSource().getLocation());
        System.out.println(
                class2 + ".getProtectionDomain().getCodeSource().getLocation():" + class2.getProtectionDomain().getCodeSource().getLocation());


        if (from == null) {
            from = getConfig().getFrom();
        }

        ImageHtmlEmail email = new ImageHtmlEmail();

        email.setDebug(
                true);
        if (imageDir
                != null) {
            email.setDataSourceResolver(new DataSourceBaseResolver() {
                @Override
                public DataSource resolve(String resourceLocation) throws IOException {
                    return resolve(resourceLocation, false);
                }

                @Override
                public DataSource resolve(String resourceLocation, boolean isLenient) throws IOException {
                    System.out.println("Looking for: " + resourceLocation);
                    File file = new File(imageDir, resourceLocation);
                    System.out.println("Found file: ");
                    return new FileDataSource(file);
                }
            });
        } else {
            log.debug("sendEmail will not attach images as imageDir was null");
        }

        email.setHostName(getConfig().getHost());
        email.setSmtpPort(getConfig().getPort());
        email.setAuthentication(getConfig().getUser(), getConfig().getPassword());
        email.setSSLOnConnect(getConfig().isSsl());
        email.setFrom(from);

        if (getConfig()
                .getSubject() != null) {
            subject = String.format(getConfig().getSubject(), subject);
        }

        email.setSubject(subject);

        if (!StringUtils.isEmpty(getConfig().getTo())) {
            email.addTo(getConfig().getTo());
        } else {
            email.addTo(to);
        }

        if (!StringUtils.isEmpty(
                (getConfig().getCc()))) {
            email.addCc(getConfig().getCc());
        }

        if (!StringUtils.isEmpty(
                (getConfig().getBcc()))) {
            email.addBcc(getConfig().getBcc());
        }

//        if (imageDir != null) {
//
//            Matcher m = IMAGE_SRC_PATTERN.matcher(body);
//            Map<String, String> replacements = new HashMap<>();
//            while (m.find()) {
//                //todo change to jsoup, mutch easier and cleaner
//                String substring = body.substring(m.start(), m.end());
//                int fileNameStart = StringUtils.indexOfIgnoreCase(substring, "SRC=\"") + 5;
//                int fileNameEnd = StringUtils.indexOfIgnoreCase(substring, "\"", fileNameStart);
//                String fileName = substring.substring(fileNameStart, fileNameEnd);
//                try {
//                    File image = new File(imageDir, fileName);
//                    log.debug("Embedding image:{} with fileName:{} ", image, fileName);
//                    String cid = email.embed(image);
//                    String replacement = substring.substring(0, fileNameStart) + "cid:" + cid + "\"";
//                    replacements.put(substring, replacement);
//                } catch (Exception e) {
//                    log.error("Exception embedding image in email. ", e);
//                }
//
//            }
//
//            for (String key : replacements.keySet()) {
//                body = body.replace(key, replacements.get(key));
//            }
//
//        }
        email.setHtmlMsg(body);

        log.debug(
                "Sending email: from={}, to={}, subject={}, attachments={}", email.getFromAddress(),
                email.getToAddresses(), email.getSubject(), attachments.length);

        log.debug(
                "Email body: {}", body);

        for (final ByteArrayAttachment attachment
                : attachments) {
            log.debug("Attaching {} size = {} ", attachment.getName(), FileUtils.byteCountToDisplaySize(
                    attachment.getData().length));
            email.attach(attachment, attachment.getName(), "");
        }

        email.send();

        MimeMessage mm = email.getMimeMessage();

        log.debug(
                "Email sent. from={}, to={}, subject={}, attachments={}",
                email.getFromAddress(),
                email.getToAddresses(), email.getSubject(), attachments.length);
    }
}
