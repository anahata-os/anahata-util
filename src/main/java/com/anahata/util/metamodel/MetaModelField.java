package com.anahata.util.metamodel;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * A class meta-model field.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public abstract class MetaModelField {
    private Class declaringClass;

    private int modifiers;

    private Class type;

    private String name;
}
