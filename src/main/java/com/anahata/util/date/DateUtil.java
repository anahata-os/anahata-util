/*
 *  Copyright © - 2013 Anahata Technologies.
 */
package com.anahata.util.date;

import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author vijay
 */
public class DateUtil {
    public static long getDateDiff(Date date1, Date date2, TimeUnit timeUnit) {
        long diff = date2.getTime() - date1.getTime();
        return timeUnit.convert(diff, TimeUnit.MILLISECONDS);
    }
}
