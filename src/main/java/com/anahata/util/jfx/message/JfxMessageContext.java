/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.jfx.message;

import com.anahata.util.jfx.message.JfxMessage;
import javafx.scene.Node;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * A JavaFX message in the context of a control.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@AllArgsConstructor
@Getter
public class JfxMessageContext {
    private Node node;

    private JfxMessage message;
}
