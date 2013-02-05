package com.anahata.util.logging.slf4j;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
/**
 * Redirects System.err to SLF4j, handling exceptions if encountered.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ConsoleSlf4jRedirector {
    public static void init() {
        System.setErr(new ErrorMonitoringPrintStream());
    }
}
