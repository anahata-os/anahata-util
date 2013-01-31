/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.application;

import com.anahata.util.env.ApplicationEnvironment;

/**
 * Utility application related methods (e.g. application name)
 *
 * @author pablo
 */
public class ApplicationUtils {
    /**
     * Makes a human friendly application title or display name given the base application name, version info and
     * environment.
     *
     * @param applicationName the application name
     * @param mavenVersion    the mavenVersion
     * @param buildNumber     the build number
     * @param environment     the application environment.
     * @return the application title in a format like: 'DEV Application Name v1.0-Beta b108'
     */
    public static String makeApplicationTitle(String applicationName, String mavenVersion, String buildNumber,
            ApplicationEnvironment environment) {

        String applicationTitle = applicationName;
        String displayVersion = "v" + mavenVersion;
        displayVersion = displayVersion.replace("-SNAPSHOT", "-Beta");

        //Remove last .0 if version ending in .0 So 1.0.0 becomes 1.0, 1.1.0 becomes 1.1 but 1.0.1 stays as 1.0.1
        if (displayVersion.endsWith(".0")) {
            displayVersion = displayVersion.substring(0, displayVersion.length() - 2);
        }
        if (displayVersion.contains(".0-")) {
            displayVersion = displayVersion.replace(".0-", "-");
        }


        if (environment != ApplicationEnvironment.PROD) {
            applicationTitle = environment + " " + applicationTitle;
            displayVersion += " b" + buildNumber;
        }
        applicationTitle += " " + displayVersion;

        return applicationTitle;

    }

    public static void main(String[] args) {
        System.out.println(makeApplicationTitle("yara", "1.0.0-SNAPSHOT", "108", ApplicationEnvironment.LOCAL));
    }
}
