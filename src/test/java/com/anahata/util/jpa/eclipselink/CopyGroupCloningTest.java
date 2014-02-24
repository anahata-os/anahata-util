/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.jpa.eclipselink;

import org.eclipse.persistence.sessions.CopyGroup;
import static org.junit.Assert.*;
import org.junit.Test;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class CopyGroupCloningTest {

    @Test
    public void testCopyGroupCloningPreserversObjectIdentity() {

        CopyGroup foo = new CopyGroup();
        CopyGroup bar = new CopyGroup();

        foo.addAttribute("id");
        foo.addAttribute("bar", bar);
        foo.addAttribute("foofoo", foo);

        bar.addAttribute("id");
        bar.addAttribute("foo", foo);
        bar.addAttribute("barbar", bar);

        CopyGroup fooClone = foo.clone();
        CopyGroup barClone = foo.getGroup("bar");
        assertTrue(fooClone.getGroup("foofoo") == fooClone);
        assertTrue(barClone.getGroup("foo") == fooClone);
        assertTrue(barClone.getGroup("barbar") == barClone);

        System.out.println("identity preserved after cloning");
    }
}
