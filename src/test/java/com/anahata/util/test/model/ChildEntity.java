/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.test.model;

/*
 * #%L
 * anahata-util
 * %%
 * Copyright (C) 2014 Anahata Technologies Pty Ltd
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */


import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
public class ChildEntity {
    @Id
    private Long id;

    @ManyToOne
    private ParentEntity parent;

    private String simpleChildProperty;

    @OneToMany
    private List<GrandchildEntity> children = new ArrayList<>();
}
