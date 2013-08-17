package com.anahata.util.validation;

import com.anahata.util.validator.constraints.AssertTrue;
import java.util.Set;
import javax.validation.*;
import javax.validation.constraints.NotNull;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for ValidationUtils.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class ValidationUtilsTest {
    @Test
    public void testGetValidationPropertyName() throws Exception {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();
        TestParent parent = new TestParent();
        Set<ConstraintViolation<TestParent>> cvs = validator.validate(parent);
        assertNotNull(cvs);
        
        for (ConstraintViolation<TestParent> cv : cvs) {
            final String path = cv.getPropertyPath().toString();
            final String propName = ValidationUtils.getValidationPropertyName(cv);
            
            switch (path) {
                case "name":
                    assertEquals("name", propName);
                    break;
                    
                case "valid.name":
                    assertEquals("name", propName);
                    break;
                    
                case "child.name":
                    assertEquals("child", propName);
                    break;
                    
                default:
                    fail("Unknown property name: " + propName);
                    break;
            }
            
            System.out.printf("path=%s propName=%s root=%s leaf=%s message=%s%n", path, propName,
                    cv.getRootBeanClass().getSimpleName(), cv.getLeafBean().getClass().getSimpleName(), cv.getMessage());
        }
    }
    
    public static class TestParent {
        @NotNull
        private String name;
        
        @Valid
        private TestChild child = new TestChild();
        
        @AssertTrue(field = "name", message = "Test custom assert")
        public boolean isValid() {
            return false;
        }
    }
    
    public static class TestChild {
        @NotNull
        private String name;
    }
}
