package com.anahata.util.jpa.eclipselink;

import com.anahata.test.AnahataAssert;
import com.anahata.test.JpaTest;
import com.anahata.util.jpa.eclipselink.subpackage.SubpackageEntity;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.persistence.sessions.CopyGroup;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for CopyGroupFactoryBuilder.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Slf4j
public class CopyGroupFactoryBuilderTest extends JpaTest {
    @Test
    public void testBuild() {
        log.debug("== scenario 1 ==================================================================================");
        CopyGroupFactory cgf = new CopyGroupFactoryBuilder(em, ParentEntity.class)
                .depth(1)
                .build();
        assertNotNull(cgf);
        CopyGroup cg = cgf.newInstance();
        assertNotNull(cg);
        
        log.debug("== scenario 2 ==================================================================================");
        cgf = new CopyGroupFactoryBuilder(em, ParentEntity.class)
                .depth(2)
                .build();
        assertNotNull(cgf);
        cg = cgf.newInstance();
        assertNotNull(cg);
        
        log.debug("== scenario 3 ==================================================================================");
        cgf = new CopyGroupFactoryBuilder(em, ParentEntity.class)
                .depth(2)
                .excludeAttributes(ChildEntity.class, "simpleChildProperty")
                .build();
        assertNotNull(cgf);
        cg = cgf.newInstance();
        assertNotNull(cg);
        
        log.debug("== scenario 4 ==================================================================================");
        cgf = new CopyGroupFactoryBuilder(em, ParentEntity.class)
                .depth(2)
                .excludeClass(ChildEntity.class)
                .build();
        assertNotNull(cgf);
        cg = cgf.newInstance();
        assertNotNull(cg);
        
        log.debug("== scenario 5 ==================================================================================");
        cgf = new CopyGroupFactoryBuilder(em, ParentEntity.class)
                .depth(1)
                .includeClass(ChildEntity.class)
                .build();
        assertNotNull(cgf);
        cg = cgf.newInstance();
        assertNotNull(cg);
        
        log.debug("== scenario 6 ==================================================================================");
        cgf = new CopyGroupFactoryBuilder(em, ParentEntity.class)
                .depth(Integer.MAX_VALUE)
                .build();
        assertNotNull(cgf);
        cg = cgf.newInstance();
        assertNotNull(cg);
        AnahataAssert.assertCollectionContains("subclassProperty", cg.getAttributeNames());
        AnahataAssert.assertCollectionContains("subclassSubpackageProperty", cg.getAttributeNames());
        
        log.debug("== scenario 7 ==================================================================================");
        cgf = new CopyGroupFactoryBuilder(em, SubpackageEntity.class)
                .depth(Integer.MAX_VALUE)
                .build();
        assertNotNull(cgf);
        cg = cgf.newInstance();
        assertNotNull(cg);
        AnahataAssert.assertCollectionContains("id", cg.getAttributeNames());
        AnahataAssert.assertCollectionContains("otherPackageProperty", cg.getAttributeNames());
    }
}
