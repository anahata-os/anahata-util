package com.anahata.util.jfx;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.Validate;

/**
 * JavaFX helpers.
 *
 * @author Robert Nagajek
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Slf4j
public class JfxUtils {
    private static final String PATH_PREFIX = "/fxml";

    /**
     * Load an FXML scene through CDI.
     *
     * @param path The FXML file path, must be in the format /a/b/c.fxml. The paths start below /fxml (i.e. that is not
     *         required).
     * @return The loaded scene.
     * @throws NullPointerException If path is null.
     * @throws IllegalArgumentException If path does not start with a forward slash.
     * @throws RuntimeException If the loading fails.
     */
    public static FXMLLoader load(String path) {
        Validate.notNull(path, "The path is required");
        Validate.isTrue(path.startsWith("/"), "The path must begin with a slash");

        try {
            FXMLLoader loader = new FXMLLoader(JfxUtils.class.getResource(PATH_PREFIX + path));
            loader.setControllerFactory(CdiControllerFactory.INSTANCE);
            loader.load();
            return loader;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static ImageView makeImageView(String path) {
        ImageView iv = new ImageView();
        Image i = new Image(JfxUtils.class.getResource(path).toString());
        iv.setImage(i);
        return iv;
    }
}
