package com.anahata.util.transport.rpc.client.server;

import com.anahata.util.cdi.Cdi;
import com.anahata.util.transport.ServiceLookupUtils;
import com.anahata.util.transport.rpc.RcpError;
import com.anahata.util.transport.rpc.Rpc;
import com.anahata.util.transport.rpc.RpcStreamer;
import com.anahata.util.web.ServletUtils;
import com.caucho.hessian.io.Hessian2Input;
import com.caucho.hessian.io.Hessian2Output;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.enterprise.inject.Instance;
import javax.inject.Inject;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.beanutils.MethodUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.SerializationUtils;

/**
 * Execute an EJB invoked via rpc.
 *
 * @author Robert Nagajek
 */
@Slf4j
@WebServlet(name = "RpcServlet", urlPatterns = {"/rpc/*"})
public class RpcServlet extends HttpServlet {
    @Inject
    private Instance<RpcStreamer> streamerFactory;

    public RpcServlet() {
    }

    @Override
    public void init() throws ServletException {
        super.init();
    }

    @Override
    public String getServletInfo() {
        return "Rpc Servlet";
    }

    @Override
    public void service(ServletRequest request, ServletResponse response) throws IOException, ServletException {
        if (log.isTraceEnabled()) {
            log.trace(ServletUtils.headersToString(request));
        }

        HttpServletRequest req = (HttpServletRequest)request;
        HttpServletResponse res = (HttpServletResponse)response;

        if (!req.getMethod().equals("POST")) {
            res.sendError(500, "Rpc Servlet Requires POST");
            PrintWriter out = res.getWriter();
            res.setContentType("text/html");
            out.println("<h1>Rpc Servlet Requires POST</h1>");
            return;
        }

        RpcStreamer streamer = streamerFactory.get();
        Rpc rpc = null;
        Serializable ret = null;
        try {

            rpc = streamer.receive(req.getInputStream());
            log.trace("Received request: {}", rpc);

            Class<?> serviceInterface = rpc.getClazz();
            Object service = ServiceLookupUtils.serviceLookup(serviceInterface);

            Method method = rpc.getMethod();
            log.trace("Invoking {} with args {}: ", method, rpc.getArgs());
            if (rpc.getArgs() != null) {
                for (Object o : rpc.getArgs()) {
                    log.trace("args type for {} = {} ", o, o != null ? o.getClass() : " <none>");
                }
            }

            ret = (Serializable)rpc.getMethod().invoke(service, rpc.getArgs());

            log.trace("Invocation succeeded");

        } catch (Throwable e) {
            log.error("error", e);
            ret = new RcpError(e);
        }

        try {
//            if (log.isDebugEnabled()) {
//                RpcStreamerBenchmark bm = new RpcStreamerBenchmark(new RpcStreamer(), ret);
//                bm.run(); // discard one
//                log.debug("{}:{}", rpc, bm);
//            }
            byte[] serializedAndCompressed = streamer.serializeCompress(ret);
            HttpServletResponse httpResp = (HttpServletResponse)response;
            httpResp.setHeader("Content-Length", String.valueOf(serializedAndCompressed.length));
            httpResp.setHeader("Content-Type", "application/octet-stream");
            IOUtils.write(serializedAndCompressed, response.getOutputStream());
        } catch (Exception e) {
            log.error("Exception serializing response", e);
            throw new ServletException(e);
        }
    }
}
