/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.logging.test;

import com.anahata.util.logging.slf4j.ConsoleSlf4jRedirector;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

/**
 *
 * @author pablo
 */
@Slf4j
public class ErrorFilteringTest {
    @Test
    public void test() throws Exception {
        ConsoleSlf4jRedirector.init();
        new Exception("adf").printStackTrace(System.err);
        //log.info("La la");

        Thread.sleep(5000);
    }
}
