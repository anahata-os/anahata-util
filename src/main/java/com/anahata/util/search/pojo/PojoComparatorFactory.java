/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.search.pojo;

import java.util.Comparator;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public interface PojoComparatorFactory {
    public <T> Comparator<T> getComparator(Class<T> collectionType);
}
