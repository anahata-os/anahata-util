/*
 *  Copyright © - 2013 Anahata Technologies.
 */

package com.anahata.util.email;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
/**
 *
 * @author pablo
 */
@Getter
@ToString(exclude = "zippedContent")
public class Email {
    @Setter
    private String from;
    @Setter
    private String subject;
    private List<String> to = new ArrayList<>();
    private List<String> cc = new ArrayList<>();
    private List<String> bcc = new ArrayList<>();
    private List<ByteArrayAttachment> attachments = new ArrayList<>();
    @Setter
    private byte[] zippedContent;
    
    
}
