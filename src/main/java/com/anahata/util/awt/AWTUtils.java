/*
 *  Copyright © - 2013 Anahata Technologies.
 */

package com.anahata.util.awt;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Robot;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
/**
 *
 * @author pablo
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Slf4j
public final class AWTUtils {
    public static List<byte[]> snapshotAllMonitors() {
        List<byte[]> ret = new ArrayList<>();
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        for (GraphicsDevice gd : ge.getScreenDevices()) {
            try {
                log.debug("Taking snapshot of: {}, conf =",gd, gd.getDefaultConfiguration().getBounds());
                Robot r = new Robot(gd);                
                BufferedImage bi = r.createScreenCapture(gd.getDefaultConfiguration().getBounds());
                ret.add(toPNG(bi));
            } catch (Exception e) {
                log.warn("Could not take screenshot", e);
            }
        }
        return ret;
    }
    
    public static byte[] toPNG(BufferedImage bi) {
        ByteArrayOutputStream os = new ByteArrayOutputStream();

        try {
            ImageIO.write(bi, "png", os);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        byte[] result = os.toByteArray();
        return result;
    }
    
    public static void main(String[] args) {
        snapshotAllMonitors();
    }
}
