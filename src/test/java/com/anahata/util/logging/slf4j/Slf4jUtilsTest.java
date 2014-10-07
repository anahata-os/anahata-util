package com.anahata.util.logging.slf4j;

/*
 * #%L
 * anahata-util
 * %%
 * Copyright (C) 2014 Anahata Technologies Pty Ltd
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import org.junit.Before;
import org.junit.Test;
import static org.mockito.Mockito.*;
import org.slf4j.Logger;

/**
 * Unit tests for SLF4JUtils.
 * 
 * @author Robert Nagajek
 */
public class Slf4jUtilsTest {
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
        Slf4jUtils.entering(log, "unitTest1");
        verify(log).trace("unitTest1: ENTRY");
        Slf4jUtils.entering(log, "unitTest2", "Arg1");
        verify(log).trace("unitTest2: ENTRY Arg1");
        Slf4jUtils.entering(log, "unitTest3", "Arg1", "Arg2");
        verify(log).trace("unitTest3: ENTRY Arg1, Arg2");
    }

    /**
     * Test of exiting method, of class SLF4JUtils.
     */
    @Test
    public void testExiting_Logger_String() {
        Slf4jUtils.exiting(log, "unitTest1");
        verify(log).trace("{}: RETURN", "unitTest1");
    }

    /**
     * Test of exiting method, of class SLF4JUtils.
     */
    @Test
    public void testExiting_3args() {
        Slf4jUtils.exiting(log, "unitTest1", "Arg1");
        verify(log).trace("{}: RETURN {}", "unitTest1", "Arg1");
    }
}
