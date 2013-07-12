/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.jpa;

import java.lang.annotation.Annotation;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor
public final class JpaPropertyDescriptor {

    @Getter
    private String propertyName;

    final Set<Class<? extends Annotation>> annotations = new HashSet<>();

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

    public boolean isRelationShip() {
        return isOneToMany() || isManyToOne() || isOneToOne() || isManyToMany();
    }
    
}
