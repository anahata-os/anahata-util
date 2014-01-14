/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.jpa.eclipselink.subpackage;

import com.anahata.util.jpa.eclipselink.ParentEntity;
import javax.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Entity
@Getter
@Setter
public class ParentSubclassSubpackage extends ParentEntity {
    private String subclassSubpackageProperty;
}
