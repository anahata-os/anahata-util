/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.search.pojo;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class BaseClass {
    private static int ID = 1;

    private final int id = ID++;

    protected final String attribute1;

    protected final String attribute2;

    public BaseClass(String attribute1, String attribute2) {
        this.attribute1 = attribute1;
        this.attribute2 = attribute2;
    }

    public int getId() {
        return id;
    }

    public String getAttribute1() {
        return attribute1;
    }

    public String getAttribute2() {
        return attribute2;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " {" + "id=" + id + ", attribute1=" + attribute1 + ", attribute2=" + attribute2 + '}';
    }
}
