package com.anahata.util.logging.slf4j;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
/**
 * Redirects System.err to SLF4j, handling exceptions if encountered.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Slf4j
public final class ConsoleSlf4jRedirector {
    public static void init() {
        log.debug("Installing System.err monitor");
        System.setErr(new ErrorMonitoringPrintStream());
        log.debug("System.err monitor installed");
    }
}
