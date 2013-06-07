/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.io;

import java.util.Date;
/**
 * Listens for file modifications.
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public interface FileModificationListener {
    /**
     * Callback method to indicate a file has been modified.
     * 
     * @param monitor the monitor that was monitoring the file.
     * @param prevLastModified the previous modifed date.
     * @param newLastModified  the modification date.
     */
    public void fileModified(FileMonitor monitor, Date prevLastModified, Date newLastModified);
}
