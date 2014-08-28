/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.compress;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.apache.commons.io.IOUtils;

/**
 * Zip file helpers.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ZipUtils {
    /**
     * Get a zip file entry matching a string suffix.
     *
     * @param zipFile The zip file.
     * @param suffix  The suffix.
     * @return The string value of the entry, or null if not found.
     * @throws RuntimeException If there's an error reading the zip file.
     */
    public static String getString(@NonNull byte[] zipFile, @NonNull String suffix) {
        try (ZipInputStream stream = new ZipInputStream(new ByteArrayInputStream(zipFile))) {
            ZipEntry entry;

            while ((entry = stream.getNextEntry()) != null) {
                if (entry.getName().endsWith(suffix)) {
                    return new String(IOUtils.toByteArray(stream));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return null;
    }
    
    public static byte[] replaceString(@NonNull byte[] zipFile, @NonNull String suffix, @NonNull String value) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        
        try (ZipInputStream istream = new ZipInputStream(new ByteArrayInputStream(zipFile));
                ZipOutputStream ostream = new ZipOutputStream(baos)) {
            ZipEntry entry;
            byte[] buf = new byte[1024];
            
            while ((entry = istream.getNextEntry()) != null) {
                if (entry.getName().endsWith(suffix)) {
                    ZipEntry newEntry = new ZipEntry(entry.getName());
                    ostream.putNextEntry(newEntry);
                    ostream.write(value.getBytes());
                } else {
                    ostream.putNextEntry(entry);
                    int len;

                    while ((len = istream.read(buf)) > 0) {
                        ostream.write(buf, 0, len);
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        
        return baos.toByteArray();
    }
}
