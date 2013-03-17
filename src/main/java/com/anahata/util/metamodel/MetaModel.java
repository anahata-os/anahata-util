package com.anahata.util.metamodel;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Defines a metamodel class.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public abstract class MetaModel {
    private Class type;
}
