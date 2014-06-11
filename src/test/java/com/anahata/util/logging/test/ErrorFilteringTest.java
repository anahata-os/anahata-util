/*
 *  Copyright © - 2013 Anahata Technologies.
 */

package com.anahata.util.logging.test;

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
        log.error("some error", new Exception());
        log.info("La la");
        Thread.sleep(5000);
    }
}
