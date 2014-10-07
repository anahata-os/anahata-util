/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.io;

/*
 * #%L
 * anahata-util
 * %%
 * Copyright (C) 2012 - 2014 <A HREF="http://www.anahata.uno">Anahata Technologies Pty Ltd</A>
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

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
