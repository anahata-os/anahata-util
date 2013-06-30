package com.anahata.util.model.company;

import com.anahata.util.model.company.AbnSearchResultImpl.EntityStatus;
import java.util.Date;

/**
 * A search result from looking up ABN details.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public interface AbnSearchResult {
    public String getAbn();

    public boolean isException();

    public Date getRecordLastUpdatedDate();

    public String getOrganisationName();

    public String getExceptionDescription();

    public boolean isCurrent();

    public EntityStatus getEntityStatus();

    public String getAsicNumber();

    public String getEntityTypeDescription();

    public String getMainTradingName();

    public String getMainPostcode();

    public String getMainState();

    public String getAbrURL();

    public String getAsicURL();
}
