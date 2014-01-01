package com.anahata.util.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class InetUtils {

    private static final String[] CHECK_IP_URLS = new String[]{
        "http://checkip.amazonaws.com/"
    };
    
    private static final String SERVER_STATIC_IP = "162.13.14.250";

    /**
     * Get the external IP address. If it can't be found, return a null. This
     * makes calls to external web sites to do the check.
     *
     * @return The external IP address.
     */
    public static String getExternalIpAddress() {
        for (String urlName : CHECK_IP_URLS) {
            URL url = newURL(urlName);

            try (BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()))) {
                return br.readLine();
            } catch (IOException e) {
                // Ignore.
            }
        }

        return null;
    }

    /**
     * Create a URL from a URL string. This wraps the MalformedURLException in a
     * RuntimeException.
     *
     * @param urlName The URL name.
     * @return The URL.
     * @throws RuntimeException If the urlName is malformed.
     */
    public static URL newURL(String urlName) {
        try {
            return new URL(urlName);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Invoke an SO command to renove the ip
     *
     * @param externalCommand Command of SO to renove ip
     * @return the new ip address
     * @throws IOException
     */
    public static String ipRenovator(String externalCommand) throws IOException {
        try {

            String externalIp = InetUtils.getExternalIpAddress();

            Process p = Runtime.getRuntime().exec(
                    externalCommand);
            p.waitFor();
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(p.getInputStream())
            );
            String line = reader.readLine();
            while (line != null) {
                System.out.println(line);
                line = reader.readLine();
            }
            InputStream error = p.getErrorStream();
            for (int i = 0; i < error.available(); i++) {
                System.out.print("" + (char) error.read());
            }
            String newExternalIp = "";
            boolean wait = true;
            while (wait) {
                Thread.sleep(10000);
                newExternalIp = InetUtils.getExternalIpAddress();
                if (newExternalIp != null && !newExternalIp.equals(externalIp) && !newExternalIp.equals(SERVER_STATIC_IP)){
                    wait = false;
                    System.out.println("Previous ip: " + externalIp + " and new ip: " + newExternalIp);
                }
                
            }

            return newExternalIp;
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
        return "";
    }
    
}