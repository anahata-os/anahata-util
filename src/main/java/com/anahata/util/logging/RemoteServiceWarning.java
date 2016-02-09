/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.logging;

/*
 * #%L
 * anahata-util
 * %%
 * Copyright (C) 2012 - 2014 <A HREF="http://www.anahata.uno">Anahata Technologies Pty Ltd</A>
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
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Arrays;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ArrayUtils;

/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Getter
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class RemoteServiceWarning implements Serializable {

    private String className;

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

    public static RemoteServiceWarning newSlow(String className, Method method, Object[] args, long argsSize, Object ret, long retSize,
            long time) {
        RemoteServiceWarning warning = new RemoteServiceWarning();
        warning.className = className;
        warning.method = method;
        warning.args = args;
        warning.argsSize = argsSize;
        warning.ret = ret;
        warning.retSize = retSize;
        warning.time = time;
        warning.reason = Reason.SLOW;
        return warning;
    }

    public static RemoteServiceWarning newArgsLarge(String className, Method method, Object[] args, long argsSize) {
        RemoteServiceWarning warning = new RemoteServiceWarning();
        warning.className = className;
        warning.method = method;
        warning.args = args;
        warning.argsSize = argsSize;
        warning.reason = Reason.ARGS_LARGE;
        return warning;
    }

    public static RemoteServiceWarning newRetLarge(String className, Method method, Object ret, long retSize) {
        RemoteServiceWarning warning = new RemoteServiceWarning();
        warning.className = className;
        warning.method = method;
        warning.retSize = retSize;
        warning.reason = Reason.RET_LARGE;
        return warning;
    }

    public String getMethodName() {
        return method.getName();
    }

    public void logWarn() {
        log.warn("SLOW SLOW SLOW!!! " + toString());
    }
    
    public PerformanceInfo toPerformanceInfo() {
        return new PerformanceInfo(this);
    }

    @Override
    public String toString() {
        return "RemoteServiceWarning{"
                + "className= " + className
                + ", method=" + method
                + ", args=" + ArrayUtils.toString(args)
                + ", ret=" + ret
                + ", time=" + time
                + ", argsSize=" + argsSize
                + ", retSize=" + retSize
                + ", reason=" + reason + '}';
    }

    @AllArgsConstructor
    @Data
    public static class PerformanceInfo implements Serializable {
        
        private final String className;
        
        private final String methodName;
        
        private final Reason reason;

        public PerformanceInfo(@NonNull RemoteServiceWarning warning) {
            className = warning.getClassName();
            methodName = warning.getMethodName();
            reason = warning.getReason();
        }
        
        
    }
}
