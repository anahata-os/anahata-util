package com.anahata.util.model.company;

import com.anahata.util.xml.XMLUtils;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;
import org.w3c.dom.Node;

/**
 * ABN search result details. Populated from a web service lookup. Immutable.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@AllArgsConstructor
@Getter
@ToString
public class AbnSearchResultImpl implements AbnSearchResult {
    private DateFormat dateFormat = new SimpleDateFormat("YYYY-MM-DD");

    private String abn;

    private boolean exception;

    private Date recordLastUpdatedDate;

    private String organisationName;

    private String exceptionDescription;

    private boolean current;

    private EntityStatus entityStatus;

    private String asicNumber;

    private String entityTypeDescription;

    private String mainTradingName;

    private String mainPostcode;

    private String mainState;

    public AbnSearchResultImpl(String abn, Node searchResultsPayload) {
        Validate.notNull(abn);
        Validate.notNull(searchResultsPayload);
        this.abn = abn;
        exception = XMLUtils.getNode(searchResultsPayload, "/ABRPayloadSearchResults/response/exception") != null;

        if (exception) {
            exceptionDescription = getString(searchResultsPayload, "/exception/exceptionDescription");
        } else {
            recordLastUpdatedDate = getDate(searchResultsPayload, "/businessEntity/recordLastUpdatedDate");
            organisationName = getString(searchResultsPayload, "/businessEntity/mainName/organisationName");
            current = getBoolean(searchResultsPayload, "/businessEntity/ABN/isCurrentIndicator");
            asicNumber = getString(searchResultsPayload,
                    "/businessEntity/ASICNumber");
            entityStatus = EntityStatus.valueOf(getString(searchResultsPayload,
                    "/businessEntity/entityStatus/entityStatusCode"));
            entityTypeDescription = getString(searchResultsPayload, "/businessEntity/entityType/entityDescription");
            mainTradingName = getString(searchResultsPayload, "/businessEntity/mainTradingName/organisationName");
            mainPostcode = getString(searchResultsPayload, "/businessEntity/mainBusinessPhysicalAddress/postcode");
            mainState = getString(searchResultsPayload, "/businessEntity/mainBusinessPhysicalAddress/stateCode");
        }
    }

    /**
     * Link to the URL of the ACN on the asic.gov.au website.
     *
     * @return the URL of the ACN on the asic.gov.au website.
     */
    @Override
    public String getAsicURL() {
        if (asicNumber != null) {
            //ASIC using ADF, ha ha
            return "https://connectonline.asic.gov.au/RegistrySearch/faces/adf.task-flow?adf.tfId=panelSearch&adf.tfDoc=/taskflows/panelSearch.xml&searchType=OrgAndBusNm&searchText=" + asicNumber;
        } else {
            return null;
        }
    }

    /**
     * Link to the URL of the ABN on the abr.business.gov.au web site
     *
     * @return the URL of the ABN on the abr.business.gov.au web site
     */
    @Override
    public String getAbrURL() {
        return "http://abr.business.gov.au/SearchByAbn.aspx?abn=" + StringUtils.remove(abn, " ");
    }

    //---------------------
    //Private methods
    //---------------------
    private String getString(Node searchResultsPayload, String path) {
        return XMLUtils.getNodeText(searchResultsPayload, "/ABRPayloadSearchResults/response" + path);
    }

    private Date getDate(Node searchResultsPayload, String path) {
        String string = getString(searchResultsPayload, path);
        if (string != null && !string.equals("0001-01-01")) {
            try {
                return dateFormat.parse(string);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            return null;
        }
    }

    private boolean getBoolean(Node searchResultsPayload, String path) {
        return "Y".equals(getString(searchResultsPayload, path));
    }

    public enum EntityStatus {
        Active,
        Cancelled;
    }
}
