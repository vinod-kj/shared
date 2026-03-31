package com.ybl.ypp.shared.domain.crypto;

import static java.nio.charset.StandardCharsets.UTF_8;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Base64;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor @Slf4j
public class DataCryptoService {
  private static final String ENCRYPT_MODE = "ENCRYPT_MODE";
  private static final String DECRYPT_MODE = "DECRYPT_MODE";

  private final CachedAESKeyProvider keyProvider;

  public String encryptAes(String input) {
    try {
      Cipher cipher = getCipher(ENCRYPT_MODE);
      byte[] bytes = cipher.doFinal(input.getBytes(UTF_8));
      return Base64.encodeBase64String(bytes);
    } catch (Exception e) {
      throw new YPPCryptographyException(e.getMessage(), e);
    }
  }

  public String decryptAes(String input) {
    try {
      Cipher cipher = getCipher(DECRYPT_MODE);
      byte[] inbytes = Base64.decodeBase64(input);
      byte[] bytes = cipher.doFinal(inbytes);
      return new String(bytes, UTF_8);
    } catch (Exception e) {
      throw new YPPCryptographyException(e.getMessage(), e);
    }
  }

  private Cipher getCipher(String mode) {
    try {
      byte[] secretKey = Base64.decodeBase64(keyProvider.getAesKey());
      byte[] initVector = Base64.decodeBase64(keyProvider.getInitVector());
      SecretKey sKeySpec = new SecretKeySpec(secretKey, 0, secretKey.length, "AES");


      Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
      GCMParameterSpec gcmParamSpec = new GCMParameterSpec(128, initVector);
      switch (mode) {
        case ENCRYPT_MODE:
          cipher.init(Cipher.ENCRYPT_MODE, sKeySpec, gcmParamSpec);
          break;
        case DECRYPT_MODE:
          cipher.init(Cipher.DECRYPT_MODE, sKeySpec, gcmParamSpec);
          break;
      }

      return cipher;
    } catch (Exception e) {
      throw new YPPCryptographyException(e.getMessage(), e);
    }
  }

  public static String decryptRsa(String base64String, String rsaPrivateKey) {
    try {
      Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1PADDING");
      PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(Base64.decodeBase64(rsaPrivateKey));
      KeyFactory keyFactory = KeyFactory.getInstance("RSA");
      PrivateKey privateKey = keyFactory.generatePrivate(keySpec);
      cipher.init(Cipher.DECRYPT_MODE, privateKey);
      byte[] bytes = cipher.doFinal(Base64.decodeBase64(base64String));
      return Base64.encodeBase64String(bytes);
    } catch (Exception e) {
      throw new YPPCryptographyException(e.getMessage(), e);
    }
  }
}
