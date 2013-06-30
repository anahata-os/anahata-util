package com.anahata.util.jfx.scene.control;

import com.anahata.util.cdi.Cdi;
import com.anahata.util.jfx.bind.Bind;
import com.anahata.util.jfx.bind.BindForm;
import com.anahata.util.jfx.bind.BindModel;
import com.anahata.util.jfx.bind.Binder;
import com.anahata.util.jfx.bind.filter.PositiveNumericKeystrokeFilter;
import com.anahata.util.jfx.bind.nodemodel.NodeModel;
import com.anahata.util.jfx.currency.CurrencyUtils;
import com.anahata.util.model.financial.Money;
import com.anahata.util.model.financial.Money_mm;
import java.math.BigDecimal;
import java.util.Currency;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableBooleanValue;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFieldBuilder;
import javafx.scene.layout.HBox;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

/**
 * A text entry field that allows editing a monetary value with a currency.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Slf4j
public class MoneyField extends HBox implements BindForm, NodeModel<MoneyField, ObjectProperty> {
    @Bind(property = Money_mm.currency.class)
    @Getter
    private ComboBox<Currency> currency;
    
    @Bind(property = Money_mm.amount.class, keystrokeFilter = PositiveNumericKeystrokeFilter.class)
    @Getter
    private TextField amount;
    
    private Binder binder;
    
    //<editor-fold defaultstate="collapsed" desc="@FXProperty">
    public boolean isControlsFocused() {
        return controlsFocused.getValue();
    }
    
    public ObservableBooleanValue controlsFocusedProperty() {
        return controlsFocused;
    }
    //</editor-fold>
    private ObservableBooleanValue controlsFocused;

    //<editor-fold defaultstate="collapsed" desc="@FXProperty">
    public Money getValue() {
        return value.getValue();
    }
    
    public void setValue(Money value) {
        this.value.setValue(value);
    }
    
    public ObjectProperty<Money> valueProperty() {
        return value;
    }
    //</editor-fold>
    @BindModel
    private ObjectProperty<Money> value = new SimpleObjectProperty<>(new Money(BigDecimal.ZERO));
    
    public MoneyField() {
        super();
        
        amount = TextFieldBuilder.create()
                .prefWidth(100)
                .minWidth(Control.USE_PREF_SIZE)
                .maxWidth(Control.USE_PREF_SIZE)
                .build();
        currency = new ComboBox<>();
        CurrencyUtils.prepareCombo(currency);
        
        controlsFocused = amount.focusedProperty().or(currency.focusedProperty());
        
        currency.managedProperty().bind(currency.visibleProperty());
        setSpacing(4);
        getChildren().addAll(amount, currency);

        binder = Cdi.get(Binder.class);
        binder.init(this);
    }
    
    public boolean isCurrencyVisible() {
        return currency.isVisible();
    }
    
    public void setCurrencyVisible(boolean visible) {
        currency.setVisible(visible);
    }
    
    public BooleanProperty currencyVisibleProperty() {
        return currency.visibleProperty();
    }
    
    public StringProperty amountTextProperty() {
        return amount.textProperty();
    }
    
    public ObjectProperty<Currency> currencyValueProperty() {
        return currency.valueProperty();
    }
    
    @Override
    public BooleanProperty formValidProperty() {
        return binder.formValidProperty();
    }

    @Override
    public BooleanProperty formModifiedProperty() {
        return binder.formModifiedProperty();
    }
    
    @Override
    public ObjectProperty getNodeModelValueProperty(MoneyField node) {
        return node.valueProperty();
    }
}
