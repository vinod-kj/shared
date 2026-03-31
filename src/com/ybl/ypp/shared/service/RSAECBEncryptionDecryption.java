package com.ybl.ypp.shared.service;

import com.ybl.ypp.shared.enumeration.AlgorithmEnum;
import com.ybl.ypp.shared.enumeration.KeyTypeEnum;

import java.util.Optional;
import com.ybl.ypp.shared.util.Base64Util;
import com.ybl.ypp.shared.util.EncryptDecryptDtoUtils;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import javax.crypto.Cipher;
import com.ybl.ypp.shared.service.EncryptionDecryption;
import com.ybl.ypp.shared.util.KeyUtils;
import static java.nio.charset.StandardCharsets.UTF_8;

@Service(AlgorithmEnum.Constants.RSA_ECB_ALGORITHM)
public class RSAECBEncryptionDecryption implements EncryptionDecryption {
    private final static Logger log = LoggerFactory.getLogger(RSAECBEncryptionDecryption.class);

    @Override
    public String encrypt(String base64String, byte[] initVector, byte[] secretKey, AlgorithmEnum algorithm) throws Exception {
		Cipher cipher = Cipher.getInstance(algorithm.getPadding());
		cipher.init(Cipher.ENCRYPT_MODE, KeyUtils.getRsaPrivateKey(secretKey));
		byte[] bytes = cipher.doFinal(Base64.decodeBase64(base64String.getBytes(UTF_8)));
		return Base64.encodeBase64String(bytes);
    }

	@Override
	public String encrypt(EncryptDecryptDtoUtils encryptDecryptDtoUtils) throws Exception {
		byte[] bytes;
		Cipher cipher = Cipher.getInstance(encryptDecryptDtoUtils.getAlgorithm().getPadding());
		if(encryptDecryptDtoUtils.getKeyType().get().equals(KeyTypeEnum.PRIVATE)){
			cipher.init(Cipher.ENCRYPT_MODE, KeyUtils.getRsaPrivateKey(encryptDecryptDtoUtils.getSecretKey()));
		}else if(encryptDecryptDtoUtils.getKeyType().get().equals(KeyTypeEnum.PUBLIC)){
			cipher.init(Cipher.ENCRYPT_MODE, KeyUtils.getRsaPublicKey(encryptDecryptDtoUtils.getSecretKey()));
		}
		if(encryptDecryptDtoUtils.isPlainText()){
			bytes = cipher.doFinal(encryptDecryptDtoUtils.getTextContent().getBytes(UTF_8));
		}else{
			bytes = cipher.doFinal(Base64.decodeBase64(encryptDecryptDtoUtils.getTextContent().getBytes(UTF_8)));
		}
		return Base64.encodeBase64String(bytes);
	}

	@Override
    public String decrypt(String base64String, byte[] initVector, byte[] secretKey, AlgorithmEnum algorithm) throws Exception {
		Cipher cipher = Cipher.getInstance(algorithm.getPadding());
		cipher.init(Cipher.DECRYPT_MODE, KeyUtils.getRsaPrivateKey(secretKey));
		byte[] bytes = cipher.doFinal(Base64.decodeBase64(base64String.getBytes(UTF_8)));
		return new String(bytes, UTF_8);
    }

	@Override
	public String decrypt(EncryptDecryptDtoUtils encryptDecryptDtoUtils) throws Exception {
		byte[] bytes;
		Cipher cipher = Cipher.getInstance(encryptDecryptDtoUtils.getAlgorithm().getPadding());
		if(encryptDecryptDtoUtils.getKeyType().get().equals(KeyTypeEnum.PRIVATE)){
			cipher.init(Cipher.DECRYPT_MODE, KeyUtils.getRsaPrivateKey(encryptDecryptDtoUtils.getSecretKey()));
		}else if(encryptDecryptDtoUtils.getKeyType().get().equals(KeyTypeEnum.PUBLIC)){
			cipher.init(Cipher.DECRYPT_MODE, KeyUtils.getRsaPublicKey(encryptDecryptDtoUtils.getSecretKey()));
		}
		if(encryptDecryptDtoUtils.isPlainText()){
			bytes = cipher.doFinal(encryptDecryptDtoUtils.getTextContent().getBytes(UTF_8));
		}else{
			bytes = cipher.doFinal(Base64.decodeBase64(encryptDecryptDtoUtils.getTextContent().getBytes(UTF_8)));
		}
		return new String(bytes, UTF_8);
	}
}
