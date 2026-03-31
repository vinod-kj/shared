package com.ybl.ypp.shared.service;

import com.ybl.ypp.shared.enumeration.AlgorithmEnum;
import com.ybl.ypp.shared.enumeration.KeyTypeEnum;
import com.ybl.ypp.shared.util.EncryptDecryptDtoUtils;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import javax.crypto.Cipher;
import com.ybl.ypp.shared.util.KeyUtils;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import com.ybl.ypp.shared.service.EncryptionDecryption;

import java.util.Optional;
import com.ybl.ypp.shared.util.Base64Util;
import static java.nio.charset.StandardCharsets.UTF_8;

@Service(AlgorithmEnum.Constants.AES_GCM_ALGORITHM)
public class AESGCMEncryptionDecryption implements EncryptionDecryption {
    private final static Logger log = LoggerFactory.getLogger(AESGCMEncryptionDecryption.class);

    @Override
    public String encrypt(String plainText, byte[] initVector, byte[] secretKey, AlgorithmEnum algorithm) throws Exception {
		SecretKey sKeySpec = new SecretKeySpec(secretKey, 0, secretKey.length, KeyUtils.AES_ALGORITHM);
		Cipher cipher = Cipher.getInstance(algorithm.getPadding());
		GCMParameterSpec gcmParamSpec = new GCMParameterSpec(KeyUtils.AES_GCM_TAG_SIZE, initVector);
		cipher.init(Cipher.ENCRYPT_MODE, sKeySpec, gcmParamSpec);
		byte[] bytes = cipher.doFinal(plainText.getBytes(UTF_8));
		return Base64.encodeBase64String(bytes);
    }

	@Override
	public String encrypt(EncryptDecryptDtoUtils encryptDecryptDtoUtils) throws Exception {
		byte[] bytes;
		SecretKey sKeySpec = new SecretKeySpec(encryptDecryptDtoUtils.getSecretKey(), 0, encryptDecryptDtoUtils.getSecretKey().length, KeyUtils.AES_ALGORITHM);
		GCMParameterSpec gcmParamSpec = new GCMParameterSpec(KeyUtils.AES_GCM_TAG_SIZE, encryptDecryptDtoUtils.getInitVector());
		Cipher cipher = Cipher.getInstance(encryptDecryptDtoUtils.getAlgorithm().getPadding());
		cipher.init(Cipher.ENCRYPT_MODE, sKeySpec, gcmParamSpec);
		if(encryptDecryptDtoUtils.isPlainText()){
			bytes = cipher.doFinal(encryptDecryptDtoUtils.getTextContent().getBytes(UTF_8));
		}else{
			bytes = cipher.doFinal(Base64.decodeBase64(encryptDecryptDtoUtils.getTextContent().getBytes(UTF_8)));
		}
		return Base64.encodeBase64String(bytes);
	}

	@Override
    public String decrypt(String base64String, byte[] initVector, byte[] secretKey, AlgorithmEnum algorithm) throws Exception {
		SecretKey sKeySpec = new SecretKeySpec(secretKey, 0, secretKey.length, KeyUtils.AES_ALGORITHM);
		Cipher cipher = Cipher.getInstance(algorithm.getPadding());
		GCMParameterSpec gcmParamSpec = new GCMParameterSpec(KeyUtils.AES_GCM_TAG_SIZE, initVector);
		cipher.init(Cipher.DECRYPT_MODE, sKeySpec, gcmParamSpec);
		byte[] bytes = cipher.doFinal(Base64.decodeBase64(base64String.getBytes(UTF_8)));
		return new String(bytes, UTF_8);
    }

	@Override
	public String decrypt(EncryptDecryptDtoUtils encryptDecryptDtoUtils) throws Exception {
		byte[] bytes;
		SecretKey sKeySpec = new SecretKeySpec(encryptDecryptDtoUtils.getSecretKey(), 0, encryptDecryptDtoUtils.getSecretKey().length, KeyUtils.AES_ALGORITHM);
		GCMParameterSpec gcmParamSpec = new GCMParameterSpec(KeyUtils.AES_GCM_TAG_SIZE, encryptDecryptDtoUtils.getInitVector());
		Cipher cipher = Cipher.getInstance(encryptDecryptDtoUtils.getAlgorithm().getPadding());
		cipher.init(Cipher.DECRYPT_MODE, sKeySpec, gcmParamSpec);
		if(encryptDecryptDtoUtils.isPlainText()){
			bytes = cipher.doFinal(encryptDecryptDtoUtils.getTextContent().getBytes(UTF_8));
		}else{
			bytes = cipher.doFinal(Base64.decodeBase64(encryptDecryptDtoUtils.getTextContent().getBytes(UTF_8)));
		}
		return new String(bytes, UTF_8);
	}
}
