package com.anahata.util.html;

import javax.xml.bind.DatatypeConverter;
import org.apache.commons.lang3.Validate;
/**
 * Build an image.
 * 
 * @author Robert Nagajek
 */
public final class ImageBuilder {
    private StringBuilder sb = new StringBuilder();
    
    public ImageBuilder inline(String formatName, byte[] data) {
        return inline(formatName, data, null);
    }
    
    public ImageBuilder inline(String formatName, byte[] data, String alt) {
        Validate.notNull(formatName);
        Validate.notNull(data);
        
        sb.append("<img");
        
        if (alt != null) {
            sb.append(" alt='");
            sb.append(alt);
            sb.append("'");
        }
        
        sb.append(" src='data:image/");
        sb.append(formatName);
        sb.append(";base64,");
        sb.append(DatatypeConverter.printBase64Binary(data));
        sb.append("' />");
        return this;
    }
    
    public String build() {
        return sb.toString();
    }
}
