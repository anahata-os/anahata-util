/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.jpa.eclipselink;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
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
public class ParentEntity {
    @Id
    private Long id;

    private String simpleProperty;

    @OneToMany
    private List<ChildEntity> children = new ArrayList<>();
}
