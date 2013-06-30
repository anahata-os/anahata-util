package com.anahata.util.model.company;

import com.anahata.util.search.pojo.Searchable;
import java.io.Serializable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

/**
 * Represents an Australian Business Number, complete with validation. Immutable.
 *
 * @author Robert Nagajek
 */
@EqualsAndHashCode(of = "value")
public class Abn implements Serializable, Searchable {
    private static int[] WEIGHT_FACTORS = {
        10, 1, 3, 5, 7, 9, 11, 13, 15, 17, 19
    };

    @AbnValue
    @Getter
    private String value;

    /**
     * Create a new ABN.
     * <p/>
     * @param value The value. Required.
     * @throws NullPointerException     If value is null.
     * @throws IllegalArgumentException If the value is not a valid ABN.
     */
    public Abn(String value) {
        this.value = StringUtils.defaultString(value).replace(" ", "");
    }

    /**
     * Validate an ABN.
     * <p/>
     * @param abn The ABN. This must be an 11 digit number. It can have spaces in it, which will be ignored.
     * @return true if valid, false if not.
     */
    public static boolean validate(String abn) {
        // Can't be empty.

        if (StringUtils.isEmpty(abn)) {
            return false;
        }

        abn = abn.replace(" ", "");

        // Must be 11 digits long.

        if (abn.length() != 11) {
            return false;
        }

        // Must be a number.

        try {
            Long.valueOf(abn);
        } catch (NumberFormatException e) {
            return false;
        }

        int total = 0;

        for (int i = 0; i < 11; i++) {
            int value = Integer.valueOf(abn.substring(i, i + 1));

            if (i == 0) {
                value--;
            }

            total += value * WEIGHT_FACTORS[i];
        }

        return total % 89 == 0;
    }

    @Override
    public String toString() {
        return getDisplayValue();
    }

    @Override
    public final String getDisplayValue() {
        if (!validate(value)) {
            return value;
        }

        return StringUtils.isBlank(value) ? null : value.substring(0, 2) + " " + value.substring(2, 5) + " "
                + value.substring(5, 8) + " " + value.substring(8);
    }
}
