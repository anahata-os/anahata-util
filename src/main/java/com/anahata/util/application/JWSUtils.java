package com.anahata.util.application;

import com.anahata.util.plaf.OSUtils;
import java.io.File;
import java.io.IOException;
import javax.jnlp.BasicService;
import javax.jnlp.ServiceManager;
import javax.jnlp.UnavailableServiceException;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

/**
 * Utility methods for Java Web Start environments.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Slf4j
public class JWSUtils {
    /**
     * Base URL when not running in JWS container.
     */
    @Getter
    @Setter
    private static String nonJWSApplicationURL;

    /**
     * Calculates the http, protocol and port portions of the URL of an application running on a Java Web Start
     * container or returns {@link #DEFAULT_STANDALONE_BASE_URL} if running outside of a JWS container (i.e. on a
     * standalone java process.)
     *
     * @return The base protocol, host and url components of the base url in format: protocol://host:port (without the
     *         trailing forward slash)
     * @throws UnavailableServiceException
     */
    public static String getApplicationURL() {
        return getApplicationURL(nonJWSApplicationURL);
    }

    /**
     * Calculates the http, protocol and port portions of the URL of an application running on a Java Web Start
     * container or returns the given parameter if running outside of a JWS container (i.e. on a standalone java
     * process.)
     *
     * @param nonJwsURL will be returned if not running in JWS environment.
     * @return The base protocol, host and url components of the base url in format: protocol://host:port (without the
     *         trailing forward slash).
     *
     */
    @Deprecated
    public static String getBaseURL(String nonJwsURL) {

        if (isJavaWebStart()) {
            try {
                BasicService bs = (BasicService)ServiceManager.lookup(BasicService.class.getName());
                String codeBase = bs.getCodeBase().toString();
                String url = codeBase.substring(0, codeBase.indexOf("/", 9));

                log.debug("Running in JNLP environment, codebase url={} codebase={}", url, codeBase);
                return url;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        } else {
            log.debug("Running in non JNLP environment");
            return nonJwsURL;
        }
    }

    /**
     * Returns the first /yadayada/ after the host and port.
     *
     * @param nonJwsApplicationURL
     * @return the base application URL e.g. http://localhost:8080/jobtracking
     */
    public static String getApplicationURL(String nonJwsApplicationURL) {
        if (isJavaWebStart()) {
            try {
                BasicService bs = (BasicService)ServiceManager.lookup(BasicService.class.getName());
                String codeBase = bs.getCodeBase().toString();
                String baseURL = codeBase.substring(0, codeBase.indexOf("/", 9));
                String remainder = codeBase.substring(baseURL.length());
                String contextPath = remainder.substring(0, remainder.indexOf("/",1));                
                log.debug("Running in JNLP environment, codebase url={} codebase={}, contextPath={}", baseURL, codeBase,
                        contextPath);
                return baseURL + contextPath;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            log.debug("Running in non JNLP environment");
            return nonJwsApplicationURL;
        }
    }

    /**
     * Checks is the JVM is running on a Java Web Start environment.
     *
     * @return true if in JWS environment.
     */
    public static boolean isJavaWebStart() {
        boolean jnlpAware = ServiceManager.getServiceNames() != null;
        return jnlpAware;
    }

    /**
     * Executes a javaws OS process to relaunch the current webstart application.
     *
     * This method assumes the jnlp file is called launch.jnlp
     *
     * @throws UnavailableServiceException
     * @throws IOException
     */
    public static void relaunchApplication() throws UnavailableServiceException, IOException {

        BasicService bs = (BasicService)ServiceManager.lookup(BasicService.class.getName());
        String codeBase = bs.getCodeBase().toString();

        String javaHome = System.getProperty("java.home");
        String executable = "javaws";
        if (OSUtils.isWindows()) {
            executable += ".exe";
        }

        File f = new File(javaHome);
        f = new File(f, "bin");
        f = new File(f, executable);

        //Doesn't seem to be a way to get the jnlp file name,
        //http://stackoverflow.com/questions/3721070/how-to-get-jnlp-href-attribute-at-run-time-in-java-web-start-app-similar-to-bas
        //hardcoding it for now.
        ProcessBuilder pb = new ProcessBuilder(f.getAbsolutePath(), codeBase + "/launch.jnlp");
        pb.start();

    }
}
