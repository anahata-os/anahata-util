/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.logging.logback;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.joran.JoranConfigurator;
import ch.qos.logback.core.joran.spi.JoranException;
import ch.qos.logback.core.util.StatusPrinter;
import com.anahata.util.io.FileModificationListener;
import com.anahata.util.io.FileMonitor;
import com.anahata.util.lang.ResourceUtils;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Date;
import lombok.extern.slf4j.Slf4j;
import org.apache.tika.io.IOUtils;
import org.slf4j.LoggerFactory;

/**
 *
 * @author Zeshan
 */
@Slf4j
public final class LogbackReloader {
    static File tempFile;

    public synchronized static void showEditor() throws Exception {
        if (tempFile == null) {
            tempFile = File.createTempFile("logback", ".xml");
            log.debug("tempFile at {}", tempFile);
            IOUtils.copy(ResourceUtils.getResource("/logback.xml").openStream(), new FileOutputStream(tempFile));

            FileMonitor fm = new FileMonitor(tempFile, new FileModificationListener() {

                @Override
                public void fileModified(FileMonitor monitor, Date prevLastModified, Date newLastModified) {
                    LoggerContext loggerContext = (LoggerContext)LoggerFactory.getILoggerFactory();

                    try {
                        JoranConfigurator configurator = new JoranConfigurator();
                        configurator.setContext(loggerContext);
                        loggerContext.reset();
                        configurator.doConfigure(tempFile);
                    } catch (JoranException je) {

                    }
                    StatusPrinter.printInCaseOfErrorsOrWarnings(loggerContext);
                }
            });

        }

        Desktop.getDesktop().edit(tempFile);
    }
}
