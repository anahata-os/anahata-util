package com.anahata.util.metamodel;

import lombok.Getter;

/**
 * A class meta-model method.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Getter
public abstract class MetaModelMethod extends MetaModelField {
    private Class[] parameterTypes;

    public MetaModelMethod(Class declaringClass, int modifiers, Class returnType, String name, Class... parameterTypes) {
        super(declaringClass, modifiers, returnType, name);
        this.parameterTypes = parameterTypes;
    }
}
