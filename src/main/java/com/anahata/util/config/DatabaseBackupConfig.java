/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.config;

import com.anahata.util.props.StructuredProperties;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Properties;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 * Configuration for taking database backups. Requires the following properties to be passed to the constructor:
 *
 * @author sai.dandem
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class DatabaseBackupConfig {
    private String cronExpression;

    private String executable;

    private String fileName;

    private String dateformat;

    private String location;

    /**
     * Construct with properties, which are required.
     *
     * @param props    The properties. Required.
     * @param prefixes the prefixes the property names start with.
     * @throws NullPointerException If props is null.
     */
    public DatabaseBackupConfig(Properties props, String... prefixes) {
        Validate.notNull(props);
        StructuredProperties sprops = new StructuredProperties(props, prefixes);
        cronExpression = sprops.getString("cron.expression", null);
        executable = sprops.getString("executable", null);
        fileName = sprops.getString("filename", null);
        dateformat = sprops.getString("dateformat", null);
        location = sprops.getString("location", null);
    }

    public DateFormat getFormatter() {
        return dateformat != null ? new SimpleDateFormat(dateformat) : DateFormat.getDateTimeInstance(DateFormat.MEDIUM,
                DateFormat.MEDIUM);
    }
}
