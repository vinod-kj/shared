package com.ybl.ypp.shared.service;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.ybl.ypp.shared.common.logging.Logger;
import com.ybl.ypp.shared.common.logging.LoggerFactory;
import com.ybl.ypp.shared.domain.CommonDynamicUrls;
import com.ybl.ypp.shared.domain.CommonEmailOtpMessage;
import com.ybl.ypp.shared.domain.CommonOtpMessage;
import com.ybl.ypp.shared.domain.CommonPersistentAuditEvent;
import com.ybl.ypp.shared.domain.CommonSmsTemplate;
import com.ybl.ypp.shared.domain.CommonYppCaptcha;
import com.ybl.ypp.shared.dto.GenerateOtpMessageResponseDTO;
import com.ybl.ypp.shared.enumeration.ChannelEnum;
import com.ybl.ypp.shared.enumeration.DynamicUrlOwnerTypeEnum;
import com.ybl.ypp.shared.enumeration.DynamicUrlPurposeEnum;
import com.ybl.ypp.shared.enumeration.DynamicUrlStatusEnum;
import com.ybl.ypp.shared.enumeration.DynamicUrlVerModeEnum;
import com.ybl.ypp.shared.enumeration.OtpMessageOwnerType;
import com.ybl.ypp.shared.enumeration.OtpMessagePurpose;
import com.ybl.ypp.shared.enumeration.ParameterManagementEnum;
import com.ybl.ypp.shared.exceptions.BadRequestAlertException;
import com.ybl.ypp.shared.service.email.SharedEmailOtpMessageService;
import com.ybl.ypp.shared.service.sms.SharedSMSMessageConstants;
import com.ybl.ypp.shared.service.sms.SharedSMSMessageRequest;
import com.ybl.ypp.shared.service.sms.SharedSMSMessageService;
import com.ybl.ypp.shared.util.SharedRandomUtils;

import dev.samstevens.totp.exceptions.CodeGenerationException;

@Service public abstract class BaseDynamicUrlValidationService {

	private final static Logger log = LoggerFactory.getLogger(BaseDynamicUrlValidationService.class);

	//	private static final String ENTITY_NAME ="dynamicUrls";

	@Autowired private Environment environment;

	@Autowired
	private SharedSMSMessageService smsMessageService;

	@Autowired
	private SharedEmailOtpMessageService emailOtpMessageService;

	@Autowired
	private SharedRandomUtils sharedRandomUtils;


	public abstract String getEntityName();

	public abstract Optional<CommonYppCaptcha> getCaptcha(String userName, String userType);

	public abstract Optional<CommonDynamicUrls> getDynamicUrls(String uidf, DynamicUrlOwnerTypeEnum ownerType, DynamicUrlVerModeEnum verificationMode);

	public abstract String getParameterValueByName(String parameterName);

	public abstract Integer getOtpMessageCount(String mobileNumber, String ip, boolean isVerified, Instant start,
			Instant end);

	public abstract Integer getOtpEmailCount(String mobileNumber, String ip, boolean isVerified, Instant start,
			Instant end);

	public abstract List<CommonPersistentAuditEvent> findTop10ByPrincipalAndChannelOrderByIdDesc(String principal,
			ChannelEnum channel);

	public abstract Optional<CommonOtpMessage> findSmsByOtpToken(String otpToken);

	public abstract Optional<CommonEmailOtpMessage> findEmailByOtpToken(String otpToken);

	public abstract CommonEmailOtpMessage saveEmail(CommonEmailOtpMessage otpMessage);

	public abstract CommonOtpMessage saveSms(CommonOtpMessage otpMessage);

	public boolean validateCaptcha(String userName, String captcha, String userType) {
		Optional<CommonYppCaptcha> yppCaptcha = getCaptcha(userName, userType);
		if (yppCaptcha.isPresent()) {
			try {
				String subString = yppCaptcha.get().getCaptcha().replaceAll("\\s", "");
				if (subString.contains("+")) {
					String numbers[] = subString.split("\\+");
					int sum = Integer.parseInt(numbers[0]) + Integer.parseInt(numbers[1]);
					if (sum == Integer.parseInt(captcha)) {
						return true;
					}
				}
				if (subString.contains("-")) {
					String numbers[] = subString.split("\\-");
					int substraction = Integer.parseInt(numbers[0]) - Integer.parseInt(numbers[1]);
					if (substraction == Integer.parseInt(captcha)) {
						return true;
					}
				}
			} catch (Exception ex) {
				return false;
			}
		}
		return false;
	}

