/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.lang;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Extension of commons collections Collectionutils class.
 * 
 * @author pablo7
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AnahataCollectionUtils {
    /**
     * Splits a collation into chunks of a given size.
     * 
     * //TODO unit test.
     * 
     * @param <T> the col type
     * @param col the collection
     * @param maxSize the chunk max size
     * @return the list of collections.
     */
    public static <T> List<List<T>> split(Collection<T> col, int maxSize) {
        List<T> list = new ArrayList<>(col);
        if (col.size() <= maxSize) {
            return Collections.singletonList(list);
        } else {
            List<List<T>> ret = new ArrayList<>();
            int startIdx = 0;
            int endIdx = maxSize;
            while (startIdx < endIdx) {
                List<T> chunk = list.subList(startIdx, endIdx);
                ret.add(chunk);
                startIdx = endIdx;
                endIdx = Math.min(list.size(), (startIdx + maxSize));
            }
            return ret;
        }
    }
}
