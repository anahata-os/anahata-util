package com.anahata.util.jpa.eclipselink;

/*
 * #%L
 * anahata-util
 * %%
 * Copyright (C) 2012 - 2014 <A HREF="http://www.anahata.uno">Anahata Technologies Pty Ltd</A>
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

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
public final class AttributeGroupUtils {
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
     * @param c   The class. Required.
     * @throws NullPointerException If any arg is null.
     */
    public static void addAllAttributes(AttributeGroup att, Class c) {
        Validate.notNull(att);
        Validate.notNull(c);
        Map<String, JpaPropertyDescriptor> props = JPAPropertyUtils.describe(c);
        att.addAttributes(props.keySet());
    }

    public static Set<String> allAttributeNames(Class... types) {
        Set<String> set = new HashSet<>();

        for (Class c : types) {
            set.addAll(JPAPropertyUtils.describe(c).keySet());
        }

        return set;
    }
}
