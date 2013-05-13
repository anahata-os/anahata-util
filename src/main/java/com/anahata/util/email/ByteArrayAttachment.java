/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.anahata.util.email;

import lombok.AllArgsConstructor;
import lombok.Getter;
/**
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@AllArgsConstructor
@Getter
public class ByteArrayAttachment {
    private final String name;
    private final byte[] data;
}