	public CommonDynamicUrls validateDynamicUrl(String uidf, DynamicUrlOwnerTypeEnum ownerType, DynamicUrlVerModeEnum verificationMode) {
		Optional<CommonDynamicUrls> dynamicUrlsOptional = getDynamicUrls(uidf, ownerType, verificationMode);
		if (dynamicUrlsOptional.isEmpty()) {
			log.warn("CommonDynamicUrls not present with Unique Identifier {}", uidf);
			throw new BadRequestAlertException("Invalid Link", getEntityName(), "invalidLink");
		}

		CommonDynamicUrls dynamicUrl = dynamicUrlsOptional.get();
		if (!DynamicUrlStatusEnum.ACTIVE.equals(dynamicUrl.getStatus())) {
			log.warn("DynamicUrl is inactive {}", dynamicUrl.getId());
			throw new BadRequestAlertException("You have exhausted your maximum attempts for login. Please try payment with a new link", getEntityName(), "inactiveLink");
		}

		if (Instant.now().compareTo(dynamicUrl.getValidTill()) > 0) {
			log.warn("Link expired for {}", dynamicUrl.getId());
			throw new BadRequestAlertException("Link is Expired", getEntityName(), "linkExpired");
		}
		return dynamicUrl;
	}

	public boolean isOtpLimitExceeded(DynamicUrlVerModeEnum dynamicUrlMode, String mobile, String email) {
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		String[] ips = sharedRandomUtils.getClientIp(request).split(",");
		String ip = ips[0];
		Integer maxFailCount = Integer.parseInt(getParameterValueByName(ParameterManagementEnum.MAXIMUM_NUMBER_OF_OTP_TRY.name())) - 1;

		Integer otpTriggerTime = Integer.parseInt(getParameterValueByName(ParameterManagementEnum.OTP_TRIGGER_TIME_PERIOD.name()));
		Instant end = Instant.now();
		Instant start = Instant.now().minusSeconds(otpTriggerTime * 60);
		Integer userOtpCount = 0;
		if (DynamicUrlVerModeEnum.MOTP.equals(dynamicUrlMode)) {
			userOtpCount = getOtpMessageCount(mobile, ip, false, start, end);
		} else if (DynamicUrlVerModeEnum.EOTP.equals(dynamicUrlMode)) {
			userOtpCount = getOtpEmailCount(email, ip, false, start, end);
		}
		return (userOtpCount > maxFailCount) ? true : false;
	}

