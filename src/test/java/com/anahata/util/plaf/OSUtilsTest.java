package com.anahata.util.plaf;

import java.io.File;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class OSUtilsTest {
    @Test
    public void testFindExecutableOnPath() {
        File file1 = OSUtils.findExecutableOnPath("java.exe", "java", "java");
        System.out.println("java at " + file1);
        assertNotNull(file1);
        File file2 = OSUtils.findExecutableOnPath("soffice.exe", "soffice", "soffice");
        System.out.println("java at " + file2);
    }
}
