package com.anahata.util.email;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class EmailUtils {
    /**
     * Parse email addresses found in text.
     * 
     * @param text The text to parse. Can be null.
     * @return The email addresses. Never null.
     */
    public static List<String> parseEmailAddresses(String text) {
        List<String> emails = new ArrayList<>();
        
        if (text != null) {
            Pattern pattern = Pattern.compile("([_A-Za-z0-9-]+)(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})");
            Matcher matcher = pattern.matcher(text);
            
            while (matcher.find()) {
                emails.add(matcher.group());
            }
        }
        
        return emails;
    }
}
