package com.anahata.util.jpa.eclipselink;

import com.anahata.util.jpa.JPAPropertyUtils;
import com.anahata.util.jpa.JpaEntityUtils;
import com.anahata.util.jpa.JpaPropertyDescriptor;
import java.util.*;
import java.util.Map.Entry;
import javax.persistence.EntityManager;
import javax.persistence.metamodel.Attribute;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.Validate;
import org.eclipse.persistence.sessions.CopyGroup;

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

    private final Map<Class, CopyGroup> predefined = new HashMap<>();

    private final Map<Class, Set<String>> excludeAttributes = new HashMap<>();

    private final Map<Class, Set<Class>> subClasses;

    public CopyGroupFactoryBuilder(@NonNull EntityManager em, @NonNull Class baseClass) {
        Validate.notNull(baseClass);
        this.baseClass = baseClass;
        subClasses = JpaEntityUtils.getSubclasses(em);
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

    public CopyGroupFactoryBuilder predefined(Class clazz, CopyGroup cg, boolean includeSubclasses) {
        Validate.notNull(clazz);
        predefined.put(clazz, cg);
        if (includeSubclasses) {
            for (Class subclass : subClasses.get(clazz)) {
                predefined.put(subclass, cg);
            }
        }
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

        return new CopyGroupFactory(baseClass, attrMap, predefined);
    }

    private void scan(Map<Class, Set<CopyGroupAttribute>> attrMap, Map<Class, CopyGroupAttribute> postProcessMap,
            Class clazz, int currDepth) {
        if (attrMap.keySet().contains(clazz)) {
            return;
        }

        Set<CopyGroupAttribute> attrs = new HashSet<>();
        attrMap.put(clazz, attrs);

        Map<String, JpaPropertyDescriptor> props = JPAPropertyUtils.describe(clazz);
        @SuppressWarnings("unchecked")
        Set<Class> classes = subClasses.get(clazz);

        if (classes != null) {
            for (Class c : classes) {
                props.putAll(JPAPropertyUtils.describe(c));
            }
        }

        Set<String> excludeAttrs = excludeAttributes.get(clazz);

        for (JpaPropertyDescriptor prop : props.values()) {
            final String propName = prop.getPropertyName();

            if (excludeAttrs == null || !excludeAttrs.contains(propName)) {
                final String className = clazz.getSimpleName();

                if ((prop.isRelationship() || prop.isEmbedded()) && !excludeClasses.contains(prop.getEntityType())) {
                    final Class entityType = prop.getEntityType();

                    if (currDepth > 1 || includeClasses.contains(entityType)) {
                        scan(attrMap, postProcessMap, entityType, currDepth - 1);
                    }

                    if (attrMap.keySet().contains(entityType)) {
                        log.trace("scan: Adding prop {}.{} => {}", className, propName, entityType.getSimpleName());
                        attrs.add(new CopyGroupAttribute(propName, entityType));
                    } else {
                        log.trace("scan: Adding prop {}.{} => PENDING", className, propName);
                        final CopyGroupAttribute cga = new CopyGroupAttribute(propName, null);
                        attrs.add(cga);
                        postProcessMap.put(entityType, cga);
                    }
                } else {
                    log.trace("scan: Adding prop {}.{}", className, propName);
                    attrs.add(new CopyGroupAttribute(propName, null));
                }
            }
        }
    }
}
