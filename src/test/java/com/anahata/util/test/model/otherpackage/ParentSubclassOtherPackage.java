/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.test.model.otherpackage;

import com.anahata.util.test.model.subpackage.SubpackageEntity;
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
public class ParentSubclassOtherPackage extends SubpackageEntity {
    private String otherPackageProperty;
}
