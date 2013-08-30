package com.anahata.util.web.remoteinfo;

import java.io.IOException;
import javax.enterprise.context.Dependent;
import javax.inject.Inject;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;

/**
 * Filter that creates a CDI request scoped object to pass remote ip address details beyond web layer.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Dependent
@Slf4j
@WebFilter(filterName = "RemoteInfoFilter", urlPatterns = {"/hessian/*", "/rpc/*"})
public class RemoteInfoFilter implements Filter {
    @Inject
    private RemoteInfo remoteInfo;

    /**
     * Sets the RemoteInfo and clears it after processing.
     *
     * @param request  The servlet request we are processing
     * @param response The servlet response we are creating
     * @param chain    The filter chain we are processing
     *
     * @throws IOException      if an input/output error occurs
     * @throws ServletException if a servlet error occurs
     */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        remoteInfo.populate((HttpServletRequest)request);

        MDC.put("user", remoteInfo.getRemoteUser());
        MDC.put("remoteHost", remoteInfo.getRemoteHost());
        MDC.put("remoteAddress", remoteInfo.getRemoteAddress());

        log.debug("calling doFilter, remoteInfo: {}", remoteInfo);

        try {
            chain.doFilter(request, response);
        } finally {
            MDC.remove("remoteUser");
            MDC.remove("remoteHost");
            MDC.remove("remoteAddress");
        }


    }

    /**
     * Destroy method for this filter. Does nothing.
     */
    @Override
    public void destroy() {
    }

    /**
     * Init method for this filter. Does nothing
     *
     * @param filterConfig
     */
    @Override
    public void init(FilterConfig filterConfig) {
    }
}
