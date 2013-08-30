/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.service.rpc;

import com.caucho.hessian.io.Hessian2Input;
import com.caucho.hessian.io.Hessian2Output;
import java.io.DataOutputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.net.*;
import lombok.AllArgsConstructor;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.UsernamePasswordCredentials;
import org.apache.commons.httpclient.auth.AuthScope;
import org.apache.commons.httpclient.methods.ByteArrayRequestEntity;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.SerializationUtils;

/**
 * JDK proxy InvocationHandler for RPC calls.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor
public class RpcInvocationHandler implements InvocationHandler {
    private URL url;

    private Class clazz;

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        if (method.getDeclaringClass().equals(Object.class)) {
            return method.invoke(this, args);
        }
        Rpc req = new Rpc(clazz, method.getName(), method.getParameterTypes(), args);

        byte[] serializedRpcRequest = SerializationUtils.serialize(req);
        byte[] serializedResponse = postViaLegacyCommonsHttpClient(url, serializedRpcRequest);

        Object resp = SerializationUtils.deserialize(serializedResponse);

        if (resp instanceof RcpError) {
            ((RcpError)resp).doThrow();
        }

        return resp;
    }

    public static byte[] postViaLegacyCommonsHttpClient(URL url, byte[] ser) throws Exception {

        PostMethod post = new PostMethod(url.toString());
        URLConnection.setDefaultAllowUserInteraction(true);
        post.setRequestEntity(new ByteArrayRequestEntity(ser));
        HttpClient client = new HttpClient();
        client.getState().setCredentials(AuthScope.ANY, new UsernamePasswordCredentials("test", "123456"));
        client.executeMethod(post);
        byte[] ret = post.getResponseBody();
        post.releaseConnection();
        return ret;

    }

    //Doesn't work, servlet doesn't read any posted data.
    public static byte[] postViaJavaSE(URL url, byte[] ser) throws Exception {

        HttpURLConnection connection = (HttpURLConnection)url.openConnection();
        connection.setDoInput(true);
        connection.setDoOutput(true);
        connection.setRequestMethod("POST");
        //connection.addRequestProperty("Content - Length", String.valueOf(ser.length));
        connection.setAllowUserInteraction(true);
        connection.connect();

        DataOutputStream dstream = new DataOutputStream(connection.getOutputStream());
        // The POST line
        dstream.write(ser);
        dstream.close();
        connection.getOutputStream().flush();
        System.out.println("Connected " + connection.getResponseCode() + " psoted " + ser.length + " bytes");
        ser = IOUtils.toByteArray(connection.getInputStream());
        connection.disconnect();
        return ser;
    }

    public static void main(String[] args) throws Exception {
        Authenticator.setDefault(new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("rbernhardt", "fox".toCharArray());
            }
        });
        byte ret[] = postViaLegacyCommonsHttpClient(new URL("http://localhost:1880/jobtracking/rpc/"),
                "asdadadadssd".getBytes());

    }
}
