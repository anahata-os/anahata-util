/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.progress;

/**
 * Simple interface to notify progress of a long running action.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public interface ProgressListener {
    void progress(double progress);
}
