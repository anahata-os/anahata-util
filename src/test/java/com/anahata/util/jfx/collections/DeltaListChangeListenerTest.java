package com.anahata.util.jfx.collections;

import java.util.List;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ListChangeListener.Change;
import javafx.collections.ObservableList;
import org.apache.commons.collections.CollectionUtils;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class DeltaListChangeListenerTest {
    @Test
    public void testDeltaChangeListener() {
        final ObservableList<String> olist = FXCollections.observableArrayList("First", "Second");
        final SimpleListProperty<String> lprop = new SimpleListProperty<>(olist);
        
        lprop.addListener(new DeltaListChangeListener<String>() {
            @Override
            public void onChanged(List<String> added, List<String> removed) {
                System.out.println("added: " + added + " removed: " + removed);
            }
        });
        
        olist.add("Third");
        lprop.add("Fourth");
        olist.remove("Second");
        olist.addAll("Joe", "Bloggs");
        olist.setAll("Roger", "Ramjet");
        olist.setAll("Roger", "Ramjet");
        olist.clear();
        assertTrue(true);
    }
}
