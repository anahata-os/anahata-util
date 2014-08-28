package com.anahata.util.lang;

import java.math.BigDecimal;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Utility methods to convert nulls to default values (Zeros, empty strings, etc).
 *
 * @author Pablo Rodriguez Pina (pablo at anahata-it.com)
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Nvl {
    
    /**
     * Returns
     * <code>BigDecimal.ZERO</code> if
     * <code>null</code>..
     *
     * @param bd the <code>BigDecimal</code>
     * @return <code>BigDecimal.ZERO</code> if  <code>null</code>..
     */
    public static BigDecimal nvl(BigDecimal bd) {
        return bd == null ? BigDecimal.ZERO : bd;
    }

    /**
     * Returns
     * <code>new char[0]</code> if
     * <code>null</code>..
     *
     * @param carr the <code>char[]</code>
     * @return <code>new char[0]</code> if <code>null</code>..
     */
    public static char[] nvl(char[] carr) {
        return carr == null ? new char[0] : carr;
    }

    /**
     * Returns
     * <code>0f</code> if
     * <code>null</code>..
     *
     * @param f the Float
     * @return <code>0f</code> if  <code>null</code>..
     */
    public static Float nvl(Float f) {
        return f == null ? 0f : f;
    }

    /**
     * Returns
     * <code>0L</code> if
     * <code>null</code>..
     *
     * @param l the Long
     * @return <code>0L</code> if  <code>null</code>..
     */
    public static Long nvl(Long l) {
        return l == null ? 0L : l;
    }

    /**
     * Returns
     * <code>0</code> if
     * <code>null</code>.
     *
     * @param i the Integer
     * @return <code>0L</code> if null.
     */
    public static Integer nvl(Integer i) {
        return i == null ? 0 : i;
    }

    /**
     * Returns
     * <code>""</code> if
     * <code>null</code>.
     *
     * @param s the String
     * @return <code>"</code> if null.
     */
    public static String nvl(String s) {
        return s == null ? "" : s;
    }
}
