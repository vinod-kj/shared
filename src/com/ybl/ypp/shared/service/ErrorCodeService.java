package com.ybl.ypp.shared.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ybl.ypp.shared.constants.Constants;
import com.ybl.ypp.shared.dto.ErrorCode;
import com.ybl.ypp.shared.dto.ErrorCodeMessageMasterDTO;
import com.ybl.ypp.shared.repository.YppErrorRepository;
import shared.enumeration.ErrorTypeEnum;

@Service
public class ErrorCodeService {
	private final static Logger log = LoggerFactory.getLogger(ErrorCodeService.class);

	private static YppErrorRepository yppErrorRepository;
	
	@Autowired
	public ErrorCodeService(YppErrorRepository yppErrorRepository) {
		ErrorCodeService.yppErrorRepository = yppErrorRepository;   }

	public static Map<String, String> getMappedErrorCodeAndMessage(ErrorCode errorCode){
		log.info("inside getMapperErrorCodeAndMessage : {}", errorCode);
		Map<String, String> errorMap;
		if(errorCode.getCoreApiId().equals(Constants.YPP_API_ERROR_CODE)) {
			errorMap = getErrorMessageWithNoCoreApiId(errorCode.getWrapperId(), errorCode.getCoreApiId(), errorCode.getYppErrorCode());
		} else {
			errorMap = getErrorMessageWithCoreApiId(errorCode.getWrapperId(), errorCode.getCoreApiId(), errorCode.getCoreApiErrorCode());
		}
		return errorMap;
	}

	private static Map<String, String> getErrorMessageWithCoreApiId(String wrapperId, String coreApiId, String coreApiErrorCode) {
		log.info("getErrorMessageWithCoreApiId - Entering Downstream getErrorCodeAndMessage(), wrapperId: {}, coreApiId: {}, yppErrorCode: {}"
				,wrapperId, coreApiId, coreApiErrorCode);
		Map<String, String> errorMap = new HashMap<>();
		errorMap = getErrorCodeAndMessage(wrapperId, coreApiId, coreApiErrorCode, errorMap);
		log.info("getErrorMessageWithNoCoreApiId - Leaving Downstream getErrorCodeAndMessage()");
		return errorMap;
	}

	private static Map<String, String> getErrorMessageWithNoCoreApiId(String wrapperId, String coreApiId, String yppErrorCode) {
		log.info("getErrorMessageWithNoCoreApiId - Entering Internal getErrorCodeAndMessage(), wrapperId: {}, coreApiId: {}, yppErrorCode: {}"
				,wrapperId, coreApiId, yppErrorCode);
		Map<String, String> errorMap = new HashMap<>();
		errorMap = getErrorCodeAndMessage(wrapperId, coreApiId, yppErrorCode, errorMap);
		log.info("getErrorMessageWithNoCoreApiId - Leaving Internal getErrorCodeAndMessage()");
		return errorMap;
	}

	private static Map<String, String> getErrorCodeAndMessage(String wrapperId, String coreApiId, String coreApiErrorCode, Map<String, String> errorMap) {
		Optional<ErrorCodeMessageMasterDTO>  errorMasterOpt = yppErrorRepository.findByKey(wrapperId, coreApiId, coreApiErrorCode);
		log.info("Inside getErrorCodeAndMessage and ErrorCodeMessageMasterDTO is: {}", errorMasterOpt);
		if(errorMasterOpt.isPresent()) {
			errorMap.put(Constants.YPP_ERROR_CODE, errorMasterOpt.get().getYppErrorCode());
			errorMap.put(Constants.YPP_ERROR_MESSAGE, errorMasterOpt.get().getYppErrorMessage());
			errorMap.put(Constants.YPP_ERROR_TYPE, errorMasterOpt.get().getErrorType().toString());
		} else {
			errorMap.put(Constants.YPP_ERROR_CODE, Constants.YPP404);
			errorMap.put(Constants.YPP_ERROR_MESSAGE, Constants.SOMETHING_WENT_WRONG);
			errorMap.put(Constants.YPP_ERROR_TYPE, ErrorTypeEnum.FUNCTIONAL.toString());
		}
		return errorMap;
	}

}
