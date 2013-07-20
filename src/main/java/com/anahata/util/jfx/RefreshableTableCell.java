/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.jfx;

import javafx.beans.property.BooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.TableCell;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class RefreshableTableCell extends TableCell {
    public RefreshableTableCell(BooleanProperty tableRefresh) {        
        tableRefresh.addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(
                    ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
                System.out.println("Updating index at: " + getIndex() + " getItem()" + getItem());
                updateIndex(getIndex());
            }
        });
    }

    @Override
    protected void updateItem(Object item, boolean empty) {
        super.updateItem(item, empty); //To change body of generated methods, choose Tools | Templates.
        if (item != null && !empty) {
            super.setText(item.toString());
        } else {
            super.setText("");
        }
    }
    
    
}
    
