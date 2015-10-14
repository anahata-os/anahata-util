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

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.Validate;

/**
 * Criteria for full text based queries.
 *
 * @author pablo
 */
@Getter
@Setter
public class FullTextCriteria {
    /**
     * The text query.
     */
    private String query;

    /**
     * Whether all tokens in {@link query} should match
     */
    private boolean matchAllTokens;

    /**
     * Whether to expand the search to nested objects following {@link ExpandSearch} annotation. Default is true
     */
    private boolean expandSearch = true;

    /**
     * Immutable list of tokens parsed from {@link #query}.
     */
    @Setter(AccessLevel.NONE)
    private SearchTokens searchTokens;

    /**
     * Constructor specifying non
     *
     * @param query
     * @param matchAllTokens
     * @param expandSearch  
     */
    public FullTextCriteria(String query, boolean matchAllTokens, boolean expandSearch) {
        setQuery(query);
        this.matchAllTokens = matchAllTokens;
        this.expandSearch = expandSearch;
    }

    /**
     * Sets the full text query.
     *
     * @param query
     */
    public final void setQuery(String query) {
        Validate.notNull(query, "query can not be null");
        Validate.notNull(query.trim().isEmpty(), "query can not be empty");
        this.query = query;
        this.searchTokens = new SearchTokens(query);
    }
}
