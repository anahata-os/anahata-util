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
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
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
import org.apache.commons.mail.*;
import org.apache.commons.mail.resolver.DataSourceBaseResolver;
import org.apache.commons.mail.resolver.DataSourceFileResolver;
import org.apache.tika.io.IOUtils;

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
     * Sends an image replacing embedding images referenced in the email body.
     *
     * TODO: This zippedContent input would be better of replaced bu the private inner class HtmlImageEmailContent
     *
     * @param from          the from email address. optional. if not provided will be taken from the config.
     * @param subject       the email subject
     * @param zippedContent the email body
     * @param to            the to address
     * @param attachments   the attachments. optional.
     * @throws EmailException
     */
    public void sendEmail(String from, String subject, byte[] zippedContent, String to,
            ByteArrayAttachment... attachments)
            throws EmailException {

        if (from == null) {
            from = getConfig().getFrom();
        }

        ImageHtmlEmail email = new ImageHtmlEmail();
        ImageHtmlEmailContents contents = new ImageHtmlEmailContents(zippedContent);
        email.setHtmlMsg(contents.getBody());
        email.setDataSourceResolver(contents);
        email.setHostName(getConfig().getHost());
        email.setSmtpPort(getConfig().getPort());
        email.setAuthentication(getConfig().getUser(), getConfig().getPassword());
        email.setSSLOnConnect(getConfig().isSsl());
        email.setFrom(from);

        if (!StringUtils.isEmpty(getConfig()
                .getSubject())) {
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

        log.debug(
                "Sending email: from={}, to={}, subject={}, attachments={}", email.getFromAddress(),
                email.getToAddresses(), email.getSubject(), attachments.length);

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

    @Getter
    private static class ImageHtmlEmailContents implements DataSourceResolver {
        public String body;

        public Map<String, byte[]> images = new HashMap<>();

        public ImageHtmlEmailContents(byte[] zipFile) {
            try {
                try (ZipInputStream stream = new ZipInputStream(new ByteArrayInputStream(zipFile))) {
                    ZipEntry entry;
                    while ((entry = stream.getNextEntry()) != null) {
                        byte[] content = IOUtils.toByteArray(stream);
                        if (entry.getName().endsWith("html")) {
                            body = new String(content);
                        } else {
                            images.put(entry.getName(), content);
                        }
                    }
                }
            } catch (Exception e) {
                log.error("exception inflating zip byte array", e);
            }
        }

        @Override
        public DataSource resolve(String resourceLocation) throws IOException {
            return resolve(resourceLocation, false);
        }

        @Override
        public DataSource resolve(String resourceLocation, boolean isLenient) throws IOException {
            //docmosis 3.0.6 references the images as if they were in the parent directory.
            final String name = new File(resourceLocation).getName();
            final byte[] data = images.get(name);
            final String type = MimeUtils.getMimeType(data, name);

            return new DataSource() {
                @Override
                public InputStream getInputStream() throws IOException {
                    return new ByteArrayInputStream(data);
                }

                @Override
                public OutputStream getOutputStream() throws IOException {
                    throw new UnsupportedOperationException("Not supported.");
                }

                @Override
                public String getContentType() {
                    return type;
                }

                @Override
                public String getName() {
                    return name;
                }
            };
        }
    }
}
