/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.search;

import com.anahata.util.search.tokens.SearchTokens;
import com.anahata.util.search.pojo.ExpandSearch;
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
