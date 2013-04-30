/*
 * Copyright 2012 myTDev & Narayan G. Maharjan.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.anahata.util.jfx.scene.control;

import java.util.List;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.Control;
import javafx.scene.control.TextField;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

/**
 * Auto-complete text field.
 * 
 * @param <T> The structured type presented in the auto-complete list.
 * @author Narayan G. Maharjan
 * @author Yann D'Isanto
 */
@Slf4j
public class AutoCompleteTextField<T> extends Control {
    private static final int DEFAULT_LIMIT = 0;

    private static final int DEFAULT_POPUP_SIZE = 6;

    /**
     * The text property.
     */
    private final StringProperty text = new SimpleStringProperty("");

    /**
     * The available items for auto-complete.
     */
    private final ObjectProperty<ObservableList<T>> items = new SimpleObjectProperty<>(
            FXCollections.<T>observableArrayList());

    /**
     * The maximum number of items the popup can contain. 0 meaning no limit.
     */
    private final IntegerProperty limit = new SimpleIntegerProperty(DEFAULT_LIMIT);

    /**
     * The number of items visible in the popup without scrolling.
     */
    private final IntegerProperty popupSize = new SimpleIntegerProperty(DEFAULT_POPUP_SIZE);

    /**
     * Specifies how the text should be aligned when there is empty space within the TextField.
     */
    private final ObjectProperty<Pos> alignment = new SimpleObjectProperty<>();

    /**
     * Specifies how the text should be aligned when there is empty space within the TextField.
     */
    private final ObjectProperty<T> selectedItem = new SimpleObjectProperty<>();

    /**
     * The action handler associated with this text field, or null if no action handler is assigned. The action handler
     * is normally called when the user types the ENTER key.
     */
    private final ObjectProperty<EventHandler<ActionEvent>> onAction = new SimpleObjectProperty<>();

    /**
     * The preferred number of text columns. This is used for calculating the TextField's preferred width.
     */
    private final IntegerProperty prefColumnCount = new SimpleIntegerProperty(TextField.DEFAULT_PREF_COLUMN_COUNT);

    /**
     * The TextField's prompt text to display, or null if no prompt text is displayed.
     */
    private final StringProperty promptText = new SimpleStringProperty();

    /**
     * The DataToString used to generate items string representation. By default it uses the toListViewString() method.
     */
    private final ObjectProperty<DataToString<T>> dataToString =
            new SimpleObjectProperty<DataToString<T>>(new DefaultDataToString<T>());

    /**
     * The DataToString used to generate items string representation. By default it uses the toListViewString() method.
     */
    private final ObjectProperty<DataProvider<T>> dataProvider =
            new SimpleObjectProperty<>(null);

    private final ObjectProperty value = new SimpleObjectProperty();
    
    /**
     * Flag indicating whether {@link #valueProperty()} should return the selected item or the text in the text field.
     */
    private BooleanProperty checked = new SimpleBooleanProperty(false);

    /**
     * Indicates whether the list of {@link #items} should be filtered to only display the items matching the text in
     * the text field. When using a data provider, this flag would typically be set to false as the dataprovider will
     * most likely do the filtering.
     */
    private BooleanProperty filterItems = new SimpleBooleanProperty(true);
    
    /**
     * Flag indicating whether the component is adjusting.
     */
    @Getter
    private boolean adjusting;

    /**
     * Constructor.
     */
    public AutoCompleteTextField() {
        this(false);
    }

    /**
     * Constructor.
     *
     * @param checked
     */
    public AutoCompleteTextField(boolean checked) {
        // setup the CSS
        // the -fx-skin attribute in the CSS sets which Skin class is used        
        this.getStyleClass().add(this.getClass().getSimpleName().toLowerCase());
        this.checked.set(checked);
    }

    public boolean isFilterItems() {
        return filterItems.get();
    }

    public void setFilterItems(boolean b) {
        filterItems.setValue(b);
    }

    /**
     * Return the path to the CSS file so things are setup right
     *
     * @return The stylesheet.
     */
    @Override
    protected String getUserAgentStylesheet() {
        //String path = "/" + this.getClass().getName().replace(".", "/");
        return "/com/anahata/util/jfx/internal/scene/control/" + getClass().getSimpleName() + ".css";
    }

