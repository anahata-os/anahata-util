/*
 *  Copyright © - 2013 Anahata Technologies.
 */

package com.anahata.util.test.model.receipt;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Entity
@Getter
@Setter
public class PurchaseOrderReceipt extends Receipt<PurchaseOrderReceiptItem> {
    @OneToMany
    private List<PurchaseOrderReceiptItem> items = new ArrayList<>();
}
