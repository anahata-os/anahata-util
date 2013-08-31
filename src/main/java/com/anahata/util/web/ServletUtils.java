/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.web;

import java.util.Enumeration;
import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Utility methods for the Servlet api.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ServletUtils {
    /**
     * Converts a request's headers to a string.
     *
     * @param request the request. Must be an instance of HttpServletRequest.
     * @return the headers in string format
     */
    public static String headersToString(ServletRequest request) {
        return headersToString((HttpServletRequest)request);
    }

    /**
     * Converts a request's headers to a string.
     *
     * @param request the request
     * @return the headers in string format
     */
    public static String headersToString(HttpServletRequest request) {
        StringBuilder sb = new StringBuilder();
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();

            Enumeration<String> values = request.getHeaders(headerName);
            while (values.hasMoreElements()) {
                sb.append(headerName).append(" : ").append(values.nextElement()).append("\n");
            }
        }
        return sb.toString();
    }
}
