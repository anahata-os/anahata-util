package com.anahata.util.jpa.eclipselink;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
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
public class CopyGroupFactoryBuilderTest {
    @Test
    public void testBuild() {
        log.debug("== scenario 1 ==================================================================================");
        CopyGroupFactory cgf = new CopyGroupFactoryBuilder(ParentEntity.class)
                .depth(1)
                .build();
        assertNotNull(cgf);
        CopyGroup cg = cgf.newInstance();
        assertNotNull(cg);
        
        log.debug("== scenario 2 ==================================================================================");
        cgf = new CopyGroupFactoryBuilder(ParentEntity.class)
                .depth(2)
                .build();
        assertNotNull(cgf);
        cg = cgf.newInstance();
        assertNotNull(cg);
        
        log.debug("== scenario 3 ==================================================================================");
        cgf = new CopyGroupFactoryBuilder(ParentEntity.class)
                .depth(2)
                .excludeAttributes(ChildEntity.class, "simpleChildProperty")
                .build();
        assertNotNull(cgf);
        cg = cgf.newInstance();
        assertNotNull(cg);
        
        log.debug("== scenario 4 ==================================================================================");
        cgf = new CopyGroupFactoryBuilder(ParentEntity.class)
                .depth(2)
                .excludeClass(ChildEntity.class)
                .build();
        assertNotNull(cgf);
        cg = cgf.newInstance();
        assertNotNull(cg);
        
        log.debug("== scenario 5 ==================================================================================");
        cgf = new CopyGroupFactoryBuilder(ParentEntity.class)
                .depth(1)
                .includeClass(ChildEntity.class)
                .build();
        assertNotNull(cgf);
        cg = cgf.newInstance();
        assertNotNull(cg);
    }
    
    @Entity
    @EqualsAndHashCode(of = "id")
    @Getter
    @Setter
    public static class ParentEntity {
        @Id
        private Long id;
        
        private String simpleProperty;
        
        @OneToMany
        private List<ChildEntity> children = new ArrayList<>();
    }
    
    @Entity
    @EqualsAndHashCode(of = "id")
    @Getter
    @Setter
    public static class ChildEntity {
        @Id
        private Long id;
        
        @ManyToOne
        private ParentEntity parent;
        
        private String simpleChildProperty;
        
        @OneToMany
        private List<GrandchildEntity> children = new ArrayList<>();
    }
    
    @Entity
    @EqualsAndHashCode(of = "id")
    @Getter
    @Setter
    public static class GrandchildEntity {
        @Id
        private Long id;
        
        @ManyToOne
        private ChildEntity parent;
        
        private String simpleGrandchildProperty;
    }
    
    @Getter
    @Setter
    public static class Subclass extends ParentEntity {
        private String subclassProperty;
    }
}
