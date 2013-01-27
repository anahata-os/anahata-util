package com.anahata.util.jpa;

/**
 * An enum that can be converted to a specific type of value via a separate field.
 * 
 * @param <T> Type to convert to from the enum.
 * @param <E> Enum to convert to.
 * @author Robert Nagajek
 */
public interface ConvertableEnum<T, E extends Enum> {
    /**
     * Given a raw value, convert to an enum.
     * 
     * @param value The raw value.
     * @return The enum.
     * @throws IllegalArgumentException If the enum can't be found for the value.
     */
    public E toEnum(T value);
    
    /**
     * Convert an enum value to a raw value.
     * 
     * @return The raw value.
     */
    public T toValue();
}
