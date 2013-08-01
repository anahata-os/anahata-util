package com.anahata.util.abn;

import au.gov.business.abr.abrxmlsearch.*;
import com.anahata.util.abn.*;
import com.anahata.util.model.company.AbnSearchResult;
import com.anahata.util.model.company.AbnSearchResultImpl;
import com.anahata.util.model.location.AustralianState;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.JAXBElement;
import javax.xml.soap.*;
import org.apache.commons.lang3.ArrayUtils;

/**
 * ABN lookup service.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class AbnLookupServiceImpl implements AbnLookupService {
    private static final String GUID = "b6deb1f5-31c9-4b43-beb8-2bac14bcfda0";

    @Override
    public AbnSearchResult lookup(String abn, boolean includeHistorical) {        
        
        Payload p = new ABRXMLSearch().getABRXMLSearchSoap12().abrSearchByABN(abn, encodeBooleanParam(includeHistorical), GUID);
        Response response = p.getResponse();
        return new AbnSearchResultImpl(response);
    }

    @Override
    public List<AbnSearchResult> lookupName(String companyName) {
        return lookupName(companyName, AustralianState.values());
    }
    
    @Override
    public List<AbnSearchResult> lookupName(String companyName, AustralianState... states) {
        
        String nsw = encodeBooleanParam(ArrayUtils.contains(states, AustralianState.NSW));
        String sa = encodeBooleanParam(ArrayUtils.contains(states, AustralianState.SA));
        String act = encodeBooleanParam(ArrayUtils.contains(states, AustralianState.ACT));
        String vic = encodeBooleanParam(ArrayUtils.contains(states, AustralianState.VIC));
        String wa = encodeBooleanParam(ArrayUtils.contains(states, AustralianState.WA));
        String nt = encodeBooleanParam(ArrayUtils.contains(states, AustralianState.NT));
        String qld = encodeBooleanParam(ArrayUtils.contains(states, AustralianState.QLD));
        String tas = encodeBooleanParam(ArrayUtils.contains(states, AustralianState.TAS));
        
        List<AbnSearchResult> l = new ArrayList<>();
        Payload p = new ABRXMLSearch().getABRXMLSearchSoap12().abrSearchByNameAdvancedSimpleProtocol2012(
                companyName, "",
                "", "", "", nsw, sa, act, vic, wa, nt, qld, tas, GUID, "Narrow", "", "100");
        if (p.getResponse().getException()==null) {
            List<SearchResultsRecord> searchResultsRecord = p.getResponse().getSearchResultsList().getSearchResultsRecord();
            for (SearchResultsRecord searchResultsRecord1 : searchResultsRecord) {
                AbnSearchResult sr = new AbnSearchResultImpl(searchResultsRecord1);
                if (sr.isCurrent()) {
                    l.add(sr);
                }
            }
        } 
        return l;
    }
    
    private static String encodeBooleanParam(boolean value) {
        if (value) {
            return "Y";
        } else {
            return "N";
        }
    }
}
