/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.io;

import com.anahata.util.plaf.AnahataFilenameUtils;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import org.apache.commons.io.FileUtils;

/**
 * Apache commons FileUtils extension.
 * 
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class AnahataFileUtils {
    /**
     * Creates a temp file with a specified name and data. The file will be created under a temp directory within the
     * temp dir for the only purpose of having the exact file name given in <tt>name</tt>.
     * 
     * Both file and containing directory are marked for deletion on JVM exit.
     *
     * @param name the file name
     * @param data the data
     * @return the temp file
     * @throws IOException
     */
    public static File createTempFile(String name, byte[] data) throws IOException {
        name = AnahataFilenameUtils.toValidFileName(name);
        File tempDir = FileUtils.getTempDirectory();
        tempDir = new File(tempDir, UUID.randomUUID().toString());
        tempDir.mkdirs();
        tempDir.deleteOnExit();
        File tempFile = new File(tempDir, name);
        tempFile.deleteOnExit();
        FileUtils.writeByteArrayToFile(tempFile, data);
        return tempFile;

    }
}
