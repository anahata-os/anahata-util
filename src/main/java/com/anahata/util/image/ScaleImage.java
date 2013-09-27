package com.anahata.util.image;

import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import org.imgscalr.Scalr;

/**
 *
 * @author Vijay
 */
public class ScaleImage {
    public static byte[] scale(byte[] inFile, int largestDimension, String format) throws IOException {
        double scale;
        java.awt.Image inImage = ImageIO.read(new ByteArrayInputStream(inFile));

        if (inImage.getWidth(null) == -1 || inImage.getHeight(null) == -1) {
            throw new IllegalArgumentException("In file can not be read");
        } else {
            //find biggest dimension
            if (inImage.getWidth(null) > inImage.getHeight(null)) {
                scale = (double)largestDimension / (double)inImage.getWidth(null);
            } else {
                scale = (double)largestDimension / (double)inImage.getHeight(null);
            }
            //create an image buffer to draw to


            if (scale < 1.0d) //only scale if desired size is smaller than original
            {
                BufferedImage outImage = Scalr.resize((BufferedImage)inImage, largestDimension,
                        new BufferedImageOp[]{Scalr.OP_ANTIALIAS});
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ImageIO.write(outImage, format, baos);
                return baos.toByteArray();

            } else {
                return inFile;
            }

        }
    }
}
