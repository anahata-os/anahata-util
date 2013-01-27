package com.anahata.util.logging;

import org.eclipse.persistence.logging.AbstractSessionLog;
import org.eclipse.persistence.logging.SessionLogEntry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class implements an EclipseLink SessionLog to redirect logging through SLF4J. To enable it in EclipseLink,
 * use property eclipselink.logging.logger in persistence.xml, setting this class to the value.
 * 
 * //TODO Move to AnahataUtil?
 *
 * @author Robert Nagajek
 */
public class EclipseLinkSlf4jLogger extends AbstractSessionLog {
    @Override
    public void log(SessionLogEntry sessionLogEntry) {
        final String message = formatMessage(sessionLogEntry);
        final String nameSpace = sessionLogEntry.getNameSpace();
        final Throwable exception = sessionLogEntry.getException();
        final Logger log = LoggerFactory.getLogger(nameSpace == null ? "eclipselink" : "eclipselink." + nameSpace);
        
        switch (sessionLogEntry.getLevel()) {
            case SEVERE:
                if (exception != null) {
                    log.error(message, exception);
                } else {
                    log.error(message);
                }
                
                break;
                
            case WARNING:
                if (exception != null) {
                    log.warn(message, exception);
                } else {
                    log.warn(message);
                }
                
                break;
                
            case INFO:
                if (exception != null) {
                    log.info(message, exception);
                } else {
                    log.info(message);
                }
                
                break;
                
            case CONFIG:
                if (exception != null) {
                    log.debug(message, exception);
                } else {
                    log.debug(message);
                }
                
                break;
                
            case FINE:
                if (exception != null) {
                    log.debug(message, exception);
                } else {
                    log.debug(message);
                }
                
                break;
                
            case FINER:
                if (exception != null) {
                    log.debug(message, exception);
                } else {
                    log.debug(message);
                }
                
                break;
                
            case FINEST:
                if (exception != null) {
                    log.trace(message, exception);
                } else {
                    log.trace(message);
                }
                
                break;
                
            default:
                if (exception != null) {
                    log.debug(message, exception);
                } else {
                    log.debug(message);
                }
                
                break;
        }
    }
}
