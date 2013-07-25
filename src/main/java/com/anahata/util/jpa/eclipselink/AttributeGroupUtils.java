package com.anahata.util.jpa.eclipselink;

import com.anahata.util.jpa.JPAPropertyUtils;
import com.anahata.util.jpa.JpaPropertyDescriptor;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;
import org.eclipse.persistence.queries.AttributeGroup;

/**
 * Utility class to create EclipseLink Attribute Groups.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class AttributeGroupUtils {
    /**
     * Add all JPA attributes to a new attribute group.
     * 
     * @param c The class. Required.
     * @return The attribute group.
     * @throws NullPointerException If c is null.
     */
    public static AttributeGroup allAttributes(Class c) {
        Validate.notNull(c);
        AttributeGroup att = new AttributeGroup();
        Map<String, JpaPropertyDescriptor> props = JPAPropertyUtils.describe(c);
        att.addAttributes(props.keySet());
        return att;
    }
    
    /**
     * Add all JPA attributes to the given attribute group.
     * 
     * @param att The attribute group. Required.
     * @param c The class. Required.
     * @throws NullPointerException If any arg is null.
     */
    public static void addAllAttributes(AttributeGroup att, Class c) {
        Validate.notNull(att);
        Validate.notNull(c);
        Map<String, JpaPropertyDescriptor> props = JPAPropertyUtils.describe(c);
        att.addAttributes(props.keySet());
    }
    
    public static Set<String> allAttributeNames(Class... types) {
        Set<String> set = new HashSet();
        for (Class c: types) {
            set.addAll(JPAPropertyUtils.describe(c).keySet());
        }
        return set;
    }
    
}
