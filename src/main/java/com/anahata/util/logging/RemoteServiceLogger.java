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


import com.anahata.util.transport.rpc.RpcStreamer;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.enterprise.context.Dependent;
import javax.enterprise.event.Event;
import javax.inject.Inject;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

/**
 * Log calls through Hessian to get the size of data sent and received.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Slf4j
@Dependent
public class RemoteServiceLogger implements InvocationHandler {
    private static long DEFAULT_MAX_RET_SIZE = 64 * 1024;

    private static long DEFAULT_MAX_ARGS_SIZE = 32 * 1024;

    private static long DEFAULT_MAX_TIME = 3 * 1000;

    @Inject
    private Event<RemoteServiceWarning> event;

    @Setter
    private Object remoteProxy;

    @Inject
    private RpcStreamer streamer;

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        long maxArgsSize = getMaxArgsSize(method);
        long maxRetSize = getMaxRetSize(method);
        long maxTime = getMaxTime(method);
        long compressTs = System.currentTimeMillis();
        long argsSize = streamer.getCompressedSize(args);
        compressTs = System.currentTimeMillis() - compressTs;
        if (argsSize > maxArgsSize) {
            RemoteServiceWarning warn = RemoteServiceWarning.newArgsLarge(method, args, argsSize);
            log.debug(
                    "firing " + warn);
            try {
                event.fire(warn);
            } catch (Exception e) {
                log.warn("Exception firing argsSize warning event", e);
            }
        }
        long time = System.currentTimeMillis();
        if (log.isDebugEnabled()) {
            log.debug("Invoking @RemoteService {} {}.{} with {} bytes of args data", method.getReturnType(),
                    method.getDeclaringClass().getSimpleName(),
                    method.getName(),
                    argsSize);
        }

        Object ret = null;
        try {
            ret = method.invoke(remoteProxy, args);
        } catch (Throwable e) {
            while (e instanceof InvocationTargetException && e.getCause() != null) {
                e = e.getCause();
            }
            log.debug("unwrapped exception: {}", e);
            throw e;
        }
        time = System.currentTimeMillis() - time;
        long retSize = streamer.getCompressedSize(ret);

        if (time > maxTime) {
            RemoteServiceWarning warn = RemoteServiceWarning.newSlow(method, args, argsSize, ret, retSize, time);
            log.debug("firing " + warn);
            try {
                event.fire(warn);
            } catch (Exception e) {
                log.warn("Exception firing maxTime warning event", e);
            }
        }

        if (retSize > maxRetSize) {
            RemoteServiceWarning warn = RemoteServiceWarning.newRetLarge(method, ret, retSize);
            log.debug("firing " + warn);
            try {
                event.fire(warn);
            } catch (Exception e) {
                log.warn("Exception firing retSize warning event", e);
            }
        }

        log.debug("@RemoteService {}.{} received data = {} bytes. took {} ms ",
                method.getDeclaringClass().getSimpleName(),
                method.getName(), retSize, time);
        return ret;
    }

    private long getMaxArgsSize(Method method) {
        return DEFAULT_MAX_ARGS_SIZE;
    }

    private long getMaxRetSize(Method method) {
        return DEFAULT_MAX_RET_SIZE;
    }

    private long getMaxTime(Method method) {
        return DEFAULT_MAX_TIME;
    }
}
