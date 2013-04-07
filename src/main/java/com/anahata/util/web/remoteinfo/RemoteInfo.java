package com.anahata.util.web.remoteinfo;

import java.io.Serializable;
import java.util.Date;
import java.util.Enumeration;
import javax.enterprise.context.RequestScoped;
import javax.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Remote information of a HTTP Servlet Request.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Getter
@RequestScoped
@NoArgsConstructor
@AllArgsConstructor
public class RemoteInfo implements Serializable {
    private String remoteAddress;

    private String remoteHost;

    private String remoteUser;

    void populate(HttpServletRequest req) {
        remoteAddress = getRemoteAddress();
        remoteHost = req.getRemoteHost();
        remoteUser = req.getRemoteUser();
    }

    /**
     * Gets the callers remote address handling http proxy scenarios.
     *
     * @param req the request
     * @return the remote address.
     */
    private static String getRemoteAddress(HttpServletRequest req) {
        //From http://stackoverflow.com/questions/15674315/get-user-ip-address-with-jsf-api-without-the-need-for-servlet-api
        Enumeration<String> it = req.getHeaderNames();
        while (it.hasMoreElements()) {
            String headerName = it.nextElement();
            if ("x-forwarded-for".equalsIgnoreCase(headerName) || "x_forwarded_for".equalsIgnoreCase(headerName)) {
                return req.getHeader(headerName).split("\\s*,\\s*", 2)[0]; // It's a comma separated string: client,proxy1,proxy2,...
            }
        }

        return req.getRemoteAddr();
    }

    @Override
    public String toString() {
        return "RemoteInfo{" + "remoteAddress=" + remoteAddress + ", remoteHost=" + remoteHost + ", remoteUser=" + remoteUser + "} @" + System.identityHashCode(
                this);
    }
}
