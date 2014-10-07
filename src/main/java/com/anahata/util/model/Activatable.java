package com.anahata.util.model;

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


/**
 * Identifies a domain object as being able to be set as active and inactive.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public interface Activatable {
    /**
     * Determine if the object is active.
     * 
     * @return true if active, false if not.
     */
    public boolean isActive();
    
    /**
     * Set the active status of this object.
     * 
     * @param active The active status.
     */
    public void setActive(boolean active);
}
