/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.service.rpc;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * RPC invocation.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor
@Getter
public class Rpc implements Serializable {
    public Rpc() {
    }

    Class clazz;

    String methodName;

    Class[] methodParamTypes;

    Object[] args;

    @Override
    public String toString() {
        return "RpcRequest{" + "clazz=" + clazz + ", methodName=" + methodName + ", methodParamTypes=" + methodParamTypes + ", args=" + args + '}';
    }
}
