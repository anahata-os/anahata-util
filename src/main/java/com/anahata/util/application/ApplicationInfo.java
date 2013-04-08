/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.application;

import com.anahata.util.env.ApplicationEnvironment;
import com.anahata.util.props.AppProperties;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Date;
import java.util.Properties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor
@Getter
@ToString
public class ApplicationInfo implements Serializable {
    private String applicationName;

    private String mavenVersion;

    private String buildNumber;

    private Date buildTimestamp;

    private ApplicationEnvironment environment;

    public ApplicationInfo(Properties props, ApplicationEnvironment environment) {
        this(new AppProperties(props), environment);
    }

    /**
     * Creates the application by parsing the values from the properties and the environment.
     *
     * @param props
     * @param environment
     */
    public ApplicationInfo(AppProperties props, ApplicationEnvironment environment) {
        this.environment = environment;
        mavenVersion = props.getString("application.version");
        buildNumber = props.getString("application.build.number");
        final String format = props.getString("application.build.timestamp.format");
        buildTimestamp = props.getDate("application.build.timestamp", format);
        applicationName = props.getString("application.name");
    }

    /**
     * Makes a human friendly application title or display name given the base application name, version info and
     * environment.
     *
     * @return the application title in a format like: 'DEV Application Name v1.0-Beta b108'
     */
    public String getApplicationTitle() {

        String applicationTitle = applicationName;
        String displayVersion = displayVersion(mavenVersion);

        if (environment != ApplicationEnvironment.PROD) {
            applicationTitle = environment + " " + applicationTitle;
            displayVersion += " b" + buildNumber;
        }

        applicationTitle += " " + displayVersion;

        return applicationTitle;
    }

    /**
     * Maven version (friendly) + build number + build timestamp
     *
     * @return Maven version (friendly) + build number + build timestamp
     */
    public String getBuildUID() {

        String ret = displayVersion(mavenVersion);
        ret += " b" + buildNumber;
        ret += " " + getFormattedBuildTimestamp();

        return ret;
    }

    /**
     * Maven version (friendly) + build number + build timestamp
     *
     * @return Maven version (friendly) + build number + build timestamp
     */
    public String getFormattedBuildTimestamp() {
        return DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.MEDIUM).format(buildTimestamp);
    }

    /**
     * Makes a human friendly application title or display name given the base application name, version info and
     * environment.
     *
     * @param mavenVersion the mavenVersion
     *
     * @return the application title in a format like: 'DEV Application Name v1.0-Beta b108'
     */
    public static String displayVersion(String mavenVersion) {

        String displayVersion = "v" + mavenVersion;
        displayVersion = displayVersion.replace("-SNAPSHOT", "-Beta");

        //Remove last .0 if version ending in .0 So 1.0.0 becomes 1.0, 1.1.0 becomes 1.1 but 1.0.1 stays as 1.0.1
        if (displayVersion.endsWith(".0")) {
            displayVersion = displayVersion.substring(0, displayVersion.length() - 2);
        }

        if (displayVersion.contains(".0-")) {
            displayVersion = displayVersion.replace(".0-", "-");
        }

        return displayVersion;
    }
}
