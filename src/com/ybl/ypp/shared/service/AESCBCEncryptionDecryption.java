package com.ybl.ypp.shared.service;

import com.ybl.ypp.shared.enumeration.AlgorithmEnum;
import com.ybl.ypp.shared.enumeration.KeyTypeEnum;
import com.ybl.ypp.shared.util.EncryptDecryptDtoUtils;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.util.Optional;
import com.ybl.ypp.shared.util.Base64Util;
import com.ybl.ypp.shared.util.KeyUtils;
import com.ybl.ypp.shared.service.EncryptionDecryption;
import static java.nio.charset.StandardCharsets.UTF_8;

@Service(AlgorithmEnum.Constants.AES_CBC_ALGORITHM)
public class AESCBCEncryptionDecryption implements EncryptionDecryption {

    private final static Logger log = LoggerFactory.getLogger(AESCBCEncryptionDecryption.class);

    @Override
    public String encrypt(String plainText, byte[] initVector, byte[] secretKey, AlgorithmEnum algorithm) throws Exception {
		SecretKeySpec sKeySpec = new SecretKeySpec(secretKey, KeyUtils.AES_ALGORITHM);
		IvParameterSpec ivParameterSpec = new IvParameterSpec(initVector);
		Cipher cipher = Cipher.getInstance(algorithm.getPadding());
		cipher.init(Cipher.ENCRYPT_MODE, sKeySpec, ivParameterSpec);
		byte[] bytes = cipher.doFinal(plainText.getBytes(UTF_8));
		return Base64.encodeBase64String(bytes);
    }

	@Override
	public String encrypt(EncryptDecryptDtoUtils encryptDecryptDtoUtils) throws Exception {
		byte[] bytes;
		SecretKeySpec sKeySpec = new SecretKeySpec(encryptDecryptDtoUtils.getSecretKey(), KeyUtils.AES_ALGORITHM);
		IvParameterSpec ivParameterSpec = new IvParameterSpec(encryptDecryptDtoUtils.getInitVector());
		Cipher cipher = Cipher.getInstance(encryptDecryptDtoUtils.getAlgorithm().getPadding());
		cipher.init(Cipher.ENCRYPT_MODE, sKeySpec, ivParameterSpec);
		if(encryptDecryptDtoUtils.isPlainText()){
			bytes = cipher.doFinal(encryptDecryptDtoUtils.getTextContent().getBytes(UTF_8));
		}else{
			bytes = cipher.doFinal(Base64.decodeBase64(encryptDecryptDtoUtils.getTextContent().getBytes(UTF_8)));
		}
		return Base64.encodeBase64String(bytes);
	}

	@Override
    public String decrypt(String base64String, byte[] initVector, byte[] secretKey, AlgorithmEnum algorithm) throws Exception {
		SecretKeySpec sKeySpec = new SecretKeySpec(secretKey, KeyUtils.AES_ALGORITHM);
		IvParameterSpec ivParameterSpec = new IvParameterSpec(initVector);
		Cipher cipher = Cipher.getInstance(algorithm.getPadding());
		cipher.init(Cipher.DECRYPT_MODE, sKeySpec, ivParameterSpec);
		byte[] bytes = cipher.doFinal(Base64.decodeBase64(base64String.getBytes(UTF_8)));
		return new String(bytes, UTF_8);
    }

	@Override
	public String decrypt(EncryptDecryptDtoUtils encryptDecryptDtoUtils) throws Exception {
		byte[] bytes;
		SecretKeySpec sKeySpec = new SecretKeySpec(encryptDecryptDtoUtils.getSecretKey(), KeyUtils.AES_ALGORITHM);
		IvParameterSpec ivParameterSpec = new IvParameterSpec(encryptDecryptDtoUtils.getInitVector());
		Cipher cipher = Cipher.getInstance(encryptDecryptDtoUtils.getAlgorithm().getPadding());
		cipher.init(Cipher.DECRYPT_MODE, sKeySpec, ivParameterSpec);
		if(encryptDecryptDtoUtils.isPlainText()){
			bytes = cipher.doFinal(encryptDecryptDtoUtils.getTextContent().getBytes(UTF_8));
		}else{
			bytes = cipher.doFinal(Base64.decodeBase64(encryptDecryptDtoUtils.getTextContent().getBytes(UTF_8)));
		}
		return new String(bytes, UTF_8);
	}
}
