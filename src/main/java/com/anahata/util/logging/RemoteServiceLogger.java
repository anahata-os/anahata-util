package com.anahata.util.logging;

import com.anahata.util.hessian.HessianUtils;
import com.anahata.util.transport.rpc.RpcStreamer;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.ejb.EJBException;
import javax.enterprise.event.Event;
import javax.inject.Inject;
import lombok.AllArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

/**
 * Log calls through Hessian to get the size of data sent and received.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Slf4j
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
        if (log.isDebugEnabled()) {
            log.debug(
                    "Invoking @RemoteService {} {}.{} with {} bytes of args data. Compressed size {}. Compression calculation took {} ",
                    method.getReturnType(),
                    method.getDeclaringClass().getSimpleName(),
                    method.getName(),
                    argsSize, compressTs);

        }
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
