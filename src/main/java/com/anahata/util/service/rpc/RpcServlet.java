package com.anahata.util.service.rpc;

import com.anahata.util.cdi.Cdi;
import com.anahata.util.web.ServletUtils;
import com.caucho.hessian.io.Hessian2Input;
import com.caucho.hessian.io.Hessian2Output;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import javax.enterprise.inject.Instance;
import javax.inject.Inject;
import javax.naming.InitialContext;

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
 * Execute an EJB invoked via Hessian.
 *
 * @author Robert Nagajek
 */
@Slf4j
@WebServlet(name = "RpcServlet", urlPatterns = {"/rpc/*"})
public class RpcServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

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

        RpcStreamer streamer = new RpcStreamer();
        Rpc rpc = null;
        Serializable ret = null;
        try {

            rpc = streamer.receive(req.getInputStream());
            log.trace("Received request: {}", rpc);

            Class<?> serviceInterface = rpc.getClazz();
            Class<?> serviceImpl = loadClass(serviceInterface.getName() + "Impl");

            String lookupName = "java:module/" + serviceImpl.getSimpleName();

            int businessInterfaces = 0;

            for (Class<?> beanInterface : serviceImpl.getInterfaces()) {
                //Check if the interface has at least one method. This is to exclude things like java.io.Serializable
                if (beanInterface.getMethods().length > 0) {
                    businessInterfaces++;
                }
            }

            if (businessInterfaces > 1) {
                //more than one business interface, need to specify which, note that this jndi notation
                //would fail for ejbs with one interface only as in the case of a single interface the ejb
                //(at least on GF) is resolved by using XxxxImpl both before and after the ! sign
                //here it says something different: http://docs.oracle.com/javaee/6/tutorial/doc/gipjf.html
                //coul dbe a bug in GF?
                lookupName += "!" + serviceInterface.getName();
            }

            log.trace("Looking ejb by jndi name {}", lookupName);
            InitialContext ctx = new InitialContext();
            Object service = ctx.lookup(lookupName);
            Method method = rpc.getMethod();
            log.debug("Invoking {} with args {}: ", method, rpc.getArgs());
            if (rpc.getArgs() != null) {
                for (Object o : rpc.getArgs()) {
                    log.debug("args type for {} = {} ", o, o != null ? o.getClass() : " <none>");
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

    private Class<?> loadClass(String className) throws ClassNotFoundException {
        ClassLoader loader = Thread.currentThread().getContextClassLoader();

        if (loader != null) {
            return Class.forName(className, false, loader);
        }

        return Class.forName(className);
    }
}
