package com.ybl.ypp.shared.util;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import net.logstash.logback.argument.StructuredArgument;

public class ApiAuditLog{

	private static final Logger log = LoggerFactory.getLogger(ApiAuditLog.class);

	public static final String API_PATH = "api_path";
	public static final String API_SOURCE = "api_source";
	public static final String PARTNER_ID = "partner_id";
	public static final String BEFORE_AFTER = "before_after";
	public static final String HTTP_STATUS_CODE = "http_status_code";
	public static final String ERROR_CODE = "errorCode";
	public static final String ERROR_MESSAGE = "errorMessage";
	public static final String REQUEST = "request";
	public static final String RESPONSE = "response";
	public static final String ACTION_NAME = "action_name";
	public static final String PROCESSING_TIME = "processing_time";
	public static final String IN_TIME = "in_time";
	public static final String CHANNEL = "channel";
	public static final String DEVICE_INFO = "device_info";
	public static final String SESSION_ID = "session_id";
	public static final String USER_ID = "user_id";
	public static final String API_VERSION = "version";

	public static void log(HashMap<String, String> auditLogMap) {		
		StructuredArgument [] arg = new StructuredArgument[auditLogMap.size()+1];
		int count = 0;
		for (Map.Entry<String, String> entry : auditLogMap.entrySet()) {
			arg[count++] = keyValue(entry.getKey(), entry.getValue());
		}
		if("AFTER".equals(auditLogMap.get(ApiAuditLog.BEFORE_AFTER)) && null != auditLogMap.get(ApiAuditLog.IN_TIME)) {
			arg[count++]  = keyValue(ApiAuditLog.PROCESSING_TIME, ChronoUnit.MILLIS.between(Instant.parse(auditLogMap.get(ApiAuditLog.IN_TIME)), Instant.now()));
		}
		log.info("API Audit Log {}",arg);
	}
	
	public static void printBeforeAuditLogFor3rdParty(HashMap<String, String> auditLogMap, String apiRequestDto, String uri,  String clientIp, String channel) {
		auditLogMap.put(ApiAuditLog.API_PATH, uri);
		auditLogMap.put(ApiAuditLog.API_SOURCE, clientIp);
		auditLogMap.put(ApiAuditLog.BEFORE_AFTER, "BEFORE");		
		auditLogMap.put(ApiAuditLog.REQUEST, apiRequestDto);
		auditLogMap.put(ApiAuditLog.CHANNEL, channel);
		ApiAuditLog.log(auditLogMap);
	}
	
	public static void printAfterAuditLogFor3rdParty(HashMap<String, String> auditLogMap, String result, String httpStatus) {
		auditLogMap.put(ApiAuditLog.BEFORE_AFTER, "AFTER");
		auditLogMap.put(ApiAuditLog.RESPONSE, result);
		auditLogMap.put(ApiAuditLog.HTTP_STATUS_CODE, httpStatus);
		ApiAuditLog.log(auditLogMap);
	}
}
