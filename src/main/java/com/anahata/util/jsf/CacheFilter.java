package com.anahata.util.jsf;

import java.io.IOException;
import javax.faces.application.ResourceHandler;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

/**
 * Disable the browser cache.
 * 
 * @author Robert Nagajek
 */
@WebFilter(servletNames = {"Faces Servlet"}, description = "Disable browser caching of JSF pages")
@Slf4j
public class CacheFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpReq = (HttpServletRequest)request;
        HttpServletResponse httpResp = (HttpServletResponse)response;
        
        // Only disable caching for non-resources.
        if (!httpReq.getRequestURI().startsWith(httpReq.getContextPath() + ResourceHandler.RESOURCE_IDENTIFIER)) {
            log.debug("Disabling filter");
            httpResp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
            httpResp.setHeader("Pragma", "no-cache"); // HTTP 1.0
            httpResp.setDateHeader("Expires", 0); // Proxies
        }
        
        try {
            chain.doFilter(request, response);
        } catch (IOException | ServletException e) {
            log.error("Unhandled error encountered", e);
            throw e;
        }
    }

    @Override
    public void destroy() {
    }
}
