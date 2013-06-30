/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.search.pojo;

import com.anahata.util.formatting.Displayable;

/**
 * Interface for Java Types used in searches whose value at the database level is different than how the value is
 * displayed: e.g. Phone numbers, ABNs, etc.
 *
 * @author pablo
 */
public interface Searchable extends Displayable {
    /**
     * The raw value which is the target of search queries, this is the format in which it should be stored in the DB.
     *
     * @return the raw value
     */
    public String getValue();
}
