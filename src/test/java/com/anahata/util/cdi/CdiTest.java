/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.cdi;

import org.jboss.weld.environment.se.Weld;
import org.junit.Test;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class CdiTest {

    @Test
    public void testCdiBootstrap() throws Exception {
        boolean se = Cdi.isSe();
    }
}
