/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.service.rpc;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Arrays;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.commons.beanutils.MethodUtils;

/**
 * RPC invocation.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor
@Getter
public class Rpc implements Serializable {
    private Rpc() {
    }

    public Rpc(Class clazz, Method method, Object[] args) {
        this.clazz = clazz.getName();
        this.methodName = method.getName();
        methodParamTypes = new String[method.getParameterTypes().length];
        for (int i = 0; i < methodParamTypes.length; i++) {
            methodParamTypes[i] = method.getParameterTypes()[i].getName();
        }
        this.args = args;
    }

    private String clazz;

    private String methodName;

    private String[] methodParamTypes;

    @Getter
    private Object[] args;

    Class getClazz() throws ClassNotFoundException {
        return Class.forName(clazz);
    }

    Method getMethod() throws NoSuchMethodException, ClassNotFoundException {
        return MethodUtils.getAccessibleMethod(getClazz(), methodName, getMethodParamTypes());
    }

    private Class[] getMethodParamTypes() throws ClassNotFoundException {
        Class[] ret = new Class[methodParamTypes.length];
        for (int i = 0; i < methodParamTypes.length; i++) {
            ret[i] = Class.forName(methodParamTypes[i]);
        }
        return ret;
    }

    @Override
    public String toString() {
        return "RpcRequest{" + "clazz=" + clazz + ", methodName=" + methodName + ", methodParamTypes=" + Arrays.toString(
                methodParamTypes) + ", args=" + args + '}';
    }
}
