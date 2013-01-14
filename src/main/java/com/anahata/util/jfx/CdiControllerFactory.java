package com.anahata.util.jfx;

import com.anahata.util.cdi.Cdi;
import javafx.util.Callback;

/**
 * JavaFX calls made through CDI.
 * 
 * @author Robert Nagajek
 */
public class CdiControllerFactory implements Callback<Class<?>, Object> {
    public static final CdiControllerFactory INSTANCE = new CdiControllerFactory();
    
    @Override
    public Object call(Class<?> clazz) {
        return Cdi.get(clazz);
    }
}
