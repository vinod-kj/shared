package com.ybl.ypp.shared.service.sms;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ybl.ypp.shared.enumeration.ApiAuditLogChannel;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.HttpClients;
import org.springframework.http.MediaType;
import org.apache.http.client.ResponseHandler;
import java.nio.charset.Charset;
import java.util.Timer;
import java.util.TimerTask;
import java.net.URLEncoder;
import org.apache.http.util.EntityUtils;
import java.io.IOException;
import com.ybl.ypp.shared.service.DataMaskingUtils;
import com.ybl.ypp.shared.util.ApiAuditLog;
import com.ybl.ypp.shared.util.RandomUtil;

import java.util.Optional;
import java.time.Instant;
import java.util.HashMap;
import org.springframework.web.context.request.RequestContextHolder;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.Duration;

@Service
public abstract class AbstractCommonKarixMessageService {

	private final String authorizationToken;

    private final String baseUrl;

    private final String apiVersion;

    private final String fromAddress;

    private static final Logger log = LoggerFactory.getLogger(AbstractCommonKarixMessageService.class);

    private static final String COUNTRY_CODE = "91";
    private static final String MANDATORY_SMS_QUERY = "?ver=%s&key=%s&send=%s&dest=%s&text=%s&country_cd=" + COUNTRY_CODE;
    private static final String SMS_RETRY_LIMIT_PARAMETER = "SMS_RETRY_LIMIT";
    private static final int DEFAULT_TIMEOUT_SECS = 15;

    @Deprecated
    public abstract String getParameterValueByName(String parameterName);
    
    public AbstractCommonKarixMessageService(String authorizationToken, String baseUrl, String apiVersion, String fromAddress) {
    	this.authorizationToken = authorizationToken;
    	this.baseUrl = baseUrl;
    	this.apiVersion =apiVersion;
    	this.fromAddress = fromAddress;
    }

   
    @Deprecated
    public final SharedSMSMessageResponse sendSmsMessage(SharedSMSMessageRequest smsMessageRequest) throws SharedSMSRequestNotValidException {
    	if (!isSmsRequestValid(smsMessageRequest)) {
    		throw new SharedSMSRequestNotValidException("SMS request is not valid");
    	}
    	log.info("Sending sms message to destination mobileNumber : {}", smsMessageRequest.getPhoneNumber());
    	//int retryCountLimit = smsRetryCount == 0  ? 1 : smsRetryCount;
        int retryCountLimit = 0;
    	try {
    		 retryCountLimit = Integer.parseInt(getParameterValueByName(SMS_RETRY_LIMIT_PARAMETER));
    	}catch(Exception e) {
    		 retryCountLimit = 4;
    	}
    	return doSendSmsMessage	(smsMessageRequest, DEFAULT_TIMEOUT_SECS, retryCountLimit); 
    }
    
    public final SharedSMSMessageResponse sendSmsMessage(SharedSMSMessageRequest smsMessageRequest , int timeout ,int smsRetryCount) throws SharedSMSRequestNotValidException {
    	return doSendSmsMessage	(smsMessageRequest, timeout, smsRetryCount);    
    }

    private SharedSMSMessageResponse doSendSmsMessage(SharedSMSMessageRequest smsMessageRequest , int timeout ,int smsRetryCount) throws SharedSMSRequestNotValidException  {
    	if (!isSmsRequestValid(smsMessageRequest)) {
    		throw new SharedSMSRequestNotValidException("SMS request is not valid");
    	}
    	log.info("Sending sms message to destination mobileNumber : {}", smsMessageRequest.getPhoneNumber());
    	int retryCountLimit = smsRetryCount == 0  ? 1 : smsRetryCount;
    	SharedSMSMessageResponse smsMessageResponse = new SharedSMSMessageResponse();
    	callSmsQueryApi(smsMessageRequest, smsMessageResponse, retryCountLimit, timeout);
    	smsMessageResponse.setRetryCount(retryCountLimit - smsMessageResponse.getRetryCount());

    	return smsMessageResponse;

    }

