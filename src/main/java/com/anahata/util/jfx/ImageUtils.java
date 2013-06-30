/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.jfx;

import com.anahata.util.jfx.JfxUtils;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.effect.BlendMode;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 * Image utilities.
 * 
 * @author Pablo Rodriguez
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ImageUtils {
    public static Group getOverLayedImage(Image base, Image overlay, int size, boolean fade, Pos position) {
        ImageView iconImageView = JfxUtils.makeIcon(base, size);
        return getOverLayedImage(iconImageView, overlay, size, 0, fade, position);
    }

    public static Group getOverLayedImage(Image base, Image overlay, int size, int spacing, boolean fade, Pos position) {
        ImageView iconImageView = JfxUtils.makeIcon(base, size);
        return getOverLayedImage(iconImageView, overlay, size, spacing, fade, position);
    }
    
    /**
     * Overlay an image over a base node.
     * 
     * @param base The base node.
     * @param overlay The image to overlay.
     * @param size The size for the image.
     * @param spacing TODO Pablo fill in.
     * @param fade If true, makes the saturation and brightness of the base faded behind the image.
     * @param position The position to place the overlay.
     * @return The created node.
     */
    public static Group getOverLayedImage(Node base, Image overlay, int size, int spacing, boolean fade, Pos position) {
        Validate.notNull(base);
        Validate.notNull(overlay);
        Validate.notNull(position);
        
        if (fade) {
            ColorAdjust colorAdjust = new ColorAdjust();
            colorAdjust.setBrightness(-0.3);
            colorAdjust.setSaturation(-0.3);
            base.setEffect(colorAdjust);
        }

        int overlayedImageSize = (int) ((float) size / 1.75);

        ImageView overlayedImageView = new ImageView(overlay);
        overlayedImageView.setCache(true);
        overlayedImageView.setSmooth(true);
        overlayedImageView.setFitWidth(overlayedImageSize);
        overlayedImageView.setFitHeight(overlayedImageSize);

        if (position == Pos.CENTER_RIGHT) {
            overlayedImageView.setY(size - (overlayedImageSize /2) );
            overlayedImageView.setX(size - overlayedImageSize + spacing );
        }else if (position == Pos.BOTTOM_RIGHT) {
            overlayedImageView.setX(size - overlayedImageSize + spacing);
            overlayedImageView.setY(size - overlayedImageSize + spacing);
        } else if (position == Pos.BOTTOM_LEFT) {
            overlayedImageView.setX(0 - spacing);
            overlayedImageView.setY(size - overlayedImageSize + spacing);
        } else {
            throw new UnsupportedOperationException("position " + position + " not yet implemented");
        }

        Group g = new Group();
        g.setBlendMode(BlendMode.SRC_OVER);
        g.getChildren().add(base);
        g.getChildren().add(overlayedImageView);

        return g;
    }
}
