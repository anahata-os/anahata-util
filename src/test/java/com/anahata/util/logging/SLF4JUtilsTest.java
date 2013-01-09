package com.anahata.util.logging;

import org.junit.Test;
import org.junit.Before;
import static org.mockito.Mockito.*;
import org.slf4j.Logger;

/**
 * Unit tests for SLF4JUtils.
 * 
 * @author Robert Nagajek
 */
public class SLF4JUtilsTest {
    private Logger log;
    
    @Before
    public void setUp() {
        log = mock(Logger.class);
        when(log.isTraceEnabled()).thenReturn(Boolean.TRUE);
    }
    
    /**
     * Test of entering method, of class SLF4JUtils.
     */
    @Test
    public void testEntering() {
        SLF4JUtils.entering(log, "unitTest1");
        verify(log).trace("unitTest1: ENTRY");
        SLF4JUtils.entering(log, "unitTest2", "Arg1");
        verify(log).trace("unitTest2: ENTRY Arg1");
        SLF4JUtils.entering(log, "unitTest3", "Arg1", "Arg2");
        verify(log).trace("unitTest3: ENTRY Arg1, Arg2");
    }

    /**
     * Test of exiting method, of class SLF4JUtils.
     */
    @Test
    public void testExiting_Logger_String() {
        SLF4JUtils.exiting(log, "unitTest1");
        verify(log).trace("{}: RETURN", "unitTest1");
    }

    /**
     * Test of exiting method, of class SLF4JUtils.
     */
    @Test
    public void testExiting_3args() {
        SLF4JUtils.exiting(log, "unitTest1", "Arg1");
        verify(log).trace("{}: RETURN {}", "unitTest1", "Arg1");
    }
}
