package com.ybl.ypp.shared.util;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.servlet.ReadListener;
import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ybl.ypp.shared.exceptions.RequestDecryptionException;
import com.ybl.ypp.shared.util.CommonEncryptionDecryptionUtil;


public class WebRequestWrapper extends HttpServletRequestWrapper {

	private final Logger log = LoggerFactory.getLogger(WebRequestWrapper.class);

	private final String rsaPrivateKey;

	private final String body;
	
	@Value("${response.encryption.enabled.api}")
	private boolean isApiResponseEncryptionEnabled;

	public WebRequestWrapper(HttpServletRequest request, String rsaPrivateKey) throws Exception {
		super(request);
		StringBuilder stringBuilder = new StringBuilder();
		BufferedReader bufferedReader = null;
		try {
			InputStream inputStream = request.getInputStream();
			if (inputStream != null) {
				bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
				char[] charBuffer = new char[128];
				int bytesRead = -1;
				while ((bytesRead = bufferedReader.read(charBuffer)) > 0) {
					stringBuilder.append(charBuffer, 0, bytesRead);
				}
			} else {
				stringBuilder.append("");
			}
		} catch (IOException ex) {
			throw ex;
		}
		String encryptData = stringBuilder.toString();
		this.rsaPrivateKey = rsaPrivateKey;
		try {
			body = decryptRequestBody(encryptData,request);
		} catch (Exception e) {
			log.error("Exception: {}",e.getMessage(), e);
			throw new RequestDecryptionException(e.getMessage());
		} finally {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException ex) {
                    throw ex;
                }
            }
        }
	}

	private String decryptRequestBody(String encryptedData, HttpServletRequest request) throws JsonParseException, JsonMappingException, IOException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeySpecException {
		String decryptedData = "";
		String key = request.getHeader("key");
		String iv = request.getHeader("iv");
		if (!StringUtils.isBlank(encryptedData)) {
			log.info("if encryted data is not blank");
			ObjectMapper om = new ObjectMapper();
			JsonNode data = om.readValue(encryptedData, JsonNode.class);
			JsonNode encryptedDataNode = data.get("body");
			try {
				byte[] aesKey = CommonEncryptionDecryptionUtil.decrypt(key,rsaPrivateKey);
				byte[] decryptIv = CommonEncryptionDecryptionUtil.decrypt(iv,rsaPrivateKey);
				decryptedData = CommonEncryptionDecryptionUtil.aesGcmDecrypt(encryptedDataNode.asText(), decryptIv, aesKey);
			} catch (Exception e) {
				log.error("Exception while decrypting request {}", e.getMessage(), e);
			}
		}
		log.info("Decrypted Body {}", decryptedData);
		return decryptedData;
	}
	
	@Override
	public ServletInputStream getInputStream() throws IOException {
		final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(body.getBytes());
		ServletInputStream servletInputStream = new ServletInputStream() {
			public int read() throws IOException {
				return byteArrayInputStream.read();
			}

			public boolean isFinished() {
				// TODO Auto-generated method stub
				return false;
			}

			public boolean isReady() {
				// TODO Auto-generated method stub
				return false;
			}

			public void setReadListener() {
				// TODO Auto-generated method stub
			}

			@Override
			public void setReadListener(ReadListener readListener) {
				// TODO Auto-generated method stub

			}
		};
		return servletInputStream;
	}

	@Override
	public BufferedReader getReader() throws IOException {
		return new BufferedReader(new InputStreamReader(this.getInputStream()));
	}

	public String getBody() {
		return this.body;
	}
}
