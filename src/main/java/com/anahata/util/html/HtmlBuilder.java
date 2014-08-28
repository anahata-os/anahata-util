package com.anahata.util.html;

import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 * Create a HTML page.
 *
 * @author Robert Nagajek
 */
@NoArgsConstructor
public final class HtmlBuilder {
    private String style;

    private StringBuilder body = new StringBuilder();

    public HtmlBuilder style(String style) {
        Validate.notNull(style);
        this.style = style;
        return this;
    }

    public HtmlBuilder body(String value) {
        if (value == null) {
            return this;
        }

        body.append(value);
        return this;
    }

    public HtmlBuilder span(String value) {
        body.append(new SpanBuilder()
                .value(value)
                .build());
        return this;
    }

    public HtmlBuilder span(String style, String value) {
        body.append(new SpanBuilder()
                .style(style)
                .value(value)
                .build());
        return this;
    }

    public HtmlBuilder pre(String value) {
        body.append("<pre>");
        body.append(value);
        body.append("</pre>");
        return this;
    }

    public HtmlBuilder br() {
        body.append("<br />");
        return this;
    }

    public String build() {
        StringBuilder sb = new StringBuilder();
        sb.append("<html><head></head><body");
        appendStyle(sb, style);
        sb.append(">");
        sb.append(body);
        sb.append("</body></html>");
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
