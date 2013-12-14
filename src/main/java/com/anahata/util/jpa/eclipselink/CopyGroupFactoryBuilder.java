package com.anahata.util.jpa.eclipselink;

import com.anahata.util.jpa.JPAPropertyUtils;
import com.anahata.util.jpa.JpaPropertyDescriptor;
import java.util.*;
import java.util.Map.Entry;
import javax.persistence.metamodel.Attribute;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.Validate;

/**
 * Build a CopyGroupFactory.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Slf4j
public class CopyGroupFactoryBuilder {
    private final Class baseClass;
    
    private int depth = 1;
    
    private final Set<Class> includeClasses = new HashSet<>();
    
    private final Set<Class> excludeClasses = new HashSet<>();
    
    private final Map<Class, Set<String>> excludeAttributes = new HashMap<>();
    
    public CopyGroupFactoryBuilder(Class baseClass) {
        Validate.notNull(baseClass);
        this.baseClass = baseClass;
    }
    
    public CopyGroupFactoryBuilder depth(int depth) {
        Validate.isTrue(depth >= 1, "The depth must be >= 1");
        this.depth = depth;
        return this;
    }
    
    public CopyGroupFactoryBuilder includeClass(Class clazz) {
        Validate.notNull(clazz);
        includeClasses.add(clazz);
        return this;
    }
    
    public CopyGroupFactoryBuilder excludeClass(Class clazz) {
        Validate.notNull(clazz);
        excludeClasses.add(clazz);
        return this;
    }
    
    public CopyGroupFactoryBuilder excludeAttributes(Class clazz, Attribute... attributes) {
        Validate.notNull(clazz);
        Validate.notNull(attributes);
        Validate.isTrue(attributes.length >= 1, "At least one attribute must be provided to exclude");
        Set<String> attrs = excludeAttributes.get(clazz);
        
        if (attrs == null) {
            attrs = new HashSet<>();
            excludeAttributes.put(clazz, attrs);
        }
        
        for (Attribute attr : attributes) {
            attrs.add(attr.getName());
        }
        
        return this;
    }
    
    public CopyGroupFactoryBuilder excludeAttributes(Class clazz, String... attributes) {
        Validate.notNull(clazz);
        Validate.notNull(attributes);
        Validate.isTrue(attributes.length >= 1, "At least one attribute must be provided to exclude");
        Set<String> attrs = excludeAttributes.get(clazz);
        
        if (attrs == null) {
            attrs = new HashSet<>();
            excludeAttributes.put(clazz, attrs);
        }
        
        attrs.addAll(Arrays.asList(attributes));
        return this;
    }
    
    public CopyGroupFactory build() {
        Map<Class, Set<CopyGroupAttribute>> attrMap = new HashMap<>();
        Map<Class, CopyGroupAttribute> postProcessMap = new HashMap<>();
        scan(attrMap, postProcessMap, baseClass, depth);
        
        for (Entry<Class, CopyGroupAttribute> postEntry : postProcessMap.entrySet()) {
            if (attrMap.containsKey(postEntry.getKey())) {
                log.debug("build: post-setting refclass for class {}", postEntry.getKey().getSimpleName());
                postEntry.getValue().setRefClass(postEntry.getKey());
            }
        }
        
        return new CopyGroupFactory(baseClass, attrMap);
    }
    
    private void scan(Map<Class, Set<CopyGroupAttribute>> attrMap, Map<Class, CopyGroupAttribute> postProcessMap,
            Class clazz, int currDepth) {
        log.debug("scan: clazz={} currDepth={}", clazz.getSimpleName(), currDepth);
        
        if (attrMap.keySet().contains(clazz)) {
            return;
        }
        
        Set<CopyGroupAttribute> attrs = new HashSet<>();
        attrMap.put(clazz, attrs);
        Map<String, JpaPropertyDescriptor> props = JPAPropertyUtils.describe(clazz);
        Set<String> excludeAttrs = excludeAttributes.get(clazz);
        
        for (JpaPropertyDescriptor prop : props.values()) {
            if (excludeAttrs == null || !excludeAttrs.contains(prop.getPropertyName())) {
                if ((prop.isRelationship() || prop.isEmbedded()) && !excludeClasses.contains(prop.getEntityType())) {
                    if (currDepth > 1 || includeClasses.contains(prop.getEntityType())) {
                        scan(attrMap, postProcessMap, prop.getEntityType(), currDepth - 1);
                    }
                    
                    if (attrMap.keySet().contains(prop.getEntityType())) {
                        log.debug("scan: Adding class prop {} class {}", prop.getPropertyName(), prop.getEntityType());
                        attrs.add(new CopyGroupAttribute(prop.getPropertyName(), prop.getEntityType()));
                    } else {
                        log.debug("scan: Adding pending prop {}", prop.getPropertyName());
                        final CopyGroupAttribute cga = new CopyGroupAttribute(prop.getPropertyName(), null);
                        attrs.add(cga);
                        postProcessMap.put(prop.getEntityType(), cga);
                    }
                } else {
                    log.debug("scan: Adding simple prop {}", prop.getPropertyName());
                    attrs.add(new CopyGroupAttribute(prop.getPropertyName(), null));
                }
            }
        }
    }
}
