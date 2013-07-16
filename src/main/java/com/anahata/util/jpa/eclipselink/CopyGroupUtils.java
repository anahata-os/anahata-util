package com.anahata.util.jpa.eclipselink;

import com.anahata.util.jpa.JPAPropertyUtils;
import com.anahata.util.jpa.JpaPropertyDescriptor;
import java.util.Map;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;
import org.eclipse.persistence.sessions.CopyGroup;

/**
 * Utility class to create EclipseLink Copy Groups.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CopyGroupUtils {
    /**
     * Add all JPA attributes to a new attribute group.
     *
     * @param c The class. Required.
     * @return The copy group.
     * @throws NullPointerException If c is null.
     */
    public static CopyGroup allAttributes(Class c) {
        Validate.notNull(c);
        CopyGroup cg = new CopyGroup();
        Map<String, JpaPropertyDescriptor> props = JPAPropertyUtils.describe(c);
        cg.addAttributes(props.keySet());
        return cg;
    }

    /**
     * Add all JPA attributes to the given attribute group.
     *
     * @param cg The copy group. Required.
     * @param c  The class. Required.
     * @throws NullPointerException If any arg is null.
     */
    public static void addAllAttributes(CopyGroup cg, Class c) {
        Validate.notNull(cg);
        Validate.notNull(c);
        Map<String, JpaPropertyDescriptor> props = JPAPropertyUtils.describe(c);
        cg.addAttributes(props.keySet());
    }
}
