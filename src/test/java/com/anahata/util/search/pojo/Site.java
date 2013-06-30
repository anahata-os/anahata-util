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
public class Site extends BaseClass {
    public Site(String attribute1, String attribute2) {
        super(attribute1, attribute2);
    }

    @ExpandSearch
    List<Contact> contacts = new ArrayList<>();

    public List<Contact> getContacts() {
        return contacts;
    }

    @Override
    public String toString() {
        String ret = super.toString();
        for (Contact contact : contacts) {
            ret += "\n\t\t" + contact;
        }
        return ret;

    }
}
