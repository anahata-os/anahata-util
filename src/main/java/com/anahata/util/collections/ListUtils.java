/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.collections;

import java.util.Comparator;
import java.util.List;

/**
 *
 * @author pablo
 */
public class ListUtils {
    /**
     * Adds an element to a sorted list at the position corresponding to the sort order. This method helping
     * in keeping a non-autosortable List implementation (Such as a JavaFX ObservableList sorted).
     * 
     * @param list
     * @param object
     * @param comparator 
     */
    public static void addSorted(List list, Object object, Comparator comparator) {
        
        int currChildrenCount = list.size();

        int position = -1;
        for (int i = 0; i < currChildrenCount; i++) {

            Object object2 = list.get(i);
            int compareResult = comparator.compare(object, object2);
            if (compareResult < 0) {
                position = i;
                break;
            }
        }


        if (position != -1) {
            list.add(position, object);
        } else {
            //append at the end
            list.add(object);
        }
    }
}
