package com.anahata.util.jpa.eclipselink;

import org.eclipse.persistence.sessions.CopyGroup;

/**
 * Create instances of copygroups for a base class.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public interface CopyGroupFactory {
    public CopyGroup newInstance();
}
