/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.search.pojo;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.Entity;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Entity
public class Company extends BaseClass {
    public Company(String attribute1, String attribute2) {
        super(attribute1, attribute2);
    }

    @ExpandSearch
    List<Site> sites = new ArrayList<>();

    public List<Site> getSites() {
        return sites;
    }

    @Override
    public String toString() {
        String ret = super.toString();
        for (Site site : sites) {
            ret += "\n\t" + site;
        }
        return ret;

    }
}
