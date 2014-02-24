/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.jpa.eclipselink;

import org.eclipse.persistence.sessions.CopyGroup;
import org.junit.Test;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class NonsenseCopyGroupTest {
    @Test
    public void test() {
        CopyGroup cg1 = new CopyGroup();
        cg1.addAttribute("att1");
        cg1.addAttribute("att2");

        CopyGroup cg2 = new CopyGroup();
        cg2.addAttribute("cg2att1");
        cg2.addAttribute("cg2att2");

        cg2.addAttribute("x", cg1);
        cg2.addAttribute("x");

        cg2.removeAttribute("x");
        System.out.println(cg2.getGroup("x"));

    }
}
