package com.anahata.util.search.pojo;

/**
 * Filter for pojos.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public interface PojoFilter {
    public boolean matches(Object pojo);
}
