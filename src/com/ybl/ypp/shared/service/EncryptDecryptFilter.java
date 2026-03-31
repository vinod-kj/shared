package com.ybl.ypp.shared.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ybl.ypp.shared.dto.ResponseDto;
import com.ybl.ypp.shared.enumeration.AlgorithmEnum;
import com.ybl.ypp.shared.exceptions.ResponseEncryptionException;
import java.util.Base64;
import com.ybl.ypp.shared.util.WebRequestWrapper;
import com.ybl.ypp.shared.util.WebResponseWrapper;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;
import com.ybl.ypp.shared.service.EncryptionDecryptionService;
import static java.nio.charset.StandardCharsets.UTF_8;

@Service
public class EncryptDecryptFilter {

    private final static Logger log = LoggerFactory.getLogger(EncryptDecryptFilter.class);

    @Autowired
    private EncryptionDecryptionService encryptionDecryptionService;

    public void encryptDecryptFilter(
            HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse,
            FilterChain filterChain, String[] webHosts, List<String> encryptionDecryptionApiUrls, String rsaPrivateKey) throws ServletException,
            IOException {
        log.info("requested url : {}",httpServletRequest.getRequestURI());
        ObjectMapper mapper = new ObjectMapper();
        String hostName = Optional.ofNullable(httpServletRequest.getHeader("x-forwarded-host")).filter(host -> StringUtils.isNotBlank(host)).orElse(httpServletRequest.getHeader("Host"));
        String acceptedContent = httpServletRequest.getHeader("Accept");
        String contentType = httpServletRequest.getHeader("content-type");
        log.info("acceptedContent {}, contentType: {}, HostName: {}, webHosts : {}, {}", acceptedContent, contentType, hostName, webHosts, Arrays.asList(webHosts).contains(hostName));
        if (!StringUtils.isEmpty(hostName) && Arrays.asList(webHosts).contains(hostName)) {
            try {
                if((StringUtils.isNotBlank(contentType) && StringUtils.contains(acceptedContent, "application/csv")) || (StringUtils.isNotBlank(contentType) && contentType.startsWith(MediaType.MULTIPART_FORM_DATA_VALUE))) {
                    log.info("acceptedContent is application/csv or Multipart request received");
                    filterChain.doFilter(httpServletRequest, httpServletResponse);
                    return;
                }else {
                    WebResponseWrapper responseWrapper = new WebResponseWrapper(httpServletResponse);
                    String key = httpServletRequest.getHeader("key");
                    String iv = httpServletRequest.getHeader("iv");
                    if (StringUtils.isEmpty(key) || StringUtils.isEmpty(iv)) {
                        log.info("Invalid request missing header key: {} or iv: {}", key, iv);
                        httpServletResponse.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                        httpServletResponse.getWriter().write("Invalid request missing header key or iv");
                        return;
                    }
                    WebRequestWrapper requestWrapper = new WebRequestWrapper(httpServletRequest, rsaPrivateKey);
                    filterChain.doFilter(requestWrapper, responseWrapper);
                    String responseContentType = responseWrapper.getHeader("content-type");
                    if(StringUtils.contains(responseContentType, "application/octet-stream")) {
                        log.info("response content-type: {}",responseContentType);
                        byte[] encryptedResponseDataBytes = responseWrapper.getResponseBodyAsBytes();
                        httpServletResponse.setContentLength(encryptedResponseDataBytes.length);
                        try (OutputStream outputStream = httpServletResponse.getOutputStream()) {
                            outputStream.write(encryptedResponseDataBytes);
                        }
                        return;
                    }
                    String responseData = responseWrapper.getResponseData();
                    String encryptedResponse = "";
                    try {
                        byte[] privateKeyBytes = Base64.getDecoder().decode(rsaPrivateKey.getBytes(UTF_8));
                        String decryptedIv = encryptionDecryptionService.decryptRequest(iv,null, privateKeyBytes, AlgorithmEnum.RSA_ECB_ALGORITHM);
                        String decryptedAesKey = encryptionDecryptionService.decryptRequest(key,null, privateKeyBytes, AlgorithmEnum.RSA_ECB_ALGORITHM);
                        log.info("decryption successfully!");
                        String encryptedIv = encryptionDecryptionService.encryptRequest(decryptedIv, null, privateKeyBytes, AlgorithmEnum.RSA_ECB_ALGORITHM);
                        String encryptedAesKey = encryptionDecryptionService.encryptRequest(decryptedAesKey, null, privateKeyBytes, AlgorithmEnum.RSA_ECB_ALGORITHM);
                        httpServletResponse.setHeader("iv", encryptedIv);
                        httpServletResponse.setHeader("key",encryptedAesKey);
                        getAllHeaders(httpServletResponse);
                        encryptedResponse = encryptionDecryptionService.encryptRequest(responseData, decryptedIv.getBytes(UTF_8), decryptedAesKey.getBytes(UTF_8), AlgorithmEnum.AES_GCM_ALGORITHM);
                    } catch (Exception ex) {
                        log.error("Exception while encrypting response: {} ", ex.getMessage(),ex);
                        httpServletResponse.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                        httpServletResponse.getWriter().write("Exception while encrypting response");
                        throw new ResponseEncryptionException(ex.getMessage());
                    }
                    String dtoString = mapper.writeValueAsString(new ResponseDto(encryptedResponse)); // Serialize the DTO to a JSON string
                    byte[] encryptedResponseDataBytes = dtoString.getBytes();
                    httpServletResponse.setContentLength(encryptedResponseDataBytes.length);
                    //mapper.writeValue(httpServletResponse.getWriter(), dto);
                    log.debug("encryptedResponse ------ : {}", encryptedResponse);
                    try (OutputStream outputStream = httpServletResponse.getOutputStream()) {
                        outputStream.write(encryptedResponseDataBytes);
                    }
                }
            }catch(Exception ex) {
                log.error("Exception in ResponseEncryptionFilter {}",ex.getMessage(),ex);
            }
        } else {
            log.info("x-forwarded-host header not present in web host list httpServletRequest");
            filterChain.doFilter(httpServletRequest, httpServletResponse);
        }
    }

    public static void getAllHeaders(HttpServletResponse response) {
        String headerString = "";
        Collection<String> headerNames = response.getHeaderNames();
        for (String headerName : headerNames) {
            for (String headerValue : response.getHeaders(headerName)) {
                headerString += headerName + ": " + headerValue +", ";
            }
        }
        log.info("getAllHeaders: {}", headerString);
    }
}
