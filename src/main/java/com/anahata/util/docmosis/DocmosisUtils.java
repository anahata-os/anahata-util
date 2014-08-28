/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.docmosis;

import com.anahata.util.io.FileModificationListener;
import com.anahata.util.io.FileMonitor;
import com.anahata.util.plaf.OSUtils;
import com.anahata.util.plaf.ProcessUtils;
import java.io.File;
import java.util.Date;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Utility methods for working with Docmosis.
 * 
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class DocmosisUtils {
    /**
     * Gets the executable libreoffice file by looking up soffice.exe in the windows PATH or soffice in linux path.
     *
     * @see {@link OSUtils#findExecutableOnPath(java.lang.String, java.lang.String, java.lang.String) }
     * @return the executable libreoffice file.
     */
    public static File getLibreOfficeExecutable() {
        File libreOfficeExecutalbe = OSUtils.findExecutableOnPath("soffice.exe", "soffice", "soffice");
        return libreOfficeExecutalbe;
    }
    
    /**
     * Checks if libreoffice is installed and available on system's PATH.
     * @see #getLibreOfficeExecutable() 
     * @return true if available, false if not.
     */
    public static boolean isLibreOfficeExecutableOnSystemPath() {
        return getLibreOfficeExecutable() != null;
    }
    
    /**
     * Edits a file in libreoffice.
     * 
     * @param name the name of the file
     * @param data the content of the file
     * @param listener listenes for changes to the file
     * @throws Exception 
     */
    public static void editInLibreOffice(String name, byte[] data, FileModificationListener listener) throws Exception  {        
        if (isLibreOfficeExecutableOnSystemPath()) {
            ProcessUtils.editFile(getLibreOfficeExecutable(), name, ".~lock.%s#", data, listener);
        } else {
            throw new IllegalStateException("LibreOffice not found on system path");
        }
    }
    
    public static void main(String[] args) throws Exception {
        editInLibreOffice("popo.txt", "some text".getBytes(), new FileModificationListener() {
            @Override
            public void fileModified(FileMonitor monitor, Date prevLastModified, Date newLastModified) {
                System.out.println("!!! File modified");
            }
        });
        while (true) {
            Thread.sleep(500);
        }
        
    }
    
    
}
