package com.anahata.util.jfx.bind;

import javafx.beans.property.BooleanProperty;

/**
 * A bind form has form modified and form valid properties that can be bound to.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public interface BindForm {
    public BooleanProperty formValidProperty();
    
    public BooleanProperty formModifiedProperty();
}
