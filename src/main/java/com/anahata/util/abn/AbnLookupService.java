package com.anahata.util.abn;

import com.anahata.util.abn.ABNInfo;
import com.anahata.util.model.company.AbnSearchResult;
import com.anahata.util.model.location.AustralianState;
import java.util.List;

/**
 * Lookup Australian company ABN details.
 * <p/>
 * TODO Move to anahata-util.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public interface AbnLookupService {
    /**
     * Lookup company ABN details.
     *
     * @param abn The abn number. Can be null.
     * @param includeHistorical Set to true to include historical data, false to exclude.
     * @return The abn search result. Will be null if a null abn was passed in.
     */
    public AbnSearchResult lookup(String abn, boolean includeHistorical);
    
    /**
     * Lookup company ABN details.
     *
     * @param companyName The Company Name. Can be null.
     * @return The list of matched search results. .
     */
    public List<AbnSearchResult> lookupName(String companyName);
    
    public List<AbnSearchResult> lookupName(String companyName, AustralianState... states);
}
