package com.ybl.ypp.shared.domain.crypto;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.ybl.ypp.config.SecretManagerClient;

@Component
@Slf4j @AllArgsConstructor
public class CachedAESKeyProvider {
  private final CachedRSAKeyProvider rsaKeyProvider;
  private final SecretManagerClient secretManagerClient;

  @Cacheable(value = "dataEncryptionKey", key = "'ypp.data.encryption.aes.key'")
  public String getAesKey() {
      // String encryptedAesKey = secretManagerClient.getValue("ypp.data.encryption.aes.key");
	 String encryptedAesKey = "SNVwY61HSbi7mTUCd9qekZ3vQT5sv0Hz+kaN1hCSXQA4o8ZW7hxDRmwxVd57V3n8jXrNGZ5KNg+LURRO8hZT5YTdo1RZSLp4RtBKHb/5id3EEvNsoqJBIa1W2rt5KReE4h60pftyTYErs1ju2sbDXq/A9OWUidEjaxp04WusIwPUno7u8lg9yptU0ILNym8DGMCxND24Cg5/UOQAzFSm3Sh7c8CYf0lxuhtNoEiUgvcK+m5RQNHwMt8aTWZEgoVFMQjpIjF/4h769Lkq8M+Om8Url2tFmcuKbgiKRChfYBTUVSOVWwwQThih5Bhjzy5bgw8i9gpiJeQSDiuxVwo+Lg==";
    String aesKey = DataCryptoService.decryptRsa(encryptedAesKey, rsaKeyProvider.getRsaPrivateKey());
    return aesKey;
  }

  @Cacheable(value = "initVector", key = "'ypp.data.encryption.aes.iv'")
  public String getInitVector() {
    // String encryptedIv = secretManagerClient.getValue("ypp.data.encryption.aes.iv");
    String encryptedIv = "s4+ZMWQZnqLNEYKnRUKpFbXaK0qwy2q47eV8tL9y0snLFfi/NsbKEOJlxzavYQUO548ZUx32Nclzrf6K0bQs0R5Ukny3PCx2Zqa/y83URHMeekkuMcHte9iJue9U6YBIVsm0sde0zXZal0+wxMclEzjnmu3Ato6Lc8ZPKZTfWaL2N/EH05NYZf3ZW3JN7dbF4f+/LDlr/NLrjUDt4bx5r2sF0q1F6hZy67r1mXgHCU4yjwfYGw5cQP1SjJX03SZrg08JwOh8bdWof2t6qr7soqZl9l2ccuJvMOQmTnMJZucXOp+08Dh7UkEL0UADKXxwAgQpAiMA9FHtQQTqcvcjhA==";
    return DataCryptoService.decryptRsa(encryptedIv, rsaKeyProvider.getRsaPrivateKey());
  }
}
