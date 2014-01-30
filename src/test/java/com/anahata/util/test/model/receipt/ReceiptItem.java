/*
 *  Copyright © - 2013 Anahata Technologies.
 */

package com.anahata.util.test.model.receipt;

import javax.persistence.Entity;
import javax.persistence.Id;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Entity
@EqualsAndHashCode(of = "id")
@Getter
@Setter
public abstract class ReceiptItem {
    @Id
    private Long id;
}
