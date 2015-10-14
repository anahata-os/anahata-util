package com.anahata.yam.model.search;

/*
 * #%L
 * yam-core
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

import com.anahata.util.model.Activatable;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;

/**
 * {@link PojoFilter} implementation for {@link Activatable} interface.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor(access = AccessLevel.MODULE)
public class ActiveFilter implements PojoFilter<Object> {
    public static ActiveFilter INSTANCE = new ActiveFilter();

    @Override
    public boolean matches(Object pojo) {
        if (pojo instanceof Activatable) {
            return ((Activatable) pojo).isActive();
        }
        return true;
    }
}
