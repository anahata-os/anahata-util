/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.plaf;

import com.anahata.util.io.AnahataFileUtils;
import com.anahata.util.io.FileModificationListener;
import com.anahata.util.io.FileMonitor;
import java.io.File;
import java.io.IOException;
import lombok.extern.slf4j.Slf4j;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Slf4j
public class ProcessUtils {
    
    public static void editFile(File editor, String name, byte[] data, FileModificationListener listener) throws
            IOException, InterruptedException {
        File file = AnahataFileUtils.createTempFile(name, data);
        ProcessBuilder pb = new ProcessBuilder(editor.getAbsolutePath(), file.getAbsolutePath());
        pb.directory(file.getParentFile());
        log.debug("Launching {} {} ", editor, name);
        Process process = pb.start();
        FileMonitor fm = new FileMonitor(file, listener);
        int exitCode = process.waitFor();
        log.debug("Editor Process {} {} finished with exit code: {} ", editor, name, exitCode);
        //fm.close();
    }
}
