/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.address.au;

import com.anahata.util.sysparam.AnahataUtilConfig;
import com.anahata.util.xml.XMLUtils;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.ParserConfigurationException;
import lombok.NoArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.MultiThreadedHttpConnectionManager;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.lang3.Validate;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/**
 * Australia Post Postcode (PC) Service. When used via CDI, auth key is read from AnahataUtilConfig.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Slf4j
@ApplicationScoped
@NoArgsConstructor
public class AusPostPostcodeService {
    /**
     * AnahataUtil properties
     */
    @Inject
    private AnahataUtilConfig config;

    /**
     * Authentication HTTP header name.
     */
    private static String AUTH_KEY_HEADER_NAME = "AUTH-KEY";

    /**
     * Web Service URL
     */
    private static String URL = "http://auspost.com.au/api/postcode/search.xml?q=";

    /**
     * Single http client.
     */
    private static final HttpClient client = new HttpClient(new MultiThreadedHttpConnectionManager());

    /*
     * API key
     */
    private String authKey;

    /**
     * Constructor specifying Auth key for non-cdi usage.
     *
     * @param authKey
     */
    public AusPostPostcodeService(String authKey) {
        this.authKey = authKey;
    }

    @PostConstruct
    private void init() {
        this.authKey = config.getAusPostApiKey();
        Validate.notNull(authKey, "AusPost API key not found");
    }

    /**
     * Looks up a list of matching localities by a prefix token of at least 3 charactesr.
     *
     * @param locality the locality. Required with a minium of 3 characters.
     * @param state the state the state. Optional to filter results.
     * @return the list of matching localities
     */
    public List<Locality> lookupLocality(String locality, String state) {
        Validate.notNull(locality, "locality is required");
        Validate.isTrue(locality.trim().length() >= 3, "locality must be at least 3 characters long");
        return lookupImpl(locality.trim(), state);
    }

    /**
     * Looks up the localities for a given postcode.
     *
     * @param postcode the postcode
     * @param state the state. Optional to filter results.
     * @return the matching localities
     */
    public List<Locality> lookupPostcode(String postcode, String state) {
        Validate.notNull(postcode, "postcode is required");
        Validate.isTrue(postcode.length() == 4, "postcode should be 4 digits");
        for (char c : postcode.toCharArray()) {
            Validate.isTrue(Character.isDigit(c), "postcode should be 4 digits");
        }
        return lookupImpl(postcode, state);
    }

    /**
     * Calls the AusPost PostcodeService.
     *
     * @param q the query. Required
     * @param state the state
     * @return the list of matching localities
     */
    private List<Locality> lookupImpl(String q, String state) {

        GetMethod method = null;

        try {

            StringBuilder sb = new StringBuilder(URL);
            sb.append(URLEncoder.encode(q, "UTF-8"));

            if (state != null) {
                sb.append("&state=");
                sb.append(state);
            }

            method = new GetMethod(sb.toString());
            method.setRequestHeader(AUTH_KEY_HEADER_NAME, authKey);
            client.executeMethod(method);
            Document d = XMLUtils.DOMParseXML(method.getResponseBodyAsStream());
            NodeList localities = d.getChildNodes().item(0).getChildNodes();
            List<Locality> ret = new ArrayList<>();

            for (int i = 0; i < localities.getLength(); i++) {
                Node locality = localities.item(i);
                Locality l = new Locality();
                l.setCategory(XMLUtils.getNodeText(locality, "category"));
                l.setId(XMLUtils.getNodeText(locality, "id"));
                l.setLatitude(XMLUtils.getNodeText(locality, "latitude"));
                l.setLongitude(XMLUtils.getNodeText(locality, "logitude"));
                l.setLocation(XMLUtils.getNodeText(locality, "location"));
                l.setPostcode(XMLUtils.getNodeText(locality, "postcode"));
                l.setState(XMLUtils.getNodeText(locality, "state"));
                ret.add(l);
            }

            return ret;

        } catch (IOException | SAXException | ParserConfigurationException | FactoryConfigurationError ex) {
            throw new RuntimeException(ex);
        } finally {
            if (method != null) {
                method.releaseConnection();
            }
        }
    }
}
