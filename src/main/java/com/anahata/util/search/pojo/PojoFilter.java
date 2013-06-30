/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.search.pojo;

/**
 * Filter for pojos.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public interface PojoFilter {
    public boolean matches(Object pojo);
}
