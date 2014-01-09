/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.jpa.eclipselink.otherpackage;

import com.anahata.util.jpa.eclipselink.subpackage.SubpackageEntity;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Getter
@Setter
public class ParentSubclassOtherPackage extends SubpackageEntity {
    private String otherPackageProperty;
}
