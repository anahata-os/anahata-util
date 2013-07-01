/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.search.pojo;

import com.anahata.util.model.Activatable;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;

/**
 * {@link PojoFilter} implementation for {@link Activatable} interface.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor(access = AccessLevel.MODULE)
public class ActiveFilter implements PojoFilter {
    public static ActiveFilter INSTANCE = new ActiveFilter();

    @Override
    public boolean matches(Object pojo) {
        if (pojo instanceof Activatable) {
            return ((Activatable) pojo).isActive();
        }
        return true;
    }
}
