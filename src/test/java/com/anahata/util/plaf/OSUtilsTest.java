/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.plaf;

import java.io.File;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class OSUtilsTest {
    public OSUtilsTest() {
    }

    @Test
    public void testFindExecutableOnPath_3args() {
    }

    @Test
    public void testFindExecutableOnPath_String() {
        File file1 = OSUtils.findExecutableOnPath("java");
        System.out.println("java at " + file1);
        File file2 = OSUtils.findExecutableOnPath("soffice");
        System.out.println("java at " + file2);
    }
}