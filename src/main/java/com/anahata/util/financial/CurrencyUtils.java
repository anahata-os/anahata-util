package com.anahata.util.financial;

import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 * Currency utilities.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CurrencyUtils {
    /**
     * Given a Currency, return the number format to use for it.
     * 
     * @param currency The currency. Required.
     * @return The number format. Null if not found for the currency.
     * @throws NullPointerException If currency is null.
     */
    public static NumberFormat getCurrencyFormat(Currency currency) {
        Validate.notNull(currency);
        
        for (Locale locale : NumberFormat.getAvailableLocales()) {
            NumberFormat numberFormat = NumberFormat.getCurrencyInstance(locale);
            
            if (numberFormat.getCurrency().equals(currency)) {
                return numberFormat;
            }
        }
        
        return null;
    }
    
    /**
     * Given a currency code, return the number format to use for it.
     * 
     * @param currencyCode The currency code. Required.
     * @return The number format. Null if not found for the currency code.
     * @throws NullPointerException If currencyCode is null.
     */
    public static NumberFormat getCurrencyFormat(String currencyCode) {
        Validate.notNull(currencyCode);
        return getCurrencyFormat(Currency.getInstance(currencyCode));
    }
}
