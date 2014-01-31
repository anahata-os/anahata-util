/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.jpa;

import com.anahata.util.test.model.LeafFromAbstract;
import com.anahata.util.test.model.receipt.Receipt;
import java.util.Map;
import java.util.Set;
import org.junit.Test;
import static com.anahata.test.AnahataAssert.*;
import static org.junit.Assert.*;

/**
 * Unit tests for JPAPropertyUtils.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class JPAPropertyUtilsTest {
    @Test
    public void testDescribe() {
        Map<String, JpaPropertyDescriptor> props = JPAPropertyUtils.describe(LeafFromAbstract.class);
        assertNotNull(props);
        Set<String> fields = props.keySet();
        assertCollectionContains("id", fields);
        assertCollectionContains("leafField", fields);
        
        props = JPAPropertyUtils.describe(Receipt.class);
        assertNotNull(props);
        fields = props.keySet();
        assertCollectionContains("id", fields);
    }
}
