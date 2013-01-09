package com.anahata.util.plaf;

/**
 * Provides information about the operating system the JVM is running in.
 * 
 * @author Robert Nagajek
 */
public final class OSUtils {
    private static final String SYSPROP_OS_NAME = "os.name";
    
    private static final String OS_NAME_UNKNOWN = "unknown";
    
    private static final String OS_NAME_MAC_1 = "mac";
    
    private static final String OS_NAME_MAC_2 = "darwin";
    
    private static final String OS_NAME_WINDOWS = "windows";
    
    private static final String OS_NAME_LINUX = "linux";
    
    private static final String OS_NAME_SUNOS = "sunos";
    
    private OSUtils() {
    }
    
    /**
     * Determine if running under Windows.
     * 
     * @return true if running under Windows, false if not.
     */
    public static boolean isWindows() {
        final String osName = getOsName();
        return osName.startsWith(OS_NAME_WINDOWS);
    }
    
    /**
     * Determine if running under Mac OS.
     * 
     * @return true if running under Mac OS, false if not.
     */
    public static boolean isMac() {
        final String osName = getOsName();
        return osName.startsWith(OS_NAME_MAC_1) || osName.startsWith(OS_NAME_MAC_2);
    }
    
    /**
     * Determine if running under Linux.
     * 
     * @return true if running under Linux, false if not.
     */
    public static boolean isLinux() {
        final String osName = getOsName();
        return osName.startsWith(OS_NAME_LINUX);
    }
    
    /**
     * Determine if running under Sun OS.
     * 
     * @return true if running under Sun OS, false if not.
     */
    public static boolean isSunOS() {
        final String osName = getOsName();
        return osName.startsWith(OS_NAME_SUNOS);
    }
    
    private static String getOsName() {
        return System.getProperty(SYSPROP_OS_NAME, OS_NAME_UNKNOWN).toLowerCase();
    }
}
