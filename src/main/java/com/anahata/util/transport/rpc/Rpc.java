/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.transport.rpc;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.beanutils.MethodUtils;
import org.apache.commons.lang3.Validate;

/**
 * RPC invocation.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Getter
@Slf4j
public final class Rpc implements Serializable {
    private Rpc() {
    }

    public Rpc(Method method, Object[] args) {
        this(method.getDeclaringClass(), method, args);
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

    public Class getClazz() throws ClassNotFoundException {
        return Class.forName(clazz);
    }

    public Method getMethod() throws NoSuchMethodException, ClassNotFoundException {
        Class loadedClazz = getClazz();
        Class[] paramTypes = getMethodParamTypes();
        log.trace("Class {}, ", loadedClazz);
        log.trace("Parameter Types {}, ", (Object[])paramTypes);
        log.trace("Method name {}, ", methodName);
        Method method = MethodUtils.getAccessibleMethod(loadedClazz, methodName, paramTypes);        
        Validate.notNull(method, "Could not find accessible method for %s.%s %s", clazz, methodName, paramTypes);
        log.trace("Method {}, ", method);
        return method;
    }

    /**
     * Invokes the rpc on the given object.
     *
     * @param target the target object
     * @return whatever the object returns
     *
     * @throws NoSuchMethodException
     * @throws ClassNotFoundException
     * @throws IllegalAccessException
     * @throws IllegalArgumentException
     * @throws InvocationTargetException
     */
    public Object invoke(Object target) throws NoSuchMethodException, ClassNotFoundException, IllegalAccessException,
            IllegalArgumentException, InvocationTargetException {
        return getMethod().invoke(target, args);
    }

    private Class[] getMethodParamTypes() throws ClassNotFoundException {
        Class[] ret = new Class[methodParamTypes.length];
        for (int i = 0; i < methodParamTypes.length; i++) {
            ret[i] = loadClass(methodParamTypes[i]);
        }
        return ret;
    }

    @Override
    public String toString() {
        return "RpcRequest{" + "clazz=" + clazz + ", methodName=" + methodName + ", methodParamTypes=" + Arrays.toString(
                methodParamTypes) + ", args=" + args + '}';
    }

    private static Class<?> loadClass(String name) throws ClassNotFoundException {
        if (primitiveClasses.containsKey(name)) {
            return primitiveClasses.get(name);
        } else {
            return Class.forName(name);
        }
    }

    private static final Map<String, Class<?>> primitiveClasses = new HashMap<>();

    static {
        primitiveClasses.put("byte", byte.class);
        primitiveClasses.put("short", short.class);
        primitiveClasses.put("char", char.class);
        primitiveClasses.put("int", int.class);
        primitiveClasses.put("long", long.class);
        primitiveClasses.put("float", float.class);
        primitiveClasses.put("double", double.class);
        primitiveClasses.put("boolean", boolean.class);
    }
}