    /**
     * Returns the text property.
     *
     * @return the text property.
     */
    public StringProperty textProperty() {
        return text;
    }

    /**
     * Returns the control text value.typed
     *
     * @return the control text value.
     */
    public String getText() {
        return text.get();
    }

    /**
     * Sets the control text value.
     *
     * @param text the text to set.
     */
    public void setText(String text) {
        adjusting = true;

        DataProvider<T> dp = getDataProvider();

        if (dp != null) {
            getItems().clear();
            setDataProvider(null);
        }

        if (text == null) {
            text = "";
        }

        log.debug("setText {}", text);
        this.text.set(text);

        if (dp != null) {
            setDataProvider(dp);
        }

        adjusting = false;
    }

    public ObjectProperty valueProperty() {
        return value;
    }

    public Object getValue() {
        return value.get();
    }

    public void setValue(Object o) {
        value.setValue(o);
    }

    /**
     * @return The checked property.
     */
    public BooleanProperty checkedProperty() {
        return checked;
    }
    
    public boolean isChecked() {
        return checked.get();
    }
    
    public void setChecked(boolean checked) {
        this.checked.set(checked);
    }
    
    /**
     * The auto-complete items.
     *
     * @return The auto-complete items property.
     * @see #getItems()
     * @see #setItems(javafx.collections.ObservableList)
     */
    public ObjectProperty<ObservableList<T>> itemsProperty() {
        return items;
    }

    /**
     * Gets the value of the property items.
     *
     * @return A list of auto-complete items.
     */
    public ObservableList<T> getItems() {
        return items.get();
    }

    /**
     * Sets the value of the property items.
     *
     * @param items The auto-complete items.
     */
    public void setItems(ObservableList<T> items) {
        this.items.set(items);
    }

    public BooleanProperty filterItemsProperty() {
        return filterItems;
    }
    
    /**
     * Returns the limit property.
     *
     * @return the limit property.
     */
    public IntegerProperty limitProperty() {
        return limit;
    }

    /**
     * Returns the maximum number of items the popup can contain. 0 meaning no limit.
     *
     * @return the auto-complete items count limit.
     */
    public int getLimit() {
        return limit.get();
    }

    /**
     * Sets the maximum number of items the popup can contain.
     *
     * @param limit the maximum number of items the popup can contain. 0 meaning no limit.
     */
    public void setLimit(int limit) {
        this.limit.set(limit);
    }

    /**
     * Returns the popupSize property.
     *
     * @return the popupSize property.
     */
    public IntegerProperty popupSize() {
        return popupSize;
    }

    /**
     * The number of number of items visible in the popup without scrolling.
     *
     * @return the popup size as item count.
     */
    public int getPopupSize() {
        return popupSize.get();
    }

    /**
     * The number of number of items visible in the popup without scrolling.
     *
     * @param popupSize the popup size to set.
     */
    public void setPopupSize(int popupSize) {
        this.popupSize.set(popupSize);
    }

    public ReadOnlyObjectProperty<T> selectedItemProperty() {
        return selectedItem;
    }

    public T getSelectedItem() {
        return selectedItem.getValue();
    }

    public void setSelectedItem(T item) {
        selectedItem.setValue(item);
    }

    /**
     * Returns the dataToString property.
     *
     * @return the dataToString property.
     */
    public ObjectProperty<DataToString<T>> dataToStringProperty() {
        return dataToString;
    }

    /**
     * Returns the DataToString used to retreive items string representation.
     *
     * @return a DataToString instance.
     */
    public DataToString<T> getDataToString() {
        return dataToString.get();
    }

    /**
     * Sets the DataToString used to retreive items string representation.
     *
     * @param dataToString the DataToString instance to use for retreivi ng items string representation.
     */
    public void setDataToString(DataToString<T> dataToString) {
        this.dataToString.set(dataToString);
    }

