/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.logging;

import java.io.Serializable;
import java.lang.reflect.Method;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Getter
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class RemoteServiceWarning implements Serializable {
    private Method method;

    private Object[] args;

    private Object ret;

    private long time;

    private long argsSize;

    private long retSize;

    private Reason reason;

    public static enum Reason {
        SLOW,
        ARGS_LARGE,
        RET_LARGE;
    }

    public static RemoteServiceWarning newSlow(Method method, Object[] args, long argsSize, Object ret, long retSize,
            long time) {
        RemoteServiceWarning warning = new RemoteServiceWarning();
        warning.method = method;
        warning.args = args;
        warning.argsSize = argsSize;
        warning.ret = ret;
        warning.retSize = retSize;
        warning.time = time;
        warning.reason = Reason.SLOW;
        return warning;
    }

    public static RemoteServiceWarning newArgsLarge(Method method, Object[] args, long argsSize) {
        RemoteServiceWarning warning = new RemoteServiceWarning();
        warning.method = method;
        warning.args = args;
        warning.argsSize = argsSize;
        warning.reason = Reason.ARGS_LARGE;
        return warning;
    }

    public static RemoteServiceWarning newRetLarge(Method method, Object ret, long retSize) {
        RemoteServiceWarning warning = new RemoteServiceWarning();
        warning.method = method;
        warning.retSize = retSize;
        warning.reason = Reason.RET_LARGE;
        return warning;
    }

    public void logWarn() {
        log.warn("SLOW SLOW SLOW!!! " + toString());
    }

    @Override
    public String toString() {
        return "RemoteServiceWarning{" + "method=" + method + ", args=" + args + ", ret=" + ret + ", time=" + time + ", argsSize=" + argsSize + ", retSize=" + retSize + ", reason=" + reason + '}';
    }
}
