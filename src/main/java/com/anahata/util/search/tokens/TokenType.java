/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.search.tokens;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public enum TokenType {
    /**
     * single word token.
     */
    BASIC,
    /**
     * a group of words surrounded by quotes.
     */
    QUOTED,
    /**
     * an aggregation of basic and/or quote tokens.
     */
    COMPOSITE
}
