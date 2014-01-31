/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.test.model.receipt;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.Id;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @param <T> Receipt item type.
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Entity
@EqualsAndHashCode(of = "id")
@Getter
@Setter
public abstract class Receipt<T extends ReceiptItem> {
    @Id
    private Long id;
    
    public abstract List<T> getItems();
}
