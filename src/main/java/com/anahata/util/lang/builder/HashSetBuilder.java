package com.anahata.util.lang.builder;

import java.util.HashSet;
/**
 * Build a HashSet. Useful for auto-initializing sets in class attributes.
 *
 * @param <E> The contained value type.
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class HashSetBuilder<E> {
    private HashSet<E> set = new HashSet<>();
    
    /**
     * Add a HashSet value.
     * 
     * @param value The value.
     * @return This.
     */
    public HashSetBuilder<E> add(E value) {
        set.add(value);
        return this;
    }
    
    public HashSet<E> build() {
        return set;
    }
}
