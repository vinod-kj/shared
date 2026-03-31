package com.ybl.ypp.shared.util;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Collection;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommonEncryptionDecryptionUtil {
	
	private static final Logger log = LoggerFactory.getLogger(CommonEncryptionDecryptionUtil.class);
	private static final String RSA_ECB_PKCS1PADDING = "RSA/ECB/PKCS1PADDING";
	private static final String AES_GCM_NOPADDING = "AES/GCM/NoPadding";
	private static final String AES_ALGORITHM = "AES";
	private static final String RSA_ALGORITHM = "RSA";

	public static String encrypt(byte[] data, Key key) throws NoSuchPaddingException, NoSuchAlgorithmException,
			InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
		Cipher cipher = Cipher.getInstance(RSA_ECB_PKCS1PADDING);
		cipher.init(Cipher.ENCRYPT_MODE, key);
		return java.util.Base64.getEncoder().encodeToString(cipher.doFinal(data));
	}

	public static String encrypt(byte[] data,String rsaPrivateKey) throws IllegalBlockSizeException, InvalidKeyException, BadPaddingException,
			NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeySpecException {
		return encrypt(data, getPrivateKey(rsaPrivateKey));
	}

	public static byte[] decrypt(byte[] data, Key key) throws NoSuchPaddingException, NoSuchAlgorithmException,
	InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
		Cipher cipher = Cipher.getInstance(RSA_ECB_PKCS1PADDING);
		cipher.init(Cipher.DECRYPT_MODE, key);
		return cipher.doFinal(data);
	}

	public static  byte[] decrypt(String data,String rsaPrivateKey) throws IllegalBlockSizeException, InvalidKeyException, BadPaddingException,
	NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeySpecException {
		return decrypt(Base64.decodeBase64(data), getPrivateKey(rsaPrivateKey));
	}

	public static PrivateKey getPrivateKey(String rsaPrivateKey) {
		PrivateKey key = null;
		try {
			PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(
					org.apache.commons.codec.binary.Base64.decodeBase64(rsaPrivateKey.getBytes()));
			KeyFactory keyFactory = KeyFactory.getInstance(RSA_ALGORITHM);
			key = keyFactory.generatePrivate(keySpec);
		} catch (Exception e) {
			log.error("Private Key Exception: {}", e.getMessage(), e);
		}
		return key;
	}
	
	public static String aesGcmEncrypt(String message, byte[] decodedIv, byte[] decodedKey) throws Exception {
    	SecretKey originalKey = new SecretKeySpec(decodedKey, 0, decodedKey.length, AES_ALGORITHM);
    	Cipher cipher = Cipher.getInstance(AES_GCM_NOPADDING);
    	GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(16 * 8, decodedIv);
    	cipher.init(Cipher.ENCRYPT_MODE, originalKey, gcmParameterSpec);
    	return java.util.Base64.getEncoder().encodeToString((cipher.doFinal(message.getBytes())));
    }
	
	public static String aesGcmDecrypt(String message, byte[] decodedIv, byte[] decodedKey) throws Exception {
    	SecretKey originalKey = new SecretKeySpec(decodedKey, 0, decodedKey.length, AES_ALGORITHM);
    	Cipher cipher = Cipher.getInstance(AES_GCM_NOPADDING);
    	GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(16 * 8, decodedIv);
    	cipher.init(Cipher.DECRYPT_MODE, originalKey, gcmParameterSpec);
    	byte encstr[] = cipher.doFinal(org.apache.commons.codec.binary.Base64.decodeBase64(message));
    	return new String(encstr);
    }

	public static void getAllHeaders(HttpServletResponse response) {
		String headerString = "";
		Collection<String> headerNames = response.getHeaderNames();
		for (String headerName : headerNames) {
			for (String headerValue : response.getHeaders(headerName)) {
				if (headerString.length() != 0) {
					headerString += "\n";
				}
				headerString += headerName + ": " + headerValue;
			}
		}
		log.info("getAllHeaders: {}", headerString);
	}
}
