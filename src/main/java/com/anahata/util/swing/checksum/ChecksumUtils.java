/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.swing.checksum;

import java.util.zip.CRC32;
import java.util.zip.Checksum;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 * Utility class to quickly calculate checksums.
 * 
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ChecksumUtils {
    /**
     * Calculates the crc32 of a byte array using CRC32.
     * @param bytes the byte array
     * @return the checksum
     */
    public static long crc32(byte[] bytes) {
        Validate.notNull(bytes, "bytes is required");
        Checksum checksum = new CRC32();
        checksum.update(bytes, 0, bytes.length);
        long lngChecksum = checksum.getValue();        
        return lngChecksum;
    }
}

