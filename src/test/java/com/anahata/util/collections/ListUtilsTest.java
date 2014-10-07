/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.collections;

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


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class ListUtilsTest {
    @Test
    public void testSetAll() {
        List<String> target = list("one", "two", "three", "four", "five");
        ListUtils.setAll(target, list("one", "two", "three", "four", "five"));
        assertTrue(target.equals(list("one", "two", "three", "four", "five")));
        
        ListUtils.setAll(target, list("one", "two", "three"));
        assertTrue(target.equals(list("one", "two", "three")));
        
        ListUtils.setAll(target, list("one", "six", "three"));
        assertTrue(target.equals(list("one", "six", "three")));
        
        ListUtils.setAll(target, list("one", "two", "three", "four", "five"));
        assertTrue(target.equals(list("one", "two", "three", "four", "five")));
        
        ListUtils.setAll(target, null);
        assertTrue(target.isEmpty());
    }
    
    private List<String> list(String... values) {
        return new ArrayList<>(Arrays.asList(values));
    }
}
