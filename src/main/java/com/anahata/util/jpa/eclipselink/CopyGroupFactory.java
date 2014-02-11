package com.anahata.util.jpa.eclipselink;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.Validate;
import org.eclipse.persistence.sessions.CopyGroup;

/**
 * Create instances of copygroups for a base class.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Slf4j
public class CopyGroupFactory {
    private final Class baseClass;

    private final Map<Class, Set<CopyGroupAttribute>> attributes;

    private final Map<Class, CopyGroup> predefined;

    CopyGroupFactory(Class baseClass, Map<Class, Set<CopyGroupAttribute>> attributes, Map<Class, CopyGroup> predefined) {
        Validate.notNull(baseClass);
        Validate.notNull(attributes);
        Validate.isTrue(attributes.keySet().contains(baseClass), "Base class %s not present in attributes",
                baseClass.getSimpleName());
        this.baseClass = baseClass;
        this.attributes = attributes;
        this.predefined = predefined;
    }

    public CopyGroup newInstance() {
        Map<Class, CopyGroup> copyGroups = new HashMap<>();

        for (Class clazz : attributes.keySet()) {
            CopyGroup copyGroup = new CopyGroup();
            copyGroups.put(clazz, copyGroup);
        }

        for (Entry<Class, Set<CopyGroupAttribute>> attrEntry : attributes.entrySet()) {
            CopyGroup copyGroup = copyGroups.get(attrEntry.getKey());

            for (CopyGroupAttribute attr : attrEntry.getValue()) {
                if (attr.getRefClass() == null) {
                    log.trace("Adding simple attribute {}.{}", attrEntry.getKey().getSimpleName(), attr.getName());
                    copyGroup.addAttribute(attr.getName());
                } else {
                    CopyGroup refCopyGroup = predefined.get(attr.getRefClass());
                    if (refCopyGroup == null) {
                        log.trace("No predefined copygroup for class " + attr.getRefClass());
                        refCopyGroup = copyGroups.get(attr.getRefClass());
                    } else {
                        log.debug("Found predefined copygroup for class " + attr.getRefClass());
                    }
                    Validate.notNull(refCopyGroup, "Could not find copygroup for class: %s",
                            attr.getRefClass().getSimpleName());
                    log.trace("Adding copygroup attribute {}.{}", attrEntry.getKey().getSimpleName(), attr.getName());
                    copyGroup.addAttribute(attr.getName(), refCopyGroup);
                }
            }
        }

        return copyGroups.get(baseClass);
    }
}
