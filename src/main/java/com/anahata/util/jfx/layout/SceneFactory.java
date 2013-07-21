/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.jfx.layout;

import javafx.scene.Parent;
import javafx.scene.Scene;
/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public interface SceneFactory {
    public Scene newScene(Parent parent);
}
