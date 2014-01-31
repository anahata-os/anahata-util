/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.test.model.receipt;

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
public class PurchaseOrderReceiptItem extends ReceiptItem {
    private String purchaseOrderProp;
}
