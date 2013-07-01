package com.anahata.util.jpa;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import javax.persistence.Entity;
import javax.persistence.Transient;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.beanutils.PropertyUtils;

/**
 * Property utils for JPA entities.
 *
 * @author Pablo Rodriguez <pablo@anahata-it.com.au>
 */
@Slf4j
public class JPAPropertyUtils {
    public static <T> void updateBasicProperties(T source, T target) {
        Class clazz = source.getClass();

        while (!Object.class.equals(clazz)) {
            for (Field f : clazz.getDeclaredFields()) {
                try {
                    PropertyDescriptor pd = PropertyUtils.getPropertyDescriptor(source, f.getName());

                    if (isBasicUpdatableProperty(clazz, f, pd)) {
                        Object val = PropertyUtils.getProperty(source, f.getName());
                        PropertyUtils.setProperty(target, f.getName(), val);
                        log.trace("{} Updating {} : {}" + source.getClass().getSimpleName(), pd.getName(), val);
                    }
                } catch (IntrospectionException | NoSuchFieldException | IllegalArgumentException | IllegalAccessException | InvocationTargetException | NoSuchMethodException ex) {
                }
            }

            clazz = clazz.getSuperclass();
        }
    }

    public static boolean isBasicUpdatableProperty(Class clazz, Field f, PropertyDescriptor pd)
            throws IntrospectionException, NoSuchFieldException, IllegalAccessException, IllegalArgumentException,
            InvocationTargetException {
        if (pd.getReadMethod() == null || pd.getWriteMethod() == null) {
            return false;
        }

        if (f.isAnnotationPresent(Transient.class)) {
            return false;
        }

        // FIXME Needs anahata-util method added
        if (JPAAnnotationUtils.isId(clazz, f.getName())) {
            return false;
        }

        if (f.getType().isAnnotationPresent(Entity.class)) {
            return false;
        }

        if (Collection.class.isAssignableFrom(f.getType())) {
            return false;
        }

        return true;
    }
}
