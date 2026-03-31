package com.ybl.ypp.shared.util;

import com.ybl.ypp.shared.constants.Constants;
import com.ybl.ypp.shared.enumeration.AlgorithmEnum;
import com.ybl.ypp.shared.enumeration.KeyTypeEnum;

import java.util.Optional;

public final class EncryptDecryptDtoUtils {
	private Boolean isPlainText;
	private String textContent; // if isPlainText is true then plainTextContent else base64TextContent
	private byte[] initVector;
	private byte[] secretKey;
	private AlgorithmEnum algorithm;
	private Optional<KeyTypeEnum> keyType;
	private Optional<String> version;

	// for V1(AES_CBC) and V2(AES_GCM)
	public EncryptDecryptDtoUtils(Boolean isPlainText, String textContent, byte[] initVector, byte[] secretKey, Optional<String> version) {
		this.isPlainText = isPlainText;
		this.textContent = textContent;
        this.initVector = initVector;
		this.secretKey = secretKey;
        this.version = version;
        if(version.isPresent() && Constants.V2.equalsIgnoreCase(version.get())) {
            this.algorithm = AlgorithmEnum.AES_GCM_ALGORITHM;
        }else {
            this.algorithm = AlgorithmEnum.AES_CBC_ALGORITHM;
        }
	}

    // for RSA
    public EncryptDecryptDtoUtils(Boolean isPlainText, String textContent, byte[] secretKey, Optional<KeyTypeEnum> keyType) {
        this.isPlainText = isPlainText;
        this.textContent = textContent;
        this.secretKey = secretKey;
        this.algorithm = AlgorithmEnum.RSA_ECB_ALGORITHM;
		if(keyType.isPresent()){
			this.keyType = keyType;
		}else{
			this.keyType = Optional.ofNullable(KeyTypeEnum.PRIVATE);
		}
    }

	public Boolean isPlainText() {
		return isPlainText;
	}

	public String getTextContent() {
		return textContent;
	}

	public byte[] getInitVector() {
		return initVector;
	}

	public byte[] getSecretKey() {
		return secretKey;
	}

	public AlgorithmEnum getAlgorithm() {
		return algorithm;
	}

	public Optional<KeyTypeEnum> getKeyType() {
		return keyType;
	}

	public Optional<String> getVersion() {
		return version;
	}

	@Override
	public String toString() {
		return "EncryptDecryptDtoUtils{" + "isPlainText=" + isPlainText + ", textContent='" + textContent + '\''
				+ ", algorithm=" + algorithm + ", keyType=" + keyType + ", version=" + version + '}';
	}
}
