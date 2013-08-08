package com.anahata.util.validation;

import com.anahata.util.validator.constraints.AssertTrue;
import java.util.Iterator;
import java.util.Set;
import javax.validation.*;
import javax.validation.Path.Node;
import javax.validation.constraints.NotNull;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class ValidationTest {
    @Test
    public void testValidation() throws Exception {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();
        TestParent parent = new TestParent();
        Set<ConstraintViolation<TestParent>> cvs = validator.validate(parent);
        assertNotNull(cvs);
        
        for (ConstraintViolation<TestParent> cv : cvs) {
            Path path = cv.getPropertyPath();
            System.out.println(path);
            
            for (Iterator<Node> iter = path.iterator(); iter.hasNext();) {
                Node node = iter.next();
                System.out.printf("bean=%s leaf=%s index=%d key=%s name=%s kind=%s%n",
                        cv.getRootBean(), cv.getLeafBean(), node.getIndex(), node.getKey(), node.getName(), node.getKind());
            }
        }
    }
    
    public static class TestParent {
        @NotNull
        private String name;
        
        @Valid
        private TestChild child = new TestChild();
        
        @AssertTrue(field = "name")
        public boolean isValid() {
            return false;
        }
    }
    
    public static class TestChild {
        @NotNull
        private String name;
    }
}
