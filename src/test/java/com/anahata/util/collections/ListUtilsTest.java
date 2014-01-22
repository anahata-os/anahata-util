/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.collections;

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