	public String getEmailOtpToken(String requestEmail, CommonDynamicUrls dynamicUrl, String partnerEmail,
			String otpValiditySecs, DynamicUrlPurposeEnum purpose) throws CodeGenerationException {
		String otpToken;
		if (StringUtils.isAnyBlank(requestEmail)) {
			log.info("Email id missing for the verification mode MOTP");
			throw new BadRequestAlertException("Parameter Missing", getEntityName(), "parameterMissing");
		}

		if (!requestEmail.equals(partnerEmail)) {
			log.info("Requested email Id {} not matching with the present email ID {}", requestEmail, partnerEmail);
			throw new BadRequestAlertException("Email Id mismatch", getEntityName(), "invalidEmail");
		}

		CommonEmailOtpMessage emailOtpMessage = emailOtpMessageService.generateOtpMessageForWelcomeLetter(
				sharedRandomUtils.getClientIp(
						((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest()),
				partnerEmail, dynamicUrl, otpValiditySecs, purpose);
		log.info("emailOtpMessage is {}", emailOtpMessage);
		otpToken = emailOtpMessage.getOtpToken();
		String otp = sharedRandomUtils.getOtp(emailOtpMessage.getOtpSecretKey());
		log.debug("OTP generated successfully.");
		emailOtpMessageService.sendOtpThroughMailWelcomeLetter(partnerEmail, otp);
		return otpToken;
	}

	public String getMobileOtpToken(String requestMobileNumber, CommonDynamicUrls dynamicUrl, String partnerMobileNumber,
			String otpValiditySecs, OtpMessagePurpose purpose) throws CodeGenerationException {
		String otpToken;
		log.info("dynamicUrl verification mode is {}", dynamicUrl.getVerificationMode());
		if (StringUtils.isAnyBlank(requestMobileNumber)) {
			log.info("Mobile number missing for the verification mode MOTP");
			throw new BadRequestAlertException("Parameter Missing", getEntityName(), "parameterMissing");
		}

		if (!requestMobileNumber.equals(partnerMobileNumber)) {
			log.info("Requested mobile number {} not matching with the present mobile number {}", requestMobileNumber,
					partnerMobileNumber);
			throw new BadRequestAlertException("Mobile number mismatch", getEntityName(), "invalidMobile");		
		}

		CommonOtpMessage otpMessage = smsMessageService.generateOtpMessage(dynamicUrl.getId(),
				OtpMessageOwnerType.DYNAMIC_URL, purpose, partnerMobileNumber,
				otpValiditySecs);
		otpToken = otpMessage.getOtpToken();
		log.debug("OTP generated successfully.");
		if (DynamicUrlOwnerTypeEnum.AMIGO_TRAVEL_CARD_LEAD.equals(dynamicUrl.getOwnerType())) {
			smsMessageService.sendOtpForTravelCardPdf(otpMessage.getId(), new SharedSMSMessageRequest(partnerMobileNumber));
		} else {
			smsMessageService.welcomeLetterOtp(otpMessage.getId(), new SharedSMSMessageRequest(partnerMobileNumber));
		}
		return otpToken;
	}
	
	public String getMobileOtpTokenForCC(String requestMobileNumber, CommonDynamicUrls dynamicUrl, String partnerMobileNumber,
			String otpValiditySecs, OtpMessagePurpose purpose,CommonSmsTemplate commonSmsTemplate) throws CodeGenerationException {
		String otpToken;
		log.info("dynamicUrl verification mode is {}", dynamicUrl.getVerificationMode());
		if (StringUtils.isAnyBlank(requestMobileNumber)) {
			log.info("Mobile number missing for the verification mode MOTP");
			throw new BadRequestAlertException("Parameter Missing", getEntityName(), "parameterMissing");
		}

		if (!requestMobileNumber.equals(partnerMobileNumber)) {
			log.info("Requested mobile number {} not matching with the present mobile number {}", requestMobileNumber,
					partnerMobileNumber);
			throw new BadRequestAlertException("Mobile number mismatch", getEntityName(), "invalidMobile");		
		}

		CommonOtpMessage otpMessage = smsMessageService.generateOtpMessage(dynamicUrl.getId(),
				OtpMessageOwnerType.DYNAMIC_URL, purpose, partnerMobileNumber,
				otpValiditySecs);
		otpToken = otpMessage.getOtpToken();
		log.debug("OTP generated successfully.");
		smsMessageService.sendOtpForCcCollection(otpMessage.getId(), new SharedSMSMessageRequest(partnerMobileNumber),commonSmsTemplate);
		return otpToken;
	}

	public Boolean isCaptchaValidationRequired(String principal, ParameterManagementEnum maxFailed,
			ChannelEnum channel) {
		List<CommonPersistentAuditEvent> commonPersistentAuditEvents = findTop10ByPrincipalAndChannelOrderByIdDesc(principal,
				channel);
		int maxAttemptsForCaptcha = Integer.parseInt(getParameterValueByName(maxFailed.name()));
		int failCount = 0;
		// Calculate consecutive fail count
		for (int i = 0; i < commonPersistentAuditEvents.size(); i++) {
			String eventType = commonPersistentAuditEvents.get(i).getAuditEventType();
			if ("AUTHENTICATION_SUCCESS".equals(eventType)) {
				break;
			}
			failCount = failCount + 1;
		}
		log.info("failCount is {} and captchaCount is {} ", failCount, maxAttemptsForCaptcha);

		if (failCount >= maxAttemptsForCaptcha) {
			log.info("in failcount if block   ");
			return true;
		} else
			return false;
	}

	public boolean isEmailOtpValid(String otpToken, String otp, String otpValiditySecondsParameter) {
		boolean isValidOtp;
		log.info("Validating OTP via email");
		Optional<CommonEmailOtpMessage> otpMessageInfo = findEmailByOtpToken(otpToken);
		if (otpMessageInfo.isEmpty()) {
			log.info("Invalid OTP token {}", otpToken);
			throw new BadRequestAlertException("Invalid Otp Token", getEntityName(), "invalidOtpToken");
		}
		CommonEmailOtpMessage otpMessage = otpMessageInfo.get();
		if(Instant.now().isAfter(otpMessage.getOtpValidTill())) {
			log.warn("Email Otp Valid Till Expired");
			throw new BadRequestAlertException("OTP expired", getEntityName(), "otpExpired");
		}
		isValidOtp = Arrays.asList(environment.getActiveProfiles()).contains("prod") ?
				sharedRandomUtils.verifyOtp(otpMessage.getOtpSecretKey(), otp, Integer.valueOf(otpValiditySecondsParameter)) :
				"111111".equals(otp);
		log.info("isValidOtp {}", isValidOtp);
		if (!isValidOtp) {
			otpMessage.setFailCount(otpMessage.getFailCount() + 1);
			saveEmail(otpMessage);
		} else {
			otpMessage.setIsVerified(true);
			otpMessage.setVerifiedAt(Instant.now());
			saveEmail(otpMessage);
		}
		return isValidOtp;
	}

	public boolean isMobileOtpValid(String otpToken, String otp, String otpValiditySecondsParameter,
			OtpMessagePurpose purpose, OtpMessageOwnerType ownerType) {
		boolean isValidOtp;
		Optional<CommonOtpMessage> otpMessageInfo = findSmsByOtpToken(otpToken);
		if (otpMessageInfo.isPresent()) {
			CommonOtpMessage otpMessage = otpMessageInfo.get();
			if(Instant.now().isAfter(otpMessage.getOtpValidTill())) {
				log.warn("SMS Otp Valid Till Expired");
				throw new BadRequestAlertException("OTP expired", getEntityName(), "otpExpired");
			}
			
			isValidOtp = Arrays.asList(environment.getActiveProfiles()).contains("prod") ?
						sharedRandomUtils.verifyOtp(otpMessage.getOtpSecretKey(), otp,
								Integer.valueOf(otpValiditySecondsParameter)) :
						"111111".equals(otp);
			if (!otpMessage.validate(ownerType, otpMessage.getMobileNumber(), purpose) || !isValidOtp) {
				log.info("otp {} is invalid", otp);

				otpMessage.setFailCount(otpMessage.getFailCount() + 1);
				saveSms(otpMessage);
			} else {
				otpMessage.setIsVerified(true);
				otpMessage.setVerifiedAt(Instant.now());
				saveSms(otpMessage);
			}

		} else {
			log.info("Invalid OTP token {}", otpToken);
			throw new BadRequestAlertException("Invalid Otp Token", getEntityName(), "InvalidOtpToken");
		}
		return isValidOtp;
	}

	public ResponseEntity<GenerateOtpMessageResponseDTO> resendOtpViaMobile(String otpToken, String mobileNo, String uniqueIdentifier)
			throws CodeGenerationException {
		log.info("Token to resend OTP via Mobile is {}", otpToken);
		Optional<CommonOtpMessage> optOtpMessage = findSmsByOtpToken(otpToken);
		if (!optOtpMessage.isPresent()) {
			log.info("Invalid otp token {}", otpToken);
			throw new BadRequestAlertException("Invalid OTP Token", getEntityName(), "InvalidOtpToken");
		}
		CommonOtpMessage otpMessage = optOtpMessage.get();
		if (otpMessage.isIsVerified()) {
			log.info("Otp is Already Verified");
			throw new BadRequestAlertException("OTP is already veified!", getEntityName(), "OtpVerified");
		}

		String otpTryParam = getParameterValueByName(ParameterManagementEnum.MAXIMUM_NUMBER_OF_OTP_TRY.name());
		Integer maxResendCount = Integer.parseInt(otpTryParam);
		Integer resendCounts = otpMessage.getResendCount();
		if (resendCounts >= maxResendCount) {
			log.info("Otp resend count exceeds");
			throw new BadRequestAlertException("Maximum number of resend attempts reached", getEntityName(),
					"MaxResend");
		}

		Integer maxFailCount = Integer.valueOf(otpTryParam);
		if (otpMessage.getFailCount() >= maxFailCount) {
			log.info("Otp fail count exceeds: {}", otpMessage.getFailCount());
			throw new BadRequestAlertException("OTP failed attempts exceeded", getEntityName(), "MaxFailed");
		}

		Instant expiryTime = otpMessage.getOtpValidTill();
		Instant resendRequestTime = Instant.now().plusSeconds(40);
		if (expiryTime.compareTo(resendRequestTime) > 0) {
			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
		} else if (expiryTime.compareTo(resendRequestTime) <= 0) {
			otpMessage = updateOtpMessageForMobile(otpMessage);
			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
		}
		otpMessage.setOtpSecretKey(sharedRandomUtils.getStringFromSecretKey());
		otpMessage = saveSms(otpMessage);

		if (OtpMessagePurpose.TRAVEL_CARD_PDF_OTP.equals(otpMessage.getPurpose())) {
			smsMessageService.sendOtpForTravelCardPdf(otpMessage.getId(), new SharedSMSMessageRequest(otpMessage.getMobileNumber()));
		} else if (OtpMessagePurpose.CC_COLLECTION_LOGIN.equals(otpMessage.getPurpose())) {
			// TODO
		} else {
			smsMessageService.welcomeLetterOtp(otpMessage.getId(), new SharedSMSMessageRequest(otpMessage.getMobileNumber()));
		}

		GenerateOtpMessageResponseDTO response = new GenerateOtpMessageResponseDTO("OTP has been resend successfully");

		response.setValidityInSec(getParameterValueByName(ParameterManagementEnum.OTP_VALIDITY_SECS.name()));
		response.setOtpToken(otpMessage.getOtpToken());
		response.setResendOtpTime(getParameterValueByName(ParameterManagementEnum.RESEND_OTP_TIME.name()));
		response.setCaptchaRequired(isCaptchaValidationRequired(uniqueIdentifier, ParameterManagementEnum.MAX_FAILED_ATTEMPTS_FOR_CAPTCHA, ChannelEnum.DL_YPHUB));
		return new ResponseEntity<>(response, HttpStatus.OK);

	}

	public ResponseEntity<GenerateOtpMessageResponseDTO> resendOtpViaEmail(String otpToken, String email, String uniqueIdentifier)
			throws CodeGenerationException {
		log.info("Rest token got resend otp with mail is {}", otpToken);
		Optional<CommonEmailOtpMessage> optOtpMessage = findEmailByOtpToken(otpToken);
		if (!optOtpMessage.isPresent()) {
			log.info("Invalid otp token {}", otpToken);
			throw new BadRequestAlertException("Invalid OTP Token", getEntityName(), "InvalidOtpToken");
		}
		CommonEmailOtpMessage otpMessage = optOtpMessage.get();
		if (otpMessage.isIsVerified()) {
			log.info("Otp is Already Verified");
			throw new BadRequestAlertException("OTP is already veified!", getEntityName(), "OtpVerified");
		}
		Integer maxResendCount = Integer.parseInt(
				getParameterValueByName(ParameterManagementEnum.MAXIMUM_NUMBER_OF_OTP_TRY.name()));
		Integer resendCounts = otpMessage.getResendCount();
		if (resendCounts >= maxResendCount) {
			log.info("Otp resend count exceeds");
			throw new BadRequestAlertException("Maximum number of resend attempts reached", getEntityName(),
					"MaxResend");
		}
		Integer maxFailCount = Integer.valueOf(
				getParameterValueByName(ParameterManagementEnum.MAXIMUM_NUMBER_OF_OTP_TRY.name()));
		if (otpMessage.getFailCount() >= maxFailCount) {
			log.info("Otp fail count exceeds: {}", otpMessage.getFailCount());
			throw new BadRequestAlertException("OTP failed attempts exceeded", getEntityName(), "MaxFailed");
		}

		Instant expiryTime = otpMessage.getOtpValidTill();
		Instant resendRequestTime = Instant.now().plusSeconds(40);
		if (expiryTime.compareTo(resendRequestTime) > 0) {
			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
		} else if (expiryTime.compareTo(resendRequestTime) <= 0) {
			otpMessage = updateOtpMessageForEmail(otpMessage);
			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
		}
		otpMessage.setOtpSecretKey(sharedRandomUtils.getStringFromSecretKey());
		otpMessage = saveEmail(otpMessage);

		String otp = sharedRandomUtils.getOtp(otpMessage.getOtpSecretKey());
		this.emailOtpMessageService.sendOtpThroughMailWelcomeLetter(email, otp);

		GenerateOtpMessageResponseDTO response = new GenerateOtpMessageResponseDTO("OTP has been resend successfully");

		response.setValidityInSec(getParameterValueByName(ParameterManagementEnum.OTP_VALIDITY_SECS.name()));
		response.setOtpToken(otpMessage.getOtpToken());
		response.setResendOtpTime(getParameterValueByName(ParameterManagementEnum.RESEND_OTP_TIME.name()));
		response.setCaptchaRequired(isCaptchaValidationRequired(uniqueIdentifier, ParameterManagementEnum.MAX_FAILED_ATTEMPTS_FOR_CAPTCHA, ChannelEnum.DL_YPHUB));
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	public CommonOtpMessage updateOtpMessageForMobile(CommonOtpMessage otpMessage) {
		otpMessage.setOtpValidTill(Instant.now()
				.plusSeconds(Long.valueOf(getParameterValueByName(ParameterManagementEnum.OTP_VALIDITY_SECS.name()))));
		otpMessage.setCreatedDate(Instant.now());
		otpMessage.setOtpToken(sharedRandomUtils.generateOtpToken());
		return saveSms(otpMessage);
	}

	public CommonEmailOtpMessage updateOtpMessageForEmail(CommonEmailOtpMessage otpMessage) {
		otpMessage.setOtpValidTill(Instant.now()
				.plusSeconds(Long.valueOf(getParameterValueByName(ParameterManagementEnum.OTP_VALIDITY_SECS.name()))));
		otpMessage.setCreatedDate(Instant.now());
		otpMessage.setOtpToken(sharedRandomUtils.generateOtpToken());
		return saveEmail(otpMessage);
	}

	public boolean isOtpLimitExceeded(CommonDynamicUrls dynamicUrl, String mobile, String email) {
		return isOtpLimitExceeded(dynamicUrl.getVerificationMode(), mobile, email);
	}

	public GenerateOtpMessageResponseDTO resendOtpViaMobile(String otpToken, String... agrs)
			throws CodeGenerationException {
		log.info("Token to resend OTP via Mobile is {}", otpToken);
		Optional<CommonOtpMessage> optOtpMessage = findSmsByOtpToken(otpToken);
		if (!optOtpMessage.isPresent()) {
			log.info("Invalid otp token {}", otpToken);
			throw new BadRequestAlertException("Invalid OTP Token", getEntityName(), "InvalidOtpToken");
		}
		CommonOtpMessage otpMessage = optOtpMessage.get();
		if (otpMessage.isIsVerified()) {
			log.info("Otp is Already Verified");
			throw new BadRequestAlertException("OTP is already veified!", getEntityName(), "OtpVerified");
		}

		String otpTryParam = getParameterValueByName(ParameterManagementEnum.MAXIMUM_NUMBER_OF_OTP_TRY.name());
		Integer maxResendCount = Integer.parseInt(otpTryParam);
		Integer resendCounts = otpMessage.getResendCount();
		if (resendCounts >= maxResendCount) {
			log.info("Otp resend count exceeds");
			throw new BadRequestAlertException("Maximum number of resend attempts reached", getEntityName(),
					"MaxResend");
		}

		Integer maxFailCount = Integer.valueOf(otpTryParam);
		if (otpMessage.getFailCount() >= maxFailCount) {
			log.info("Otp fail count exceeds: {}", otpMessage.getFailCount());
			throw new BadRequestAlertException("OTP failed attempts exceeded", getEntityName(), "MaxFailed");
		}

		Instant expiryTime = otpMessage.getOtpValidTill();
		Instant resendRequestTime = Instant.now().plusSeconds(40);
		if (expiryTime.compareTo(resendRequestTime) > 0) {
			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
		} else if (expiryTime.compareTo(resendRequestTime) <= 0) {
			otpMessage = updateOtpMessageForMobile(otpMessage);
			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
		}
		otpMessage.setOtpSecretKey(sharedRandomUtils.getStringFromSecretKey());
		otpMessage = saveSms(otpMessage);

		smsMessageService.sendOTPMessage(otpMessage.getId(),
				new SharedSMSMessageRequest(otpMessage.getMobileNumber()), SharedSMSMessageConstants.E_RUPI_MESSAGE,
				SharedSMSMessageConstants.E_RUPI, agrs);
		GenerateOtpMessageResponseDTO response = new GenerateOtpMessageResponseDTO("OTP has been resend successfully");

		response.setValidityInSec(getParameterValueByName(ParameterManagementEnum.OTP_VALIDITY_SECS.name()));
		response.setOtpToken(otpMessage.getOtpToken());
		response.setResendOtpTime(getParameterValueByName(ParameterManagementEnum.RESEND_OTP_TIME.name()));
		return response;

	}
	
	public String getMobileOtpTokenforOptOut(String requestMobileNumber, CommonDynamicUrls dynamicUrl, String partnerMobileNumber,
			String otpValiditySecs, OtpMessagePurpose purpose) throws CodeGenerationException {
		String otpToken;
		log.info("dynamicUrl verification mode is {}", dynamicUrl.getVerificationMode());
		if (StringUtils.isAnyBlank(requestMobileNumber)) {
			log.info("Mobile number missing for the verification mode MOTP");
			throw new BadRequestAlertException("Parameter Missing", getEntityName(), "parameterMissing");
		}

		if (!requestMobileNumber.equals(partnerMobileNumber)) {
			log.info("Requested mobile number {} not matching with the present mobile number {}", requestMobileNumber,
					partnerMobileNumber);
			throw new BadRequestAlertException("Mobile number mismatch", getEntityName(), "invalidMobile");
		}

		CommonOtpMessage otpMessage = smsMessageService.generateOtpMessage(dynamicUrl.getId(),
				OtpMessageOwnerType.DYNAMIC_URL, purpose, partnerMobileNumber,
				otpValiditySecs);
		otpToken = otpMessage.getOtpToken();
		log.debug("OTP generated successfully.");
		smsMessageService.welcomeLetterSellerOptOutOtp(otpMessage.getId(), new SharedSMSMessageRequest(partnerMobileNumber));
		return otpToken;
	}
	
	public String getEmailOtpTokenForOptOut(String requestEmail, CommonDynamicUrls dynamicUrl, String partnerEmail,
			String otpValiditySecs, DynamicUrlPurposeEnum purpose) throws CodeGenerationException {
		String otpToken;
		if (StringUtils.isAnyBlank(requestEmail)) {
			log.info("Email id missing for the verification mode MOTP");
			throw new BadRequestAlertException("Parameter Missing", getEntityName(), "parameterMissing");
		}

		if (!requestEmail.equals(partnerEmail)) {
			log.info("Requested email Id {} not matching with the present email ID {}", requestEmail, partnerEmail);
			throw new BadRequestAlertException("Email Id mismatch", getEntityName(), "invalidEmail");
		}

		CommonEmailOtpMessage emailOtpMessage = emailOtpMessageService.generateOtpMessageForWelcomeLetter(
				sharedRandomUtils.getClientIp(
						((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest()),
				partnerEmail, dynamicUrl, otpValiditySecs, purpose);
		log.info("emailOtpMessage is {}", emailOtpMessage);
		otpToken = emailOtpMessage.getOtpToken();
		String otp = sharedRandomUtils.getOtp(emailOtpMessage.getOtpSecretKey());
		log.debug("OTP generated successfully.");
		emailOtpMessageService.sendOtpThroughMailForPsOptOut(partnerEmail, otp);
		return otpToken;
	}
	public ResponseEntity<GenerateOtpMessageResponseDTO> resendOtpViaMobile(String otpToken, String mobileNo, String uniqueIdentifier, boolean IsSellerOptOut)
			throws CodeGenerationException {
		log.info("Token to resend OTP via Mobile is {}", otpToken);
		Optional<CommonOtpMessage> optOtpMessage = findSmsByOtpToken(otpToken);
		if (!optOtpMessage.isPresent()) {
			log.info("Invalid otp token {}", otpToken);
			throw new BadRequestAlertException("Invalid OTP Token", getEntityName(), "InvalidOtpToken");
		}
		CommonOtpMessage otpMessage = optOtpMessage.get();
		if (otpMessage.isIsVerified()) {
			log.info("Otp is Already Verified");
			throw new BadRequestAlertException("OTP is already veified!", getEntityName(), "OtpVerified");
		}

		String otpTryParam = getParameterValueByName(ParameterManagementEnum.MAXIMUM_NUMBER_OF_OTP_TRY.name());
		Integer maxResendCount = Integer.parseInt(otpTryParam);
		Integer resendCounts = otpMessage.getResendCount();
		if (resendCounts >= maxResendCount) {
			log.info("Otp resend count exceeds");
			throw new BadRequestAlertException("Maximum number of resend attempts reached", getEntityName(),
					"MaxResend");
		}

		Integer maxFailCount = Integer.valueOf(otpTryParam);
		if (otpMessage.getFailCount() >= maxFailCount) {
			log.info("Otp fail count exceeds: {}", otpMessage.getFailCount());
			throw new BadRequestAlertException("OTP failed attempts exceeded", getEntityName(), "MaxFailed");
		}

		Instant expiryTime = otpMessage.getOtpValidTill();
		Instant resendRequestTime = Instant.now().plusSeconds(40);
		if (expiryTime.compareTo(resendRequestTime) > 0) {
			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
		} else if (expiryTime.compareTo(resendRequestTime) <= 0) {
			otpMessage = updateOtpMessageForMobile(otpMessage);
			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
		}
		otpMessage.setOtpSecretKey(sharedRandomUtils.getStringFromSecretKey());
		otpMessage = saveSms(otpMessage);
		if(IsSellerOptOut){
			smsMessageService.welcomeLetterSellerOptOutOtp(otpMessage.getId(), new SharedSMSMessageRequest(otpMessage.getMobileNumber()));
		}else
		smsMessageService.welcomeLetterOtp(otpMessage.getId(), new SharedSMSMessageRequest(otpMessage.getMobileNumber()));

		GenerateOtpMessageResponseDTO response = new GenerateOtpMessageResponseDTO("OTP has been resend successfully");

		response.setValidityInSec(getParameterValueByName(ParameterManagementEnum.OTP_VALIDITY_SECS.name()));
		response.setOtpToken(otpMessage.getOtpToken());
		response.setResendOtpTime(getParameterValueByName(ParameterManagementEnum.RESEND_OTP_TIME.name()));
		response.setCaptchaRequired(isCaptchaValidationRequired(uniqueIdentifier, ParameterManagementEnum.MAX_FAILED_ATTEMPTS_FOR_CAPTCHA, ChannelEnum.DL_YPHUB));
		return new ResponseEntity<>(response, HttpStatus.OK);

	}

	public ResponseEntity<GenerateOtpMessageResponseDTO> resendOtpViaEmail(String otpToken, String email, String uniqueIdentifier, boolean IsSellerOptOut)
			throws CodeGenerationException {
		log.info("Rest token got resend otp with mail is {}", otpToken);
		Optional<CommonEmailOtpMessage> optOtpMessage = findEmailByOtpToken(otpToken);
		if (!optOtpMessage.isPresent()) {
			log.info("Invalid otp token {}", otpToken);
			throw new BadRequestAlertException("Invalid OTP Token", getEntityName(), "InvalidOtpToken");
		}
		CommonEmailOtpMessage otpMessage = optOtpMessage.get();
		if (otpMessage.isIsVerified()) {
			log.info("Otp is Already Verified");
			throw new BadRequestAlertException("OTP is already veified!", getEntityName(), "OtpVerified");
		}
		Integer maxResendCount = Integer.parseInt(
				getParameterValueByName(ParameterManagementEnum.MAXIMUM_NUMBER_OF_OTP_TRY.name()));
		Integer resendCounts = otpMessage.getResendCount();
		if (resendCounts >= maxResendCount) {
			log.info("Otp resend count exceeds");
			throw new BadRequestAlertException("Maximum number of resend attempts reached", getEntityName(),
					"MaxResend");
		}
		Integer maxFailCount = Integer.valueOf(
				getParameterValueByName(ParameterManagementEnum.MAXIMUM_NUMBER_OF_OTP_TRY.name()));
		if (otpMessage.getFailCount() >= maxFailCount) {
			log.info("Otp fail count exceeds: {}", otpMessage.getFailCount());
			throw new BadRequestAlertException("OTP failed attempts exceeded", getEntityName(), "MaxFailed");
		}

		Instant expiryTime = otpMessage.getOtpValidTill();
		Instant resendRequestTime = Instant.now().plusSeconds(40);
		if (expiryTime.compareTo(resendRequestTime) > 0) {
			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
		} else if (expiryTime.compareTo(resendRequestTime) <= 0) {
			otpMessage = updateOtpMessageForEmail(otpMessage);
			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
		}
		otpMessage.setOtpSecretKey(sharedRandomUtils.getStringFromSecretKey());
		otpMessage = saveEmail(otpMessage);

		String otp = sharedRandomUtils.getOtp(otpMessage.getOtpSecretKey());
		if(IsSellerOptOut){
			this.emailOtpMessageService.sendOtpThroughMailForPsOptOut(email, otp);
		}else
		this.emailOtpMessageService.sendOtpThroughMailWelcomeLetter(email, otp);

		GenerateOtpMessageResponseDTO response = new GenerateOtpMessageResponseDTO("OTP has been resend successfully");

		response.setValidityInSec(getParameterValueByName(ParameterManagementEnum.OTP_VALIDITY_SECS.name()));
		response.setOtpToken(otpMessage.getOtpToken());
		response.setResendOtpTime(getParameterValueByName(ParameterManagementEnum.RESEND_OTP_TIME.name()));
		response.setCaptchaRequired(isCaptchaValidationRequired(uniqueIdentifier, ParameterManagementEnum.MAX_FAILED_ATTEMPTS_FOR_CAPTCHA, ChannelEnum.DL_YPHUB));
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	public ResponseEntity<GenerateOtpMessageResponseDTO> resendOtpViaMobileForCC(String otpToken, String mobileNumber,
			String uniqueIdentifier, CommonSmsTemplate commonSmsTemplate) throws Exception{
		log.info("Token to resend OTP via Mobile is {}", otpToken);
		Optional<CommonOtpMessage> optOtpMessage = findSmsByOtpToken(otpToken);
		if (!optOtpMessage.isPresent()) {
			log.info("Invalid otp token {}", otpToken);
			throw new BadRequestAlertException("Invalid OTP Token", getEntityName(), "InvalidOtpToken");
		}
		CommonOtpMessage otpMessage = optOtpMessage.get();
		if (otpMessage.isIsVerified()) {
			log.info("Otp is Already Verified");
			throw new BadRequestAlertException("OTP is already veified!", getEntityName(), "OtpVerified");
		}

		String otpTryParam = getParameterValueByName(ParameterManagementEnum.MAXIMUM_NUMBER_OF_OTP_TRY.name());
		Integer maxResendCount = Integer.parseInt(otpTryParam);
		Integer resendCounts = otpMessage.getResendCount();
		if (resendCounts >= maxResendCount) {
			log.info("Otp resend count exceeds");
			throw new BadRequestAlertException("Maximum number of resend attempts reached", getEntityName(),
					"MaxResend");
		}

		Integer maxFailCount = Integer.valueOf(otpTryParam);
		if (otpMessage.getFailCount() >= maxFailCount) {
			log.info("Otp fail count exceeds: {}", otpMessage.getFailCount());
			throw new BadRequestAlertException("OTP failed attempts exceeded", getEntityName(), "MaxFailed");
		}

		Instant expiryTime = otpMessage.getOtpValidTill();
		Instant resendRequestTime = Instant.now().plusSeconds(40);
		if (expiryTime.compareTo(resendRequestTime) > 0) {
			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
		} else if (expiryTime.compareTo(resendRequestTime) <= 0) {
			otpMessage = updateOtpMessageForMobile(otpMessage);
			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
		}
		otpMessage.setOtpSecretKey(sharedRandomUtils.getStringFromSecretKey());
		otpMessage = saveSms(otpMessage);

		log.debug("OTP generated successfully.");
		smsMessageService.sendOtpForCcCollection(otpMessage.getId(), new SharedSMSMessageRequest(mobileNumber),commonSmsTemplate);
		GenerateOtpMessageResponseDTO response = new GenerateOtpMessageResponseDTO("OTP has been resend successfully");

		response.setValidityInSec(getParameterValueByName(ParameterManagementEnum.OTP_VALIDITY_SECS.name()));
		response.setOtpToken(otpMessage.getOtpToken());
		response.setResendOtpTime(getParameterValueByName(ParameterManagementEnum.RESEND_OTP_TIME.name()));
		response.setCaptchaRequired(isCaptchaValidationRequired(uniqueIdentifier, ParameterManagementEnum.MAX_FAILED_ATTEMPTS_FOR_CAPTCHA, ChannelEnum.CC_COLLECTION));
		return new ResponseEntity<>(response, HttpStatus.OK);
	
	}


}
