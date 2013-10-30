package com.anahata.util.plaf;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Slf4j
public class JniUtils {
    public static void loadPackagedLibrary(String resource) {

        try {
            // have to use a stream
            URL url = JniUtils.class.getResource(resource);
            String fileName = url.getFile();
            File fileOut = File.createTempFile("anahata-jni-utils", fileName);
            try (InputStream in = url.openStream(); OutputStream out = new FileOutputStream(fileOut)) {
                log.info("Writing native library " + url.getFile() + " to: " + fileOut.getAbsolutePath());
                IOUtils.copy(in, out);
            }
            log.info("Writing native library " + url.getFile() + " to: " + fileOut.getAbsolutePath());
            System.load(fileOut.toString());
        } catch (Exception e) {
            throw new RuntimeException("Failed to load required DLL", e);
        }
    }
}
