/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.cdi;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import org.junit.Test;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class CdiTest {
    @Test
    public void testCdiBootstrap() throws Exception {
        boolean se = Cdi.isSe();
        foo();
    }

    public void foo() {
        Cdi.get(PreDestroyTest.class);
        Cdi.get(PreDestroyTest.class);
        Cdi.get(PreDestroyTest.class);
    }

    private static class PreDestroyTest {
        @PostConstruct
        public void pc() {
            System.out.println("pc");
        }

        @PreDestroy
        public void pd() {
            System.out.println("pd");
        }
    }

}
