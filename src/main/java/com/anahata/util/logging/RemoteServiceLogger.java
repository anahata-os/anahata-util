package com.anahata.util.logging;

import com.anahata.util.hessian.HessianUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Log calls through Hessian to get the size of data sent and received.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Slf4j
@AllArgsConstructor
public class RemoteServiceLogger implements InvocationHandler {
    private Object hessianProxy;

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        long sentData = HessianUtils.getDataSize(args);
        long ts = System.currentTimeMillis();
        log.debug("Invoking @RemoteService {}.{} sent data = {} bytes", method.getDeclaringClass().getSimpleName(),
                method.getName(),
                sentData);
        Object ret = null;
        try {
            ret = method.invoke(hessianProxy, args);
        } catch (InvocationTargetException e) {
            throw e.getCause()!=null?e.getCause():e;
        }
        long receivedData = HessianUtils.getDataSize(ret);
        ts = System.currentTimeMillis() - ts;
        log.debug("@RemoteService {}.{} received data = {} bytes. took {} ms ",
                method.getDeclaringClass().getSimpleName(),
                method.getName(), receivedData, ts);
        return ret;
    }
}
