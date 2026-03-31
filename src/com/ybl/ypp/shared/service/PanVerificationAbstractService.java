package com.ybl.ypp.shared.service;
import java.util.Arrays;

import com.ybl.ypp.repository.CommonDummyApiResponseRepository;
import com.ybl.ypp.repository.CommonPanVerificationDetailsRepository;
import com.ybl.ypp.repository.CommonParameterManagementRepository;
import com.ybl.ypp.shared.domain.CommonDummyApiResponse;
import com.ybl.ypp.shared.domain.CommonPanVerificationDetails;
import com.ybl.ypp.shared.dto.NsdlPanVerificationResponseDTO;
import com.ybl.ypp.shared.dto.PanCardCommonResponseDTO;
import com.ybl.ypp.shared.dto.PanCardDataDto;
import com.ybl.ypp.shared.dto.NsdlPanVerificationRequestInputDataDTO;
import com.ybl.ypp.shared.dto.NsdlPanVerificationRequestDTO;

import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ybl.ypp.shared.domain.CommonPanVerificationDetails;
import com.ybl.ypp.shared.enumeration.ApiNameEnum;
import com.ybl.ypp.shared.enumeration.KycOwnerType;
import com.ybl.ypp.shared.enumeration.ParameterManagementEnum;
import com.ybl.ypp.shared.enumeration.SalutationEnum;
import com.ybl.ypp.shared.exceptions.ExceptionController;

@Service
public abstract class PanVerificationAbstractService {

	private final Logger log = LoggerFactory.getLogger(PanVerificationAbstractService.class);

    private final CommonDummyApiResponseRepository dummyApiResponseRepository;
    
    private final CommonParameterManagementRepository parameterManagementRepository;
    
    private final CommonPanVerificationDetailsRepository panVerificationDetailsRepository;
    
//    @Autowired
//    private  CommonCounterService commonCounterService;
    
	public abstract String panPostWithDataPower(final String requestBodyJson, String type) throws Exception;
	
	@Autowired
	private Environment env;

    public PanVerificationAbstractService(CommonPanVerificationDetailsRepository panVerificationDetailsRepository, CommonDummyApiResponseRepository dummyApiResponseRepository, CommonParameterManagementRepository parameterManagementRepository) {
		this.dummyApiResponseRepository = dummyApiResponseRepository;
		this.panVerificationDetailsRepository = panVerificationDetailsRepository;
		this.parameterManagementRepository = parameterManagementRepository;
    }

