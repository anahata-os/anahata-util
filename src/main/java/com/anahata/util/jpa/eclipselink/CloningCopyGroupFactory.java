/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.jpa.eclipselink;

import lombok.AllArgsConstructor;
import org.eclipse.persistence.sessions.CopyGroup;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor
public class CloningCopyGroupFactory implements CopyGroupFactory {

    private CopyGroup master;

    @Override
    public CopyGroup newInstance() {
        return master.clone();
    }

}
