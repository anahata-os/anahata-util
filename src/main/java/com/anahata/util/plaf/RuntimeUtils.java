/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.plaf;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.io.FileUtils;

/**
 *
 * Utility classes to work with the system runtime,
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class RuntimeUtils {

    /**
     * Gets a string indicating the memory stats (Free, total, max, used).
     *
     * @return the memory stats.
     */
    public static String getMemoryStats() {
        Runtime rt = Runtime.getRuntime();
        long total = rt.totalMemory();
        long max = rt.maxMemory();
        long used = total - rt.freeMemory();
        long free = max - used;
        StringBuilder st = new StringBuilder();
        st.append("Free: ").append(FileUtils.byteCountToDisplaySize(free)).
                append(", Used : ").append(FileUtils.byteCountToDisplaySize(used)).
                append(", Max Heap Size : ").append(FileUtils.byteCountToDisplaySize(max)).
                append(", Current Heap Size: ").append(FileUtils.byteCountToDisplaySize(total));

        return st.toString();
    }
}