    public com.ybl.ypp.shared.dto.PanCardCommonResponseDTO panVerification(String pan, String nameToVerify, KycOwnerType ownerType, Long ownerId, String dob) throws Exception {
    	return panVerification(pan, nameToVerify, ownerType, ownerId, dob, null);
    }
    public com.ybl.ypp.shared.dto.PanCardCommonResponseDTO panVerification(String pan, String nameToVerify, KycOwnerType ownerType, Long ownerId, String dob, SalutationEnum salutation) throws Exception {
    	
		String defaultEdpPanApiValueParameter = parameterManagementRepository.findByName(ParameterManagementEnum.DEFAULT_EDP_PAN_API.name()).getValue();
		log.info("Value of the parameter for the pan verification is {}",defaultEdpPanApiValueParameter);
		Boolean isPanVerification = defaultEdpPanApiValueParameter.equals("PANVERIFICATION") ? Boolean.TRUE : Boolean.FALSE;
		CommonPanVerificationDetails panVerificationDetails = createPanVerification(pan, isPanVerification, nameToVerify, ownerType, ownerId, dob, defaultEdpPanApiValueParameter, salutation);
		if(isPanVerification) {
			return panVerification(panVerificationDetails); // New API
		} else {
			return panService(panVerificationDetails);
		}
	}
    
    
	private PanCardCommonResponseDTO panVerification(CommonPanVerificationDetails commonPanVerificationDetails) throws Exception {
		log.info("Inside Pan verification process");
		String panCardData = null;
		String pan = commonPanVerificationDetails.getPanNo();
		PanCardCommonResponseDTO response = new PanCardCommonResponseDTO();
		try {
			if (Arrays.asList(env.getActiveProfiles()).contains("prod")) {
				panCardData = callPanVerificationApi(commonPanVerificationDetails); // Call to NSDL api
			} else {
				panCardData = dummyApiResponseRepository.findByKeyAndApiNameAndValue("PAN_VERIFICATION", ApiNameEnum.NSDL, pan)
						.orElse(new CommonDummyApiResponse()).getApiResponse();
				if (StringUtils.isBlank(panCardData))
					panCardData = callPanVerificationApi(commonPanVerificationDetails); // Call to NSDL api
			}
		}catch(Exception  e) {
			log.error("Something went wrong while calling Pan verification APi {} {}",e.getMessage(),e);
			response.setStatus("TIMEOUT");
			return response;
		}
		log.info("panCardData {}", panCardData);

		commonPanVerificationDetails.panData(panCardData);
		panVerificationDetailsRepository.save(commonPanVerificationDetails);
		response.setPanVerificationDetails(commonPanVerificationDetails);
		
		log.info("CommonPanVerification has been saved with {}", commonPanVerificationDetails.getId());

		
		NsdlPanVerificationResponseDTO panVerificationResponse = new ObjectMapper().readValue(panCardData, NsdlPanVerificationResponseDTO.class);
		log.info("panVerificationResponse {}", panVerificationResponse);

		if(null == panVerificationResponse || null == panVerificationResponse.getOutputData() || 1 != panVerificationResponse.getOutputData().size()) {
			log.info("Timeout in pan verification process {}", panCardData);
			response.setStatus("TIMEOUT");
			return response;
		}
		if ("1".equals(panVerificationResponse.getResponseCode()) && "E".equals(panVerificationResponse.getOutputData().get(0).getPanStatus())) { 
			if ("Y".equals(panVerificationResponse.getOutputData().get(0).getName())) {
		 		response.setStatusNamesAndPanVerificationDetails("SUCCESS", commonPanVerificationDetails.getFirstName(), commonPanVerificationDetails.getLastName(), commonPanVerificationDetails.getPanDisplayName(), commonPanVerificationDetails);
		 		response.setNameMatchingRequired(false);
			} else {
				log.info("Failure in name mismatch in pan verification {}", panCardData);
				response.setStatus("FAILURE_NAME_MISATCH");
			}
		} else if (!"1".equals(panVerificationResponse.getResponseCode()) || !"E".equals(panVerificationResponse.getOutputData().get(0).getPanStatus())) {
			log.info("Failure in Pan verification process {}", panCardData);
			response.setStatus("FAILURE");
		} else {
			log.info("Timeout in pan verification process {}", panCardData);
			response.setStatus("TIMEOUT");
			return response;
		}
		return response;
	}

