package com.ybl.ypp.shared.domain.crypto;

import javax.persistence.AttributeConverter;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Component
@Getter @Setter @AllArgsConstructor @Slf4j
public class EncryptionConverter implements AttributeConverter<String, String> {
  private final DataCryptoService cryptoService;

  @Override
  public String convertToDatabaseColumn(String attribute) {
	  if (attribute == null) {
	        return null;
	    }
    return cryptoService.encryptAes(attribute);
  }

  @Override
  public String convertToEntityAttribute(String dbData) {
	  if (dbData == null) {
	        return null;
	    }
    return cryptoService.decryptAes(dbData);
  }
}
