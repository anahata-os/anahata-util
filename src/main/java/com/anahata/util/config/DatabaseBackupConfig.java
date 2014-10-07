/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.config;

/*
 * #%L
 * anahata-util
 * %%
 * Copyright (C) 2012 - 2014 <A HREF="http://www.anahata.uno">Anahata Technologies Pty Ltd</A>
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */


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
