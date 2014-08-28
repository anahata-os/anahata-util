package com.anahata.util.html;

import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 *
 * @author Robert Nagajek
 */
@NoArgsConstructor
public final class SpanBuilder {
    private String style;
    
    private StringBuilder span = new StringBuilder();
    
    public SpanBuilder style(String style) {
        this.style = style;
        return this;
    }
    
    public SpanBuilder value(String value) {
        Validate.notNull(value);
        span.append(value);
        return this;
    }
    
    public String build() {
        StringBuilder sb = new StringBuilder();
        sb.append("<span");
        appendStyle(sb, style);
        sb.append(">");
        sb.append(span);
        sb.append("</span>");
        return sb.toString();
    }
    
    private void appendStyle(StringBuilder sb, String styleValue) {
        if (styleValue != null) {
            sb.append(" style='");
            sb.append(styleValue);
            sb.append("'");
        }
    }
}
