package com.demo;

import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;

public class CodeSnippet {

	public static void main(String[] args) throws UnsupportedEncodingException, NoSuchAlgorithmException,
			NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {

		// Plain Text Password
		String password = "";
//sample key is - "XBaNb0xmK2TNRIfcHA3F306Oi14HWAeYmtUd0qRheTc=" 
		String key = "";
//Key is converted to byte array 
		byte[] keyByteArray = new Base64().decode(key.getBytes("UTF-8"));
//SecretKeySpec is used to construct a SecretKey from a byte array 
		SecretKeySpec secretkeySpec = new SecretKeySpec(keyByteArray, "AES");
		Cipher cipher = Cipher.getInstance("aes/ecb/pkcs5padding");
		cipher.init(Cipher.ENCRYPT_MODE, secretkeySpec);
//pass plain text that is to be encrypt 
		String encrypt = (new Base64()).encodeAsString(cipher.doFinal(password.getBytes()));
//actual key in base64 format 
		System.out.println("encrypted string:" + encrypt);
	}
}