/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.anahata.util.jpa.eclipselink;

import javax.enterprise.util.AnnotationLiteral;
import lombok.NonNull;
/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
public class DetailedCopyGroupQualifier extends AnnotationLiteral implements DetailedCopyGroup {

    private Class baseEntity;
    public DetailedCopyGroupQualifier(@NonNull Class type) {
        this.baseEntity = type;
    }

    @Override
    public Class baseEntity() {
        return baseEntity;
    }

    @Override
    public String variant() {
        return DEFAULT;
    }
}
