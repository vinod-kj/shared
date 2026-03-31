package com.ybl.ypp.shared.util;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Random;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ThirdPartyEncDecUtil {

	private static final Logger log = LoggerFactory.getLogger(ThirdPartyEncDecUtil.class);

	private static SecretKeySpec secretKey;

	private static byte[] key;

	public static String getSymmKey() {
		String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890abcdefghijklmnopqrstuvwxyz";
		StringBuilder salt = new StringBuilder();
		Random rnd = new Random();
		while (salt.length() < 32) { // length of the random string.
			int index = (int) (rnd.nextFloat() * SALTCHARS.length());
			salt.append(SALTCHARS.charAt(index));
		}
		String saltStr = salt.toString();
		return saltStr;

	}

	public static String payloadEncrypt(String strToEncrypt, String secret) throws Exception {
		setKey(secret);
		Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
		cipher.init(Cipher.ENCRYPT_MODE, secretKey);
		return java.util.Base64.getEncoder().encodeToString(cipher.doFinal(strToEncrypt.getBytes("UTF-8")));
	} 

	public static void setKey(String myKey) {
		MessageDigest sha = null;
		try {
			key = myKey.getBytes("UTF-8");
			sha = MessageDigest.getInstance("SHA-1");
			key = sha.digest(key);
			key = Arrays.copyOf(key, 32);
			secretKey = new SecretKeySpec(key, "AES");
			System.out.println(key.toString());
		} 
		catch (NoSuchAlgorithmException e) {
			log.error("NoSuchAlgorithmException in setKey: {}", e.getMessage(), e);
		} 
		catch (UnsupportedEncodingException e) {
			log.error("UnsupportedEncodingException in setKey: {}", e.getMessage(), e);
		}
	}

	public static PublicKey getPublicKeyWithoutPem(String key) throws NoSuchAlgorithmException, InvalidKeySpecException, IOException {
		X509EncodedKeySpec spec = new X509EncodedKeySpec(Base64.decodeBase64(key.getBytes()));
		KeyFactory kf = KeyFactory.getInstance("RSA");
		return kf.generatePublic(spec);
	}

	public static String getEncryptedSymmetricKey(String getSymmetricKey, PublicKey PublicKeyPath) throws Exception {
		byte[] decodedKey = java.util.Base64.getDecoder().decode(getSymmetricKey);
		Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
		cipher.init(Cipher.ENCRYPT_MODE,PublicKeyPath);
		byte [] encrykey=cipher.doFinal(decodedKey);

		return java.util.Base64.getEncoder().encodeToString(encrykey);

	}

	public static String decryptSymmetricKey(String data, PrivateKey key) throws Exception {
		byte[] decodedKey = java.util.Base64.getDecoder().decode(data);
		Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
		cipher.init(Cipher.DECRYPT_MODE, key);
		byte[] decryptedText = cipher.doFinal(decodedKey);
		return java.util.Base64.getEncoder().encodeToString(decryptedText);
	}

	public static String payloadEcbDecrypt(String strToDecrypt, String secret) throws Exception {
		setKey(secret);
		Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5PADDING");
		cipher.init(Cipher.DECRYPT_MODE, secretKey);
		return new String(cipher.doFinal(java.util.Base64.getDecoder().decode(strToDecrypt)));
	}

}
