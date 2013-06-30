/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.search.pojo;

import javax.persistence.Entity;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Entity
public class Contact extends BaseClass {
    public Contact(String attribute1, String attribute2) {
        super(attribute1, attribute2);
    }
}
