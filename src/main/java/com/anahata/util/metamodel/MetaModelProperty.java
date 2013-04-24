package com.anahata.util.metamodel;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * A JavaBeans property.
 * 
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public abstract class MetaModelProperty {
    private Class declaringClass;

    private Class type;

    private String name;
}
