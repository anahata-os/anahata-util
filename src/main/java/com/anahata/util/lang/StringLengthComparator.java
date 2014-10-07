package com.anahata.util.lang;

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

import java.util.Comparator;

/**
 * Sorts strings by length.
 *
 * TODO Move to AnahataUtil.
 *
 * @author pablo
 */
public final class StringLengthComparator implements Comparator<String> {
    public static StringLengthComparator INSTANCE = new StringLengthComparator();

    @Override
    public int compare(String o1, String o2) {
        if (o1 == null) {
            o1 = "";
        }
        
        if (o2 == null) {
            o2 = "";
        }
        
        return o2.length() - o1.length();
    }
}
