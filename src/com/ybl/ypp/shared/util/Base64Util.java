package com.ybl.ypp.shared.util;

import java.util.Base64;
import static java.nio.charset.StandardCharsets.UTF_8;

import java.security.SecureRandom;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Base64Util {

	public static String encodeV1(byte[] bytes) {
		// return Base64.getEncoder().encodeToString(bytes);
		return new String(Base64.getEncoder().encode(bytes), UTF_8);
	}

    public static String encodeV2(byte[] bytes) {
        return new String(bytes, UTF_8);
    }

	public static String encodeV3(String plainText) {
		byte[] bytes = plainText.getBytes(UTF_8);
		//return Base64.getEncoder().encodeToString(bytes);
		return new String(Base64.getEncoder().encode(bytes), UTF_8);
	}

	public static byte[] encodeV4(byte[] bytes) { //contents.getBytes(UTF_8) to base64 bytes
		return Base64.getEncoder().encode(bytes);
	}

	public static String decodeV1(String base64String) {
		byte[] bytes = base64String.getBytes(UTF_8);
		byte[] decoded = Base64.getDecoder().decode(bytes);
		return encodeV2(decoded);
	}

    public static byte[] decodeV2(String base64String) {
        byte[] bytes = base64String.getBytes(UTF_8);
        return Base64.getDecoder().decode(bytes);
    }

	public static byte[] decodeV3(byte[] bytes) {  //contents.getBytes(UTF_8) to base64 bytes
		return Base64.getDecoder().decode(bytes);
	}

    //method to generate secure random string for given length
	public static String generateRandomText(int size) {
		byte[] ivBytes = new byte[size];
		new SecureRandom().nextBytes(ivBytes);

		// Encode the byte array using Base64
		String ivBase64 = java.util.Base64.getEncoder().encodeToString(ivBytes);
		return ivBase64.substring(0, size);
	}
}
