package com.ybl.ypp.shared.service;

import com.ybl.ypp.shared.enumeration.AlgorithmEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.ybl.ypp.shared.enumeration.KeyTypeEnum;
import com.ybl.ypp.shared.service.EncryptionDecryption;
import com.ybl.ypp.shared.util.EncryptDecryptDtoUtils;
import java.util.Map;
import java.util.Optional;

@Component
public class EncryptionDecryptionService {
    private final static Logger log = LoggerFactory.getLogger(EncryptionDecryptionService.class);
    @Autowired
    private Map<String, EncryptionDecryption> encryptionDecryption;

	// if RSA then base64String else plainText
    public String encryptRequest(String plainText, byte[] initVector, byte[] secretKey, AlgorithmEnum algorithm) throws Exception {
        log.info("encryptRequest algorithm: {}", algorithm);
        EncryptionDecryption service = encryptionDecryption.getOrDefault(algorithm.getType(), null);
        return service.encrypt(plainText, initVector, secretKey, algorithm);
    }

	// if RSA then base64String else plainText
    public String decryptRequest(String cipherText, byte[] initVector, byte[] secretKey, AlgorithmEnum algorithm) throws Exception {
        log.info("decryptRequest algorithm: {}", algorithm);
        EncryptionDecryption service = encryptionDecryption.getOrDefault(algorithm.getType(), null);
        return service.decrypt(cipherText, initVector, secretKey, algorithm);
    }

	public String encryptRequest(EncryptDecryptDtoUtils encryptDecryptDtoUtils) throws Exception {
		log.info("encryptRequest: {}", encryptDecryptDtoUtils);
		EncryptionDecryption service = encryptionDecryption.getOrDefault(encryptDecryptDtoUtils.getAlgorithm().getType(), null);
		return service.encrypt(encryptDecryptDtoUtils);
	}

	public String decryptRequest(EncryptDecryptDtoUtils encryptDecryptDtoUtils) throws Exception {
		log.info("decryptRequest: {}", encryptDecryptDtoUtils);
		EncryptionDecryption service = encryptionDecryption.getOrDefault(encryptDecryptDtoUtils.getAlgorithm().getType(), null);
		return service.decrypt(encryptDecryptDtoUtils);
	}
}
