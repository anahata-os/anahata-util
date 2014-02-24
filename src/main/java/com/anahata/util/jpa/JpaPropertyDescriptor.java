package com.anahata.util.jpa;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Describe a JPA property.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor
@EqualsAndHashCode(of = "propertyName")
@ToString
public final class JpaPropertyDescriptor {
    @Getter
    private String propertyName;

    @Getter
    private Class type;

    private Class[] genericTypes;

    final private Set<Class<? extends Annotation>> annotations = new HashSet<>();

    void addAnnotation(Class<? extends Annotation> annotation) {
        annotations.add(annotation);
    }

    public boolean isOneToMany() {
        return annotations.contains(OneToMany.class);
    }

    public boolean isManyToOne() {
        return annotations.contains(ManyToOne.class);
    }

    public boolean isOneToOne() {
        return annotations.contains(OneToOne.class);
    }

    public boolean isManyToMany() {
        return annotations.contains(ManyToMany.class);
    }

    public boolean isEmbedded() {
        return annotations.contains(Embedded.class);
    }

    public boolean isTransient() {
        return annotations.contains(Transient.class);
    }

    public boolean isRelationship() {
        return isOneToMany() || isManyToOne() || isOneToOne() || isManyToMany();
    }

    public Class getEntityType() {
        if (Collection.class.isAssignableFrom(type)) {
            return genericTypes[0];
        } else if (isEmbedded() || isRelationship()) {
            return type;
        } else {
            throw new IllegalStateException("property " + propertyName + " does not represent an entity type");
        }
    }
}
