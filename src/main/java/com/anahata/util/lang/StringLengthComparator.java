package com.anahata.util.lang;

import java.util.Comparator;

/**
 * Sorts strings by length.
 *
 * TODO Move to AnahataUtil.
 *
 * @author pablo
 */
public final class StringLengthComparator implements Comparator<String> {
    public static StringLengthComparator INSTANCE = new StringLengthComparator();

    @Override
    public int compare(String o1, String o2) {
        if (o1 == null) {
            o1 = "";
        }
        
        if (o2 == null) {
            o2 = "";
        }
        
        return o2.length() - o1.length();
    }
}
