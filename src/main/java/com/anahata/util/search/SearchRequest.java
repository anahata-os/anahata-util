package com.anahata.util.search;

import com.anahata.util.model.company.CompanySortKey;
import com.anahata.util.search.pojo.ExpandSearch;
import java.io.Serializable;
import lombok.*;
import org.apache.commons.lang3.Validate;

/**
 * Contains the information required to perform a search.
 *
 * @author pablo
 */
@Getter
@Setter
@ToString
@NoArgsConstructor
public class SearchRequest implements Serializable {
    /**
     * The search query.
     */
    @Setter(AccessLevel.NONE)
    private String query = "";
    
    /**
     * Include deleted records.
     */
    private boolean includeDeleted;

    /**
     * The sort key.
     */
    private Enum sortKey;

    /**
     * Whether to sort ascending
     */
    private boolean sortAscending;
    
    /**
     * Whether all tokens in {@link #query} should be matched.
     */
    private boolean matchAllTokens;
    
    /**
     * Whether to expand the search to child tables following {@link ExpandSearch} annotation.
     */
    private boolean expandSearch = true;

    /**
     * The results start page (First page is 0).
     */
    @Setter(AccessLevel.NONE)
    private int startPage = 0;

    /**
     * The number of elements per page.
     */
    @Setter(AccessLevel.NONE)
    private int pageSize = 100;

    /**
     * Sets the query, converting nulls to empty strings and trimming the string.
     *
     * @param query the query,
     */
    public void setQuery(String query) {
        if (query == null) {
            query = "";
        }
        this.query = query.trim();
    }

    /**
     * Sets the page size (must be > 0)
     *
     * @param pageSize the page size.
     */
    public void setPageSize(int pageSize) {
        Validate.isTrue(pageSize > 0, "pageSize must be > 0");
        this.pageSize = pageSize;
    }

    /**
     * Sets the page size (must be >= 0)
     *
     * @param startPage the first page.
     */
    public void setStartPage(int startPage) {
        Validate.isTrue(startPage >= 0, "startPage must be >= 0");
        this.startPage = startPage;
    }

    /**
     * Checks if the search query is empty.
     *
     * @return true if the query is empty.
     */
    public boolean isEmptyQuery() {
        return query.length() == 0;
    }

    /**
     * Returns index of the first element (start page x page size).
     *
     * @return the index of the first element.
     */
    public int getStartIndex() {
        return pageSize * startPage;
    }
    
    /**
     * Creates an autocomplete search request. (start page 0, page size 7, exclude deleted)
     * 
     * @param text the autocomplete Text
     * @return the configured SearchRequest.
     */
    public static SearchRequest newAutocomplete(String text) {
        SearchRequest sr = new SearchRequest();
        sr.setQuery(text);
        sr.setPageSize(7);
        sr.setStartPage(0);
        sr.setExpandSearch(false);
        sr.setMatchAllTokens(true);
        sr.setSortKey(CompanySortKey.SCORE);
        sr.setIncludeDeleted(false);
        return sr;
    }
}
