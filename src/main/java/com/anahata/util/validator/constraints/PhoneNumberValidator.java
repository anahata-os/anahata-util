/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.validator.constraints;

import com.google.i18n.phonenumbers.PhoneNumberMatch;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import java.util.Iterator;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import org.apache.commons.lang3.StringUtils;
/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
public class PhoneNumberValidator implements ConstraintValidator<PhoneNumber, String> {
    @Override
    public void initialize(PhoneNumber constraintAnnotation) {
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (StringUtils.isBlank(value)) {
            return true;
        }
        
        final PhoneNumberUtil phoneNumberUtil = PhoneNumberUtil.getInstance();
        Iterable<PhoneNumberMatch> numbers = phoneNumberUtil.findNumbers(value, null);
        Iterator<PhoneNumberMatch> iter = numbers.iterator();
        
        if (iter.hasNext()) {
            return true;
        }
        
        numbers = phoneNumberUtil.findNumbers(value, "AU");
        iter = numbers.iterator();
        
        if (!iter.hasNext()) {
            return false;
        }
        
        iter.next();
        
        if (iter.hasNext()) {
            return false;
        }
        
        return true;
    }
}
