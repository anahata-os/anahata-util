package com.anahata.util.logging.slf4j;

import com.anahata.util.error.StackTraceParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
class ErrorStreamMonitor extends Thread {
    private static final Logger log = LoggerFactory.getLogger("System.err");
    
    private static final boolean LOG_ENABLED = false;
    
    private static final long ERROR_TIMEOUT = 200L;
    
    private ErrorMonitoringPrintStream ps;
    
    public ErrorStreamMonitor(ErrorMonitoringPrintStream ps) {
        this.ps = ps;
    }
    
    @Override
    public void run() {
        long currTs = System.currentTimeMillis();
        log("Waiting");
        
        while (ps.isCollecting() && (currTs - ps.getLastLogTs()) < ERROR_TIMEOUT) {
            try {
                synchronized(this) {
                    wait(ERROR_TIMEOUT);
                }
            } catch (InterruptedException e) {
            }

            currTs = System.currentTimeMillis();
        }
        
        log("Logging");
        log.error("Unhandled exception caught from System.err", StackTraceParser.parse(ps.getBuffer()));
        ps.setCollecting(false);
        log("Exiting");
    }
    
    private void log(String message) {
        if (LOG_ENABLED) {
            System.out.println("ErrorStreamMonitor: " + message);
        }
    }
}
