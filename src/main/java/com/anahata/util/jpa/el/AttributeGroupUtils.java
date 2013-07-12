/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.jpa.el;

import com.anahata.util.jpa.JPAPropertyUtils;
import com.anahata.util.jpa.JpaPropertyDescriptor;
import java.util.Map;
import org.eclipse.persistence.queries.AttributeGroup;

/**
 * Utility class to create EclipseLink Attribute Groups.
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class AttributeGroupUtils {
    
    public static AttributeGroup allAttributes(Class c) {
        AttributeGroup att = new AttributeGroup();
        Map<String, JpaPropertyDescriptor> props = JPAPropertyUtils.describe(c);
        att.addAttributes(props.keySet());
        return att;
    }
}
