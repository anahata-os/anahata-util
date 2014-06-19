/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.email;

import com.anahata.util.config.OutgoingEmailConfig;
import com.anahata.util.mime.MimeUtils;
import java.io.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.activation.DataSource;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.mail.*;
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
            ByteArrayAttachment... attachments) throws EmailException {
        sendEmail(from, subject, zippedContent, new String[]{to}, attachments);
    }

    /**
     * Sends an image replacing embedding images referenced in the email body.
     *
     * TODO: This zippedContent input would be better of replaced bu the private inner class HtmlImageEmailContent
     *
     * @param from          the from email address. optional. if not provided will be taken from the config.
     * @param subject       the email subject
     * @param zippedContent the email body
     * @param to            the to addresses
     * @param attachments   the attachments. optional.
     * @throws EmailException
     */
     public void sendEmail(String from, String subject, byte[] zippedContent, String[] to,
            List<ByteArrayAttachment> attachments) throws  EmailException {
         sendEmail(from, subject, zippedContent, from, attachments.toArray(new ByteArrayAttachment[attachments.size()]));
     }
    
    public void sendEmail(String from, String subject, byte[] zippedContent, String[] to,
            ByteArrayAttachment... attachments) throws EmailException {
        if (from == null) {
            from = getConfig().getFrom();
        }

        ImageHtmlEmail email = new ImageHtmlEmail();
        ImageHtmlEmailContents contents = new ImageHtmlEmailContents(zippedContent);
        email.setHtmlMsg(contents.getBody());        
        email.setDataSourceResolver(contents);
        email.setCharset("UTF-8");
        email.setHostName(getConfig().getHost());
        email.setSmtpPort(getConfig().getPort());
        email.setAuthentication(getConfig().getUser(), getConfig().getPassword());
        email.setSSLOnConnect(getConfig().isSsl());
        email.setFrom(from);

        if (!StringUtils.isEmpty(getConfig().getSubject())) {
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

        if (getConfig().isBccSender()) {
            log.debug("adding sender as bcc= {}", from);
            email.addBcc(from);
        } else {
            log.debug("NOT adding sender as bcc= {}", from);
        }

        log.debug("Sending email: from={}, to={}, subject={}, attachments={}, bcc={}", email.getFromAddress(),
                email.getToAddresses(), email.getSubject(), attachments.length, getConfig().getFrom());

        for (final ByteArrayAttachment attachment : attachments) {
            log.debug("Attaching {} size = {} ", attachment.getName(), FileUtils.byteCountToDisplaySize(
                    attachment.getData().length));
            email.attach(attachment, attachment.getName(), "");
        }

        email.send();

        log.debug("Email sent. from={}, to={}, subject={}, attachments={}", email.getFromAddress(),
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
            } catch (IOException e) {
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
