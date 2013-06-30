/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.model.company;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;

/**
 * Sort keys for company searches.
 *
 * @author pablo
 */
@AllArgsConstructor(access = AccessLevel.PACKAGE)
public enum CompanySortKey {
    SCORE("Similarity"),
    ID("Id"),
    NAME("Name"),
    ABN("Abn"),    
    ACTIVE("Active / Deleted");

    /**
     * The display value.
     */
    private String displayValue;

    /**
     * Returns display value.
     *
     * @return the display value
     */
    @Override
    public String toString() {
        return displayValue;
    }
}
