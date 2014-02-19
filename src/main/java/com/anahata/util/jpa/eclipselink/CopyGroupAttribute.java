package com.anahata.util.jpa.eclipselink;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * A descriptor for a copygroup attribute, that can either be a plain attribute or a reference to another class, which
 * will have it's own copygroup.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@AllArgsConstructor
@EqualsAndHashCode(of = "name")
@ToString
@Getter
public class CopyGroupAttribute {
    private final String name;

    @Setter
    private Class refClass;
}
