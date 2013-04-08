package com.anahata.util.sysparam;

import com.anahata.util.env.ApplicationEnvironment;
import com.anahata.util.props.StructuredProperties;
import java.text.DateFormat;
import java.util.Date;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import lombok.AccessLevel;
import lombok.Getter;

/**
 * Standardised application details - application name, application version number, build number, build timestamp,
 * runtime environment. This is CDI based and must be injected. Requires the following properties to be present in
 * the injected ApplicationProperties:
 * 
 * <ul>
 *   <li>application.name</li>
 *   <li>application.version</li>
 *   <li>application.build.number</li>
 *   <li>application.build.timestamp.format</li>
 *   <li>application.environment</li>
 * </ul>
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@ApplicationScoped
@Getter
public class AnahataUtilAppConfig {
    @Inject
    @Getter(AccessLevel.NONE)
    private ApplicationPropertiesFactory appProps;

    private String appName;

    private String appVersion;

    private String buildNumber;

    private Date buildTimestamp;
    
    private String formattedBuildTimestamp;
    
    private String buildUID;
    
    private String appTitle;
    
    private ApplicationEnvironment environment;
    
    @PostConstruct
    private void postConstruct() {
        StructuredProperties props = new StructuredProperties(appProps.getAppProperties());
        appName = props.getString("application.name");
        appVersion = props.getString("application.version");
        buildNumber = props.getString("application.build.number");
        final String format = props.getString("application.build.timestamp.format");
        buildTimestamp = props.getDate("application.build.timestamp", format);
        formattedBuildTimestamp = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.MEDIUM).format(buildTimestamp);
        final String displayVersion = displayVersion(appVersion);
        buildUID = displayVersion + " b" + buildNumber + " " + formattedBuildTimestamp;
        appTitle = getApplicationTitle();
        environment = props.getEnum(ApplicationEnvironment.class, "application.environment");
    }
    
    /**
     * Makes a human friendly application title or display name given the base application name, version info and
     * environment.
     *
     * @param version The version to format, in Maven format, such as 1.0.0-SNAPSHOT.
     * @return The application version in a format like: 'DEV Application Name v1.0-Beta b108'
     */
    public static String displayVersion(String version) {
        String dver = "v" + version;
        dver = dver.replace("-SNAPSHOT", "-Beta");

        //Remove last .0 if version ending in .0 So 1.0.0 becomes 1.0, 1.1.0 becomes 1.1 but 1.0.1 stays as 1.0.1
        if (dver.endsWith(".0")) {
            dver = dver.substring(0, dver.length() - 2);
        }

        if (dver.contains(".0-")) {
            dver = dver.replace(".0-", "-");
        }

        return dver;
    }
    
    /**
     * Makes a human friendly application title or display name given the base application name, version info and
     * environment.
     * 
     * @return the application title in a format like: 'DEV Application Name v1.0-Beta b108'
     */
    private String getApplicationTitle() {
        String applicationTitle = appName;
        String displayVersion = displayVersion(appVersion);

        if (environment != ApplicationEnvironment.PROD) {
            applicationTitle = environment + " " + applicationTitle;
            displayVersion += " b" + buildNumber;
        }

        applicationTitle += " " + displayVersion;
        return applicationTitle;
    }
}
