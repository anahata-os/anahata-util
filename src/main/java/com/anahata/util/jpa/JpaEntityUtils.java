/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.jpa;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.persistence.EntityManager;
import javax.persistence.metamodel.IdentifiableType;
import javax.persistence.metamodel.ManagedType;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.NonNull;

/**
 * General JPA entity utilities.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class JpaEntityUtils {
    /**
     * Return all managed classes in the entity manager in a map describing all subclasses for each one.
     * 
     * @param em The entity manager, required.
     * @return A map, keyed by class, with each value being a set of classes that can be in the subclass hierarchy of
     *         the class key.
     * @throws NullPointerException If em is null.
     */
    public static Map<Class, Set<Class>> getSubclasses(@NonNull EntityManager em) {
        Set<ManagedType<?>> types = em.getMetamodel().getManagedTypes();
        Map<Class, Set<Class>> classes = new HashMap<>();
        
        for (ManagedType<?> type : types) {
            Class cls = type.getJavaType();
            setClass(classes, cls, null);
            
            if (type instanceof IdentifiableType) {
                IdentifiableType itype = (IdentifiableType)type;
                IdentifiableType stype = itype.getSupertype();
                
                while (stype != null) {
                    Class scls = stype.getJavaType();
                    setClass(classes, scls, cls);
                    cls = scls;
                    stype = stype.getSupertype();
                }
            }
        }
        
        return classes;
    }
    
    private static Set<Class> setClass(Map<Class, Set<Class>> classes, Class cls, Class subCls) {
        Set<Class> subs = classes.get(cls);

        if (subs == null) {
            subs = new HashSet<>();
            classes.put(cls, subs);
        }
        
        if (subCls != null) {
            subs.add(subCls);
            Set<Class> subs2 = classes.get(subCls);
            
            if (subs2 != null) {
                subs.addAll(subs2);
            }
        }
        
        return subs;
    }
}
