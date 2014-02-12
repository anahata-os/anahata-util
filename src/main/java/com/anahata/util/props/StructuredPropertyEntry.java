/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.props;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * A structured property key/value pair. Immutable.
 * 
 * @param <T> The value type.
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@AllArgsConstructor
@EqualsAndHashCode
@Getter
public class StructuredPropertyEntry<T> {
    private final String key;
    
    private final T value;
}
