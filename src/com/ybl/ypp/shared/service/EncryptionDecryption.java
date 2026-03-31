package com.ybl.ypp.shared.service;

import com.ybl.ypp.shared.enumeration.AlgorithmEnum;
import com.ybl.ypp.shared.enumeration.KeyTypeEnum;
import com.ybl.ypp.shared.util.EncryptDecryptDtoUtils;
import java.util.Optional;

public interface EncryptionDecryption {
    public String encrypt(String plainText, byte[] initVector, byte[] secretKey, AlgorithmEnum algorithm) throws Exception;
    public String decrypt(String cipherText, byte[] initVector, byte[] secretKey, AlgorithmEnum algorithm) throws Exception;

	public String encrypt(EncryptDecryptDtoUtils encryptDecryptDtoUtils) throws Exception;
	public String decrypt(EncryptDecryptDtoUtils encryptDecryptDtoUtils) throws Exception;
}
