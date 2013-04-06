package com.anahata.util.web.hessian;

import com.caucho.hessian.io.SerializerFactory;
import com.caucho.hessian.server.HessianSkeleton;
import com.caucho.services.server.ServiceContext;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import javax.naming.InitialContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

/**
 * Execute an EJB invoked via Hessian.
 *
 * @author Robert Nagajek
 */
@Slf4j
public class DynamicHessianServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final String SERVICE_PACKAGE_PARAM = "hessian.service.package";

    private String servicePackage;

    private HessianSkeleton homeSkeleton;

    private SerializerFactory serializerFactory;

    public DynamicHessianServlet() {
    }

    @Override
    public void init() throws ServletException {
        super.init();
        servicePackage = getInitParameter(SERVICE_PACKAGE_PARAM);
        if (servicePackage == null) {
            throw new ServletException("The initialisation paramter " + SERVICE_PACKAGE_PARAM + " was not passed");
        }
    }

    @Override
    public String getServletInfo() {
        return "Dynamic Hessian Servlet";
    }

    public SerializerFactory getSerializerFactory() {
        if (serializerFactory == null) {
            serializerFactory = new SerializerFactory();
        }

        return serializerFactory;
    }

    public void setSendCollectionType(boolean sendType) {
        getSerializerFactory().setSendCollectionType(sendType);
    }

    @Override
    public void service(ServletRequest request, ServletResponse response) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        if (!req.getMethod().equals("POST")) {
            res.sendError(500, "Hessian Requires POST");
            PrintWriter out = res.getWriter();
            res.setContentType("text/html");
            out.println("<h1>Hessian Requires POST</h1>");
            return;
        }

        String serviceId = req.getPathInfo().substring(1);
        String objectId = req.getParameter("id");

        if (objectId == null) {
            objectId = req.getParameter("ejbid");
        }

        Object user = ((HttpServletRequest) request).getUserPrincipal();

        log.debug("serviceId={}, objectId={}, user={}", serviceId, objectId, user);

        ServiceContext.begin(req, serviceId, objectId);

        try {
            InputStream is = request.getInputStream();
            OutputStream os = response.getOutputStream();

            response.setContentType("application/x-hessian");
            SerializerFactory serFactory = getSerializerFactory();

            Class<?> serviceInterface = loadClass(serviceId);
            Class<?> serviceImpl = loadClass(serviceId + "Impl");

            String lookupName = "java:module/" + serviceId + "Impl";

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

            log.debug("Looking ejb by jndi name {}", lookupName);
            InitialContext ctx = new InitialContext();
            log.debug("Looking ejb by jndi name {}", lookupName);
            Object service = ctx.lookup(lookupName);
            homeSkeleton = new HessianSkeleton(service, serviceInterface);
            homeSkeleton.invoke(is, os, serFactory);
        } catch (RuntimeException | ServletException e) {
            throw e;
        } catch (Throwable e) {
            throw new ServletException(e);
        } finally {
            ServiceContext.end();
        }
    }

    private Class<?> loadClass(String className) throws ClassNotFoundException {
        className = servicePackage + "." + className;

        ClassLoader loader = Thread.currentThread().getContextClassLoader();

        if (loader != null) {
            return Class.forName(className, false, loader);
        }

        return Class.forName(className);
    }
}
