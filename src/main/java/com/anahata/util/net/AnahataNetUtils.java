/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.net;

import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Utility methods to get information on hardware mac address.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AnahataNetUtils {
    /**
     * Gets the mac address of the first network card.
     *
     * @return the mac address.
     */
    public static byte[] getMacAddress() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface ni = networkInterfaces.nextElement();
                if (!ni.isLoopback() && !ni.isPointToPoint() && ni.isUp()) {
                    return ni.getHardwareAddress();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    /**
     * Converts a mac address to string.
     *
     * @param mac the mac address
     * @return the xx:xx:xx:xx:xx:xx string
     */
    public static String macToString(byte[] mac) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < mac.length; i++) {
            sb.append(String.format("%02X%s", mac[i], (i < mac.length - 1) ? ":" : ""));
        }
        return sb.toString();
    }
}
