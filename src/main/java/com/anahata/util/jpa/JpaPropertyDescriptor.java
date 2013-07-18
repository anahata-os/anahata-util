package com.anahata.util.jpa;

import java.lang.annotation.Annotation;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Describe a JPA property.
 * 
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor
@EqualsAndHashCode(of = "propertyName")
public final class JpaPropertyDescriptor {
    @Getter
    private String propertyName;

    final private Set<Class<? extends Annotation>> annotations = new HashSet<>();
    
    public void addAnnotation(Class<? extends Annotation> annotation) {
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
    
    public boolean isRelationship() {
        return isOneToMany() || isManyToOne() || isOneToOne() || isManyToMany();
    }
}
