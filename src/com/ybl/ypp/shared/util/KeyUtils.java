package com.ybl.ypp.shared.util;

import com.ybl.ypp.shared.constants.Constants;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.RandomStringUtils;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemReader;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.io.IOException;
import java.io.StringReader;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Optional;

import static java.nio.charset.StandardCharsets.UTF_8;

public class KeyUtils {

	public static final String AES_ALGORITHM = "AES";
	public static final Integer AES_GCM_KEY_SIZE = 256;
	public static final int AES_GCM_TAG_SIZE = 128; // 16 * 8
	public static final Integer AES_CBC_KEY_SIZE = 128;
	public static final String RSA_ALGORITHM = "RSA";
	public static final Integer RSA_ECB_KEY_SIZE = 2048;
	public static final Integer keySize16 = 16;
	public static final Integer keySize32 = 32;
	public static final Integer ivSize16 = 16;

	public static SecretKey getAesGcmKey() throws NoSuchAlgorithmException {
		KeyGenerator keyGenerator = KeyGenerator.getInstance(AES_ALGORITHM);
		keyGenerator.init(AES_GCM_KEY_SIZE);
		return keyGenerator.generateKey();
	}

	public static SecretKey getAesGcmKey(Optional<Integer> size) throws NoSuchAlgorithmException {
		KeyGenerator keyGenerator = KeyGenerator.getInstance(AES_ALGORITHM);
		keyGenerator.init(size.orElse(AES_GCM_KEY_SIZE));
		return keyGenerator.generateKey();
	}

	public static SecretKey getAesCbcKey() throws NoSuchAlgorithmException {
		KeyGenerator keyGenerator = KeyGenerator.getInstance(AES_ALGORITHM);
		keyGenerator.init(AES_CBC_KEY_SIZE);
		SecretKey key = keyGenerator.generateKey();
		return key;
	}

	public static SecretKey getAesCbcKey(Optional<Integer> size) throws NoSuchAlgorithmException {
		KeyGenerator keyGenerator = KeyGenerator.getInstance(AES_ALGORITHM);
		keyGenerator.init(size.orElse(AES_CBC_KEY_SIZE));
		SecretKey key = keyGenerator.generateKey();
		return key;
	}

	public static KeyPair getRsaEbcKey() throws NoSuchAlgorithmException {
		KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(RSA_ALGORITHM);
		keyPairGenerator.initialize(RSA_ECB_KEY_SIZE);
		return keyPairGenerator.generateKeyPair();
	}

	public static KeyPair getRsaEbcKey(Optional<Integer> size) throws NoSuchAlgorithmException {
		KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(RSA_ALGORITHM);
		keyPairGenerator.initialize(size.orElse(RSA_ECB_KEY_SIZE));
		return keyPairGenerator.generateKeyPair();
	}

	public static PublicKey getRsaPublicKey(byte[] rsaPublicKey)
			throws InvalidKeySpecException, NoSuchAlgorithmException {
		X509EncodedKeySpec keySpec = new X509EncodedKeySpec(rsaPublicKey);
		KeyFactory keyFactory = KeyFactory.getInstance(RSA_ALGORITHM);
		return keyFactory.generatePublic(keySpec);
	}

	public static PrivateKey getRsaPrivateKey(byte[] rsaPrivateKey)
			throws InvalidKeySpecException, NoSuchAlgorithmException {
		PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(rsaPrivateKey);
		KeyFactory keyFactory = KeyFactory.getInstance(RSA_ALGORITHM);
		return keyFactory.generatePrivate(keySpec);
	}

	public static byte[] getPemContent(String key) throws IOException {
		PemReader pemReader = new PemReader(new StringReader(key));
		PemObject pemObject = pemReader.readPemObject();
		return pemObject.getContent();
	}

	public static PublicKey getRsaPublicKey(String key) throws NoSuchAlgorithmException, InvalidKeySpecException, IOException {
		PemReader pemReader = new PemReader(new StringReader(key));
		PemObject pemObject = pemReader.readPemObject();
		X509EncodedKeySpec spec = new X509EncodedKeySpec(pemObject.getContent());
		KeyFactory kf = KeyFactory.getInstance(RSA_ALGORITHM);
		return kf.generatePublic(spec);
	}

	public static boolean verifyData(String token, PublicKey key, String data) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
		Signature signature = Signature.getInstance("SHA1WithRSA");
		signature.initVerify(key);
		signature.update(data.getBytes());
		return signature.verify(Base64.decodeBase64(token));
	}

	public static String signData(String data, PrivateKey key) throws NoSuchAlgorithmException, InvalidKeySpecException, InvalidKeyException, SignatureException {
		Signature signature = Signature.getInstance("SHA1WithRSA");
		signature.initSign(key);
		signature.update(data.getBytes());
		return Base64.encodeBase64String(signature.sign());
	}

	public static String generateIv(int ivSize) {
		return RandomStringUtils.randomNumeric(ivSize);
	}

	public static String generateKey(int keySize) {
		return RandomStringUtils.random(keySize, true, true);
	}

	public static String generateKey(Optional<String> version) throws NoSuchAlgorithmException {
		if(version.isPresent() && Constants.V2.equalsIgnoreCase(version.get())) {
			return generateKey(32);
		} else {
			return Base64.encodeBase64String(getAesCbcKey().getEncoded());
		}
	}
	
	public static byte[] privateKeyBytes(String rsaPrivateKey){
		return Base64.decodeBase64(rsaPrivateKey.getBytes(UTF_8));
	}
}
