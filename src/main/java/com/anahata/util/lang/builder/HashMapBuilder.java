package com.anahata.util.lang.builder;

import java.util.HashMap;

/**
 * Build a HashMap. Useful for auto-initializing maps in class attributes.
 *
 * @param <K> The key type.
 * @param <V> The value type.
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class HashMapBuilder<K, V> {
    private HashMap<K, V> map = new HashMap<>();
    
    /**
     * Add a key / value pair to the HashMap.
     * 
     * @param key   The key value.
     * @param value The value.
     * @return This.
     */
    public HashMapBuilder<K, V> add(K key, V value) {
        map.put(key, value);
        return this;
    }
    
    /**
     * Build the HashMap.
     * 
     * @return The HashMap.
     */
    public HashMap<K, V> build() {
        return map;
    }
}