    private void callSmsQueryApi(SharedSMSMessageRequest smsMessageRequest, SharedSMSMessageResponse smsMessageResponse,
                                 int retryCountLimit , int timeout) {
    	String excptionMessage = null;
    	int finalTimeout = timeout == 0 ? DEFAULT_TIMEOUT_SECS : timeout;
    	HashMap<String, String> auditLogMap = new HashMap<>();
		auditLogMap.put(ApiAuditLog.IN_TIME, Instant.now().toString());
    	try {
    		smsMessageResponse.setRetryCount(retryCountLimit);
    		String url = prepareSmsMessageQueryUrl(smsMessageRequest);

    		HttpPost httpPost = new HttpPost(url);
    		setupHeaders(httpPost);

    		RequestConfig config = RequestConfig.custom().setConnectTimeout(finalTimeout * 1000).setConnectionRequestTimeout(finalTimeout * 1000).setSocketTimeout(finalTimeout * 1000).build();
    		CloseableHttpClient client = HttpClients.custom().setDefaultRequestConfig(config).build();
    		String clientIp = null;
    		if (null != RequestContextHolder.getRequestAttributes()) {
    			HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
    			if (null != request) {
    				clientIp = RandomUtil.getClientIp(request);
    			}
    		}
    		// printBeforeAudit 
    		ApiAuditLog.printBeforeAuditLogFor3rdParty(auditLogMap, null, url, clientIp, ApiAuditLogChannel.THIRD_PARTY.name());
    		ResponseHandler<String> responseHandler = response -> {
    			int status = response.getStatusLine().getStatusCode();
    			if (status >= 200 && status < 300) {
    				org.apache.http.HttpEntity responseEntity = response.getEntity();
    				return responseEntity != null ? EntityUtils.toString(responseEntity) : null;
    			} else {
    				log.info("Entity {}", EntityUtils.toString(response.getEntity()));
    				// printAfterAudit
    				ApiAuditLog.printAfterAuditLogFor3rdParty(auditLogMap, null, String.valueOf(status));    
    				throw new ClientProtocolException("Unexpected response status:{}" + status);
    			}
    		};
    		TimerTask timerTask = new TimerTask() {

    			@Override
    			public void run() {
    				httpPost.abort();
    			}
    		};
    		new Timer().schedule(timerTask, ((finalTimeout+1) * 1000));

    		log.info("SMS Request Call");
    		String response = client.execute(httpPost, responseHandler);

    		smsMessageResponse = parseMessageResponse(response, smsMessageResponse);
    		// printAfterAudit
    		ApiAuditLog.printAfterAuditLogFor3rdParty(auditLogMap, response, String.valueOf(HttpStatus.OK.value()));
    		log.info("SMS Query API called and SMS Response is: {}", smsMessageResponse);
    	} catch (IOException e) {
    		log.error("Error in sending message: {}", e.toString());
    		ApiAuditLog.printAfterAuditLogFor3rdParty(auditLogMap, e.toString(), null);
    		excptionMessage = e.getMessage();
    		smsMessageResponse.setResponseMessage(excptionMessage);
    		smsMessageResponse.setStatusInfo("EXCEPTION");
    		if (retryCountLimit > 0) {
    			callSmsQueryApi(smsMessageRequest, smsMessageResponse, retryCountLimit - 1, finalTimeout);
    		}
    	}
    }

    private SharedSMSMessageResponse parseMessageResponse(String body, SharedSMSMessageResponse smsMessageResponse) {
        smsMessageResponse.setResponseMessage(body);
        smsMessageResponse.setMessageId(body.substring(body.indexOf("ID="), body.lastIndexOf(" & St")).replaceFirst("ID=", ""));
        smsMessageResponse.setStatusCode(Integer.parseInt(body.substring(body.indexOf("Statuscode="), body.lastIndexOf(" & In"))
            .replaceFirst("Statuscode=", "")));
        smsMessageResponse.setStatusInfo(body.substring(body.indexOf("Info="), body.lastIndexOf(" &")).replaceFirst("Info=", ""));
        return smsMessageResponse;
    }

    private boolean isSmsRequestValid(SharedSMSMessageRequest smsMessageRequest) {
        return smsMessageRequest != null && smsMessageRequest.getPhoneNumber()!= null
            && !smsMessageRequest.getPhoneNumber().isEmpty()
            && smsMessageRequest.getText() != null
            && !smsMessageRequest.getText().isEmpty();
    }

    private String prepareSmsMessageQueryUrl(SharedSMSMessageRequest smsMessageRequest) {
   	 return baseUrl + String.format(MANDATORY_SMS_QUERY,
   	            urlEncode(apiVersion),
   	            urlEncode(authorizationToken),
   	            urlEncode(fromAddress),
   	            urlEncode(smsMessageRequest.getPhoneNumber()),
   	            urlEncode(smsMessageRequest.getText()));
   	    }

    private String urlEncode(String param) {
    	log.info("param passed: {}", param);
    	return URLEncoder.encode(Optional.ofNullable(param).orElse(""), Charset.forName("UTF-8"));
    }

    private HttpHeaders getHeader() {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
        httpHeaders.set("Authorization", authorizationToken);
        return httpHeaders;
    }
    
   private void setupHeaders(HttpRequestBase request) {
        request.setHeader("Content-type", MediaType.APPLICATION_JSON_VALUE);
        request.setHeader("Authorization", authorizationToken);
    }
}
