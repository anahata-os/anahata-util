package com.anahata.util.reflect;

import java.beans.PropertyDescriptor;
import lombok.Getter;
import lombok.Setter;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for AnahataPropertyUtils.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class AnahataPropertyUtilsTest {
    @Test
    public void testGetPropertyDescriptor_Class_String() {
        PropertyDescriptor pd = AnahataPropertyUtils.getPropertyDescriptor(TestClass.class, "name");
        assertNotNull(pd);
        assertEquals(pd.getPropertyType(), String.class);
        pd = AnahataPropertyUtils.getPropertyDescriptor(ChildClass.class, "name");
        assertNotNull(pd);
        assertEquals(pd.getPropertyType(), String.class);
    }
    
    @Getter
    @Setter
    private static class TestClass {
        private String name;
    }
    
    @Getter
    @Setter
    private static class ChildClass extends TestClass {
        private String boo;
    }
}
