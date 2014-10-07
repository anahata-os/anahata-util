/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.transport.rpc;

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

import com.anahata.util.cdi.Cdi;
import com.anahata.util.io.AnahataCompressionUtils;
import com.anahata.util.io.AnahataSerializationUtils;
import com.anahata.util.io.CompressionType;
import com.anahata.util.io.SerializationType;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.jms.BytesMessage;
import javax.jms.JMSException;
import javax.jms.Message;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.beanutils.MethodUtils;
import org.apache.commons.compress.compressors.CompressorException;
import org.apache.commons.lang3.Validate;

/**
 * RPC invocation.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Getter
@Slf4j
public final class Rpc implements Serializable {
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

    public static Rpc parse(Message message) throws JMSException, IOException, CompressorException {
        RpcStreamer streamer = Cdi.get(RpcStreamer.class);
        CompressionType compression = AnahataCompressionUtils.readHeader(message);
        SerializationType serialization = AnahataSerializationUtils.readHeader(message);
        streamer.setCompressionType(compression);
        streamer.setSerializationType(serialization);
        BytesMessage bytesMessage = (BytesMessage)message;
        log.trace("BodyLength: {}", bytesMessage.getBodyLength());
        byte[] barr = new byte[(int)bytesMessage.getBodyLength()];
        bytesMessage.readBytes(barr);
        log.trace("received bytes {} ", barr);
        final Rpc rpc = streamer.uncompressDeserialize(barr);
        return rpc;
    }

}