	private PanCardCommonResponseDTO panService(CommonPanVerificationDetails panVerificationDetails) throws Exception {
		log.info("Inside panService");
		String panCardData = null;
		String pan = panVerificationDetails.getPanNo();
		PanCardCommonResponseDTO response = new PanCardCommonResponseDTO ();
		try {
			if (Arrays.asList(env.getActiveProfiles()).contains("prod")) {
				panCardData = callPanServiceApi(pan); // Call to NSDL api
			} else {
				panCardData = dummyApiResponseRepository.findByKeyAndApiNameAndValue("Pan", ApiNameEnum.NSDL, pan)
						.orElse(new CommonDummyApiResponse()).getApiResponse();
				if (StringUtils.isBlank(panCardData))
					panCardData = callPanServiceApi(pan); // Call to NSDL api
			}
		}catch(Exception e) {
			log.error("Something went wrong while calling Pan verification APi {} {}",e.getMessage(),e);
			response.setStatus("TIMEOUT");
			return response;
		}
		panVerificationDetails.panData(panCardData);
		panVerificationDetailsRepository.save(panVerificationDetails);
		response.setPanVerificationDetails(panVerificationDetails);
		JSONObject responseJson = new JSONObject(panCardData);
		PanCardDataDto panCardDataDto = new ObjectMapper().readValue(responseJson.getJSONObject("PANRes").toString(), PanCardDataDto.class);
		if(null != panCardDataDto) {
			panVerificationDetails.firstName(panCardDataDto.getFirstname())
					.lastName(panCardDataDto.getLastname()).middleName(panCardDataDto.getMiddlename())
					.issueDate(panCardDataDto.getIssueDate()).panDisplayName(panCardDataDto.getNameOnCard());
			panVerificationDetailsRepository.save(panVerificationDetails);
			if(panCardDataDto.getErrorCode().equals("00") && "E".equals(panCardDataDto.getExist())){
				response.setStatusNamesAndPanVerificationDetails("SUCCESS", panCardDataDto.getFirstname(), panCardDataDto.getLastname(), panCardDataDto.getNameOnCard(), panVerificationDetails);
			} else {
				log.info("Failure in Pan service process {}", panCardData);
				response.setStatus("FAILURE");
			}
		} else {
			log.info("Timeout in pan Service process {}", panCardData);
			response.setStatus("TIMEOUT");
		}
		
		return response;
		
	}

	
	private CommonPanVerificationDetails createPanVerification(String pan, boolean isPanVerification, String nameToVerify, KycOwnerType ownerType, Long ownerId, String dob, String defaultEdpPanApiValueParameter, SalutationEnum salutation) {
		CommonPanVerificationDetails details = new CommonPanVerificationDetails();
		if(isPanVerification) {
			String uuidStr = UUID.randomUUID().toString();
//			String counter = System.currentTimeMillis()/1000+uuidStr.substring((uuidStr.lastIndexOf("-")+1), uuidStr.length());
			String uuidPart = uuidStr.substring(uuidStr.lastIndexOf("-") + 1);
			uuidPart = uuidPart.length() >= 5 ? uuidPart.substring(0, 5) : String.format("%-5s", uuidPart).replace(' ', '0');
			String txnId = System.currentTimeMillis()/1000+ uuidPart;
			
			// String counter = commonCounterService.getCounterValue("PAN_VER_TXN_ID");
			String firstName = "";
			String lastName = "";
			String displayName ="";
//			String[] panName = null != panNameGiven ? panNameGiven.split(" ") : settlementAccntNameGiven.split(" ");

//			String firstName =  (nameSplitArray.length == 1) ? "" : nameSplitArray[0];
//        	firstName = firstName.length() > 25 ? firstName.substring(0, 25) : firstName;
//			String lastName = (nameSplitArray.length == 1) ? nameSplitArray[0] : String.join(" ", Arrays.copyOfRange(nameSplitArray, 1, nameSplitArray.length));
//        	lastName = lastName.length() > 75 ? lastName.substring(0, 75) : lastName;
			if(dob == null || "".equals(dob)) {
				dob = "01/01/1990";
			}
			details.setTransactionId(txnId);
//			details.setFirstName(firstName);
//			details.setLastName(lastName);
			details.setPanDisplayName(nameToVerify);
			details.setDob(dob);
		}
		Optional.ofNullable(salutation).ifPresent(s -> {
			details.setSalutation(s);
		});

		details.setSeviceName(defaultEdpPanApiValueParameter);
		details.setPanNo(pan);
		details.setOwnerType(ownerType);
		details.setOwnerId(ownerId);
		panVerificationDetailsRepository.save(details);
		log.info("PanVerification details has been saved in the createPanVerification with ID {}",details.getId());

		return details;
	}
	
	public String callPanVerificationApi(CommonPanVerificationDetails commonPanVerificationDetails) throws Exception {
		String requestJson = getRequestJsonForVerification(commonPanVerificationDetails);
		log.info("Calling pan verification API with request {}",requestJson);
        String response = panPostWithDataPower(requestJson, "PANVERIFICATION");
        return response;
	}
	
    private String getRequestJsonForVerification(CommonPanVerificationDetails commonPanVerificationDetails) throws Exception{
    	String panName = commonPanVerificationDetails.getPanDisplayName();
    	panName = panName.length() > 85 ? panName.substring(0, 85) : panName;
		
		NsdlPanVerificationRequestInputDataDTO inputDataDTO = 
				new NsdlPanVerificationRequestInputDataDTO(commonPanVerificationDetails.getPanNo(), panName, "", commonPanVerificationDetails.getDob());

		NsdlPanVerificationRequestDTO dto = 
				new NsdlPanVerificationRequestDTO(commonPanVerificationDetails.getTransactionId(), "YPP", "1", Arrays.asList(inputDataDTO));
		
		return new ObjectMapper().writeValueAsString(dto);

//    	JSONObject jsonObject =	new JSONObject()
//        .put("Transaction_ID", commonPanVerificationDetails.getTransactionId())
//        .put("Requestor_ID", "YPP")
//        .put("Records_count", "1")
//        .put("inputData", new JSONObject()
//                .put("pan", commonPanVerificationDetails.getPanNo())
//                .put("name", panName)
//                .put("fathername","")
//                .put("dob", commonPanVerificationDetails.getDob()));
//    	return jsonObject.toString();
	}

	public String callPanServiceApi(String panNo) throws Exception {
        String requestJson = new JSONObject().put("pannumber", panNo).toString();
        log.info("Request To getPanCardData with Request {}", requestJson);
        String response = panPostWithDataPower(requestJson, "PANSERVICE");
        log.info("Response from getPanCardData with Response {}", response);
		return response;
    }

}
