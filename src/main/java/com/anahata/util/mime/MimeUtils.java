package com.anahata.util.mime;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.apache.commons.lang3.Validate;
import org.apache.tika.detect.DefaultDetector;
import org.apache.tika.detect.Detector;
import org.apache.tika.detect.NameDetector;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;

/**
 * Utility class to work with mime types. Uses Apache Tika.
 *
 * @author pablo
 */
public class MimeUtils {
    /**
     * Returns the mime type of a file.
     *
     * @param file the filw whose input type we want to detect. Required.
     * @return the mime type
     * @throws IOException
     */
    public static String getMimeType(java.io.File file) throws IOException {
        Validate.notNull(file, "File is required");
        Detector dd = new DefaultDetector();
        Metadata m = new Metadata();
        m.set(Metadata.RESOURCE_NAME_KEY, file.getName());
        try (TikaInputStream is = TikaInputStream.get(file)) {
            return dd.detect(is, m).toString();
        }
    }
    
    /**
     * Returns the mime type of a byte array.
     *
     * @param data the file data.
     * @param fileName the file name.
     * @return the mime type
     * @throws IOException
     */
    public static String getMimeType(byte[] data, String fileName) throws IOException {        
        Validate.notNull(data, "data is required");
        Validate.notNull(fileName, "File name is required");
        Detector dd = new DefaultDetector();
        Metadata m = new Metadata();
        m.set(Metadata.RESOURCE_NAME_KEY, fileName);
        try (TikaInputStream is = TikaInputStream.get(new ByteArrayInputStream(data))) {
            return dd.detect(is, m).toString();
        }
    }
}