    /**
     * The TextField's prompt text to display, or null if no prompt text is displayed.
     *
     * @return The prompt text property.
     * @see #getPromptText()
     * @see #setPromptText(java.lang.String)
     */
    public StringProperty promptTextProperty() {
        return promptText;
    }

    /**
     * Gets the value of the property promptText.
     *
     * @return The prompt text.
     */
    public String getPromptText() {
        return promptText.get();
    }

    /**
     * Sets the value of the property promptText.
     *
     * @param promptText The prompt text.
     */
    public void setPromptText(String promptText) {
        this.promptText.set(promptText);
    }

    /**
     * Specifies how the text should be aligned when there is empty space within the TextField.
     *
     * @return The alignment property.
     * @see #getAlignment()
     * @see #setAlignment(javafx.geometry.Pos)
     */
    public ObjectProperty<Pos> alignmentProperty() {
        return alignment;
    }

    /**
     * Gets the value of the property alignment.
     *
     * @return The alignment value.
     */
    public Pos getAlignment() {
        return alignment.get();
    }

    /**
     * Sets the value of the property alignment.
     *
     * @param alignment The alignment value.
     */
    public void setAlignment(Pos alignment) {
        this.alignment.set(alignment);
    }

    /**
     * The action handler associated with this text field, or null if no action handler is assigned. The action handler
     * is normally called when the user types the ENTER key.
     *
     * @return The onAction property.
     * @see #getOnAction()
     * @see #setOnAction(javafx.event.EventHandler)
     */
    public ObjectProperty<EventHandler<ActionEvent>> onActionProperty() {
        return onAction;
    }

    /**
     * Gets the value of the property onAction.
     *
     * @return The onAction event handler.
     */
    public EventHandler<ActionEvent> getOnAction() {
        return onAction.get();
    }

    /**
     * Sets the value of the property onAction.
     *
     * @param onAction The onAction event handler.
     */
    public void setOnAction(EventHandler<ActionEvent> onAction) {
        this.onAction.set(onAction);
    }

    /**
     * The preferred number of text columns. This is used for calculating the TextField's preferred width.
     *
     * @return The prefColumnCount property.
     * @see #getPrefColumnCount()
     * @see #setPrefColumnCount(int)
     */
    public IntegerProperty prefColumnCountProperty() {
        return prefColumnCount;
    }

    /**
     * Gets the value of the property prefColumnCount.
     *
     * @return The prefColumnCount value.
     */
    public int getPrefColumnCount() {
        return prefColumnCount.get();
    }

    /**
     * Sets the value of the property prefColumnCount.
     *
     * @param prefColumnCount The prefColumnCount value.
     */
    public void setPrefColumnCount(int prefColumnCount) {
        this.prefColumnCount.set(prefColumnCount);
    }

    public DataProvider<T> getDataProvider() {
        return dataProvider.get();
    }

    public void setDataProvider(DataProvider<T> dp) {
        dataProvider.set(dp);
    }

    public ObjectProperty<DataProvider<T>> dataProviderProperty() {
        return dataProvider;
    }

    /**
     * A simple interface to get a string representation of a given data.
     *
     * @param <T> the data type
     */
    public static interface DataProvider<T> {
        public List<T> getData(String prefix);

        public String getTaskMessage(String prefix);
    }

    /**
     * A simple interface to get a string representation of a given data.
     *
     * @param <T> the data type
     */
    public static interface DataToString<T> {
        /**
         * Returns a string representation of the specified object.
         *
         * @param item the object.
         * @return the specified object string representation.
         */
        String toListViewString(T item);

        /**
         * Returns a string representation of the specified object.
         *
         * @param item the object.
         * @return the specified object string representation.
         */
        String toTextFieldString(T item);
    }

    /**
     * A default implementation of
     * <code>DataToString</code> interface relying on objects
     * <code>toListViewString()</code> method.
     *
     * @param <T> the data type
     */
    public static final class DefaultDataToString<T> implements DataToString<T> {
        @Override
        public String toListViewString(T item) {
            return item == null ? null : item.toString();
        }

        @Override
        public String toTextFieldString(T item) {
            return item == null ? null : item.toString();
        }
    }
}
