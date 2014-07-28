package com.anahata.util.logging.slf4j;

import lombok.extern.slf4j.Slf4j;
import org.junit.Ignore;
import org.junit.Test;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Slf4j
public class ErrorMonitoringPrintStreamTest {
    @Test
    @Ignore
    public void test() throws Exception {
        log.debug("Starting the test");
        ConsoleSlf4jRedirector.init();
        System.err.println("A non-error");
        System.err.println("WARNING: A warning");
        new Exception("Test exception").printStackTrace();
        System.err.println("Another non-error");
    }
}
