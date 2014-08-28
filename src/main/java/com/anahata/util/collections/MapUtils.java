/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Pablo Rodriguez Pina (pablo at anahata-it.com)
 */
public final class MapUtils {
    
    
    public static<K,V> List<K> getKeysForValue(Map<K, V> map, V value) {
        List<K> list = new ArrayList<K>();
        for (Map.Entry<K,V> entry: map.entrySet()) {
            if (entry.getValue().equals(value)) {
                list.add(entry.getKey());
            }
        }
        return list;
    }
    
    public static<K,V> K getKeyForValue(Map<K, V> map, V value) {
        
        
        for (Map.Entry<K,V> entry: map.entrySet()) {
            if (entry.getValue().equals(value)) {
                return entry.getKey();
            }
        }
        return null;
    }

}
