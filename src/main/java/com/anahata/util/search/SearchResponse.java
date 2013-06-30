package com.anahata.util.search;

import java.io.Serializable;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Contains the results of a {@link SearchRequest}.
 *
 * @param <T> the type of the search results
 * @author pablo
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
public class SearchResponse<T> implements Serializable {
    /**
     * The search request which originated this response.
     */
    private SearchRequest request;

    /**
     * The results start page (First page is 0).
     */
    private long totalCount;

    /**
     * The search results.
     */
    private List<T> page;

    /**
     * Returns the total number of pages based on the total number of results and the page size specified in the
     * request. For example if the {@link #request} has 10 items per page and there are 11 results, this method will
     * return 2.
     *
     * @return the total number of pages.
     */
    public int getTotalPages() {
        return (int) Math.ceil((float) totalCount / request.getPageSize());
    }
}
