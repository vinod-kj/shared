//package com.ybl.ypp.shared.service;
//
//import com.ybl.ypp.domain.*;
//import com.ybl.ypp.repository.*;
//import com.ybl.ypp.service.util.RandomUtil;
//import com.ybl.ypp.shared.domain.OtpMessage;
//import com.ybl.ypp.shared.enumeration.*;
//import com.ybl.ypp.shared.repository.OtpMessageRepository;
//import com.ybl.ypp.shared.service.email.SharedEmailOtpMessageService;
//import com.ybl.ypp.shared.service.sms.SharedSMSMessageRequest;
//import com.ybl.ypp.shared.service.sms.SharedSMSMessageService;
//import com.ybl.ypp.web.rest.errors.BadRequestAlertException;
//import dev.samstevens.totp.exceptions.CodeGenerationException;
//import org.apache.commons.lang3.StringUtils;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import java.time.Instant;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.env.Environment;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//import org.springframework.web.context.request.RequestContextHolder;
//import org.springframework.web.context.request.ServletRequestAttributes;
//
//import javax.servlet.http.HttpServletRequest;
//
//@Service
//public class DynamicUrlValidationUtils {
//
//	private final static Logger log = LoggerFactory.getLogger(DynamicUrlValidationUtils.class);
//
//	private final YppCaptchaRepository yppCaptchaRepository;
//
//	private final DynamicUrlsRepository dynamicUrlsRepository;
//
//	private final ParameterManagementRepository parameterManagementRepository;
//
//	private final OtpMessageRepository otpMessageRepository;
//
//	private final SharedSMSMessageService smsMessageService;
//
//	private final SharedEmailOtpMessageService emailOtpMessageService;
//
//	private final EmailOtpMessageRepository emailOtpMessageRepository;
//
//	private final PersistenceAuditEventRepository persistenceAuditEventRepository;
//
//	private static final String ENTITY_NAME ="dynamicUrls";
//
//	@Autowired
//	private Environment environment;
//
//	public DynamicUrlValidationUtils(YppCaptchaRepository yppCaptchaRepository, DynamicUrlsRepository dynamicUrlsRepository,
//									 ParameterManagementRepository parameterManagementRepository, OtpMessageRepository otpMessageRepository,
//									 SharedSMSMessageService smsMessageService, SharedEmailOtpMessageService emailOtpMessageService,
//									 EmailOtpMessageRepository emailOtpMessageRepository, DynamicUrlsRepository dynamicUrlsRepository1, PersistenceAuditEventRepository persistenceAuditEventRepository) {
//		this.yppCaptchaRepository = yppCaptchaRepository;
//		this.parameterManagementRepository = parameterManagementRepository;
//		this.otpMessageRepository = otpMessageRepository;
//		this.smsMessageService = smsMessageService;
//		this.emailOtpMessageService = emailOtpMessageService;
//		this.emailOtpMessageRepository = emailOtpMessageRepository;
//		this.dynamicUrlsRepository = dynamicUrlsRepository1;
//		this.persistenceAuditEventRepository = persistenceAuditEventRepository;
//	}
//
//	public boolean validateCaptcha(String userName, String captcha, String userType) {
//		Optional<CommonYppCaptcha> yppCaptcha = this.yppCaptchaRepository.findTopByUserNameAndUserTypeOrderByIdDesc(userName, userType);
//		if(yppCaptcha.isPresent()) {
//			try {
//				String subString = yppCaptcha.get().getCaptcha().replaceAll("\\s", "");
//				if(subString.contains("+")) {
//					String numbers[] = subString.split("\\+");
//					int sum = Integer.parseInt(numbers[0]) + Integer.parseInt(numbers[1]);
//					if(sum == Integer.parseInt(captcha)) {
//						return true;
//					}
//				}
//				if(subString.contains("-")) {
//					String numbers[] = subString.split("\\-");
//					int substraction = Integer.parseInt(numbers[0]) - Integer.parseInt(numbers[1]);
//					if(substraction == Integer.parseInt(captcha)) {
//						return true;
//					}
//				}
//			} catch(Exception ex) {
//				return false;
//			}
//		}
//		return false;
//	}
//
//	public CommonDynamicUrls validateDynamicUrl(String uidf) {
//			Optional<CommonDynamicUrls> dynamicUrlsOptional = dynamicUrlsRepository.findByUniqueIdentifierAndOwnerTypeAndVerificationMode(uidf);
//		if(dynamicUrlsOptional.isEmpty()) {
//			log.warn("CommonDynamicUrls not present with Unique Identifier {}", uidf);
//			throw new BadRequestAlertException("Invalid Link", ENTITY_NAME, "invalidLink");
//		}
//
//		CommonDynamicUrls dynamicUrl = dynamicUrlsOptional.get();
//		if (!DynamicUrlStatusEnum.ACTIVE.equals(dynamicUrl.getStatus())) {
//			log.warn("DynamicUrl is inactive {}",dynamicUrl.getId());
//			throw new BadRequestAlertException("Link Not Active", ENTITY_NAME, "inactiveLink");
//		}
//
//		if(Instant.now().compareTo(dynamicUrl.getValidTill()) > 0) {
//			log.warn("Link expired for {}", dynamicUrl.getId());
//			throw new BadRequestAlertException("Link Expired", ENTITY_NAME, "linkExpired");
//		}
//		return dynamicUrl;
//	}
//
//	public boolean isOtpLimitExceeded(DynamicUrlVerModeEnum verificationMode, String verificationValue, ParameterManagementEnum otpTry, ParameterManagementEnum otpTrigger) {
//		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
//				.getRequest();
//		String[] ips = RandomUtil.getClientIp(request).split(",");
//		String ip = ips[0];
//		Integer maxFailCount = Integer.parseInt(parameterManagementRepository
//				.findByName(otpTry.name()).getValue()) - 1;
//
//		Integer otpTriggerTime = Integer.parseInt(parameterManagementRepository
//				.findByName(otpTrigger.name()).getValue());
//		Instant end = Instant.now();
//		Instant start = Instant.now().minusSeconds(otpTriggerTime * 60);
//		Integer userOtpCount = 0;
//		if(DynamicUrlVerModeEnum.MOTP.equals(verificationMode)) {
//			userOtpCount = otpMessageRepository
//					.countByMobileNumberAndIpStartsWithAndIsVerifiedAndCreatedDateBetween(verificationValue, ip, false, start, end);
//		} else if(DynamicUrlVerModeEnum.EOTP.equals(verificationMode)) {
//			userOtpCount = emailOtpMessageRepository
//					.countByEmailIdAndIpStartsWithAndIsVerifiedAndCreatedDateBetween(verificationValue, ip, false, start, end);
//		}
//		return (userOtpCount > maxFailCount) ? true : false;
//	}
//
//	public String getEmailOtpToken(String requestEmail, CommonDynamicUrls dynamicUrl, String partnerEmail, String resendOtpTime) throws CodeGenerationException {
//		String otpToken;
//		if(StringUtils.isAnyBlank(requestEmail)) {
//			log.info("Email id missing for the verification mode MOTP");
//			throw new BadRequestAlertException("Parameter Missing", ENTITY_NAME, "parameterMissing");
//		}
//
//		if (!requestEmail.equals(partnerEmail)) {
//			log.info("Requested email Id {} not matching with the seller email ID {}", requestEmail, partnerEmail);
//			throw new BadRequestAlertException("Invalid Input", ENTITY_NAME, "invalidEmail");
//		}
//
//		EmailOtpMessage emailOtpMessage = emailOtpMessageService.generateOtpMessageForWelcomeLetter(RandomUtil.getClientIp(((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest()), partnerEmail, dynamicUrl, resendOtpTime);
//		log.info("emailOtpMessage is {}",emailOtpMessage);
//		otpToken = emailOtpMessage.getOtpToken();
//		String otp = RandomUtil.getOtp(emailOtpMessage.getOtpSecretKey());
//		log.debug("Value of the OTP is {}", otp);
//		emailOtpMessageService.sendOtpThroughMailWelcomeLetter(partnerEmail, otp);
//		return otpToken;
//	}
//
//	public String getMobileOtpToken(String requestMobileNumber, CommonDynamicUrls dynamicUrl, String partnerMobileNumber, String resendOtpTime) throws CodeGenerationException {
//		String otpToken;
//		log.info("dynamicUrl verification mode is {}", dynamicUrl.getVerificationMode());
//		if(StringUtils.isAnyBlank(requestMobileNumber)) {
//			log.info("Mobile number missing for the verification mode MOTP");
//			throw new BadRequestAlertException("Parameter Missing", ENTITY_NAME, "parameterMissing");
//		}
//
//		if (!requestMobileNumber.equals(partnerMobileNumber)) {
//			log.info("Requested mobile number {} not matching with the present mobile number {}", requestMobileNumber, partnerMobileNumber);
//			throw new BadRequestAlertException("Invalid Input", ENTITY_NAME, "invalidMobile");
//		}
//
//		OtpMessage otpMessage = smsMessageService.generateOtpMessage(dynamicUrl.getId(), OtpMessageOwnerType.DYNAMIC_URL, OtpMessagePurpose.WELCOME_LETTER_OTP, partnerMobileNumber, resendOtpTime);
//		otpToken = otpMessage.getOtpToken();
//		log.debug("Value of the OTP is {}", RandomUtil.getOtp(otpMessage.getOtpSecretKey()));
//		smsMessageService.welcomeLetterOtp(otpMessage.getId(), new SharedSMSMessageRequest(partnerMobileNumber));
//		return otpToken;
//	}
//
//	public Boolean isCaptchaValidationRequired(String principal, ParameterManagementEnum maxFailed, ChannelEnum channel) {
//		List<CommonPersistentAuditEvent> persistentAuditEvents = persistenceAuditEventRepository.findTop10ByPrincipalAndChannelOrderByIdDesc(principal, channel);
//		CommonParameterManagement maxAttemptsForCaptchaParameterManagement = parameterManagementRepository.findByName(maxFailed.name());
//		int maxAttemptsForCaptcha = Integer.parseInt(maxAttemptsForCaptchaParameterManagement.getValue());
//		int failCount = 0;
//		// Calculate consecutive fail count
//		for (int i = 0; i < persistentAuditEvents.size(); i++) {
//			String eventType = persistentAuditEvents.get(i).getAuditEventType();
//			if ("AUTHENTICATION_SUCCESS".equals(eventType)) {
//				break;
//			}
//			failCount = failCount + 1;
//		}
//		log.info("failCount is {} and captchaCount is {} ", failCount, maxAttemptsForCaptcha);
//
//		if (failCount >= maxAttemptsForCaptcha) {
//			log.info("in failcount if block   ");
//			return true;
//		} else
//			return false;
//	}
//
//	public boolean isEmailOtpValid(String otpToken, String otp,  String otpValiditySecondsParameter) {
//		boolean isValidOtp;
//		log.info("Validating OTP via email");
//		Optional<EmailOtpMessage> otpMessageInfo = emailOtpMessageRepository.findByOtpToken(otpToken);
//		if(otpMessageInfo.isEmpty()) {
//			log.info("Invalid OTP token {}", otpToken);
//			throw new BadRequestAlertException("Invalid Otp Token", ENTITY_NAME, "invalidOtpToken");
//		}
//		EmailOtpMessage otpMessage = otpMessageInfo.get();
//
//		isValidOtp = Arrays.asList(environment.getActiveProfiles()).contains("prod") ? RandomUtil.verifyOtp(otpMessage.getOtpSecretKey(), otp, Integer.valueOf(otpValiditySecondsParameter)) : "111111".equals(otp);
//		log.info("isValidOtp {}", isValidOtp);
//		if (!isValidOtp) {
//			otpMessage.setFailCount(otpMessage.getFailCount() + 1);
//			this.emailOtpMessageRepository.save(otpMessage);
//		} else {
//			otpMessage.setIsVerified(true);
//			otpMessage.setVerifiedAt(Instant.now());
//			this.emailOtpMessageRepository.save(otpMessage);
//		}
//		return isValidOtp;
//	}
//
//	public boolean isMobileOtpValid(String otpToken, String otp, String otpValiditySecondsParameter, OtpMessagePurpose purpose, OtpMessageOwnerType ownerType) {
//		boolean isValidOtp;
//		Optional<OtpMessage> otpMessageInfo = otpMessageRepository.findByOtpToken(otpToken);
//		if (otpMessageInfo.isPresent()) {
//			OtpMessage otpMessage = otpMessageInfo.get();
//			isValidOtp = Arrays.asList(environment.getActiveProfiles()).contains("prod") ? RandomUtil.verifyOtp(otpMessage.getOtpSecretKey(), otp, Integer.valueOf(otpValiditySecondsParameter)) : "111111".equals(otp);
//			if (!otpMessage.validate(ownerType, otpMessage.getMobileNumber(), purpose) || !isValidOtp) {
//				log.info("otp {} is invalid", otp);
//
//				otpMessage.setFailCount(otpMessage.getFailCount() + 1);
//				otpMessageRepository.save(otpMessage);
//			} else {
//				otpMessage.setIsVerified(true);
//				otpMessage.setVerifiedAt(Instant.now());
//				otpMessageRepository.save(otpMessage);
//			}
//
//		}else {
//			log.info("Invalid OTP token {}", otpToken);
//			throw new BadRequestAlertException("Invalid Otp Token", ENTITY_NAME, "");
//		}
//		return isValidOtp;
//	}
//
//	public ResponseEntity<GenerateOtpMessageResponseDTO> resendOtpViaMobile(String otpToken, String mobileNo) throws CodeGenerationException {
//		log.info("Token to resend OTP via Mobile is {}",otpToken);
//		Optional<OtpMessage> optOtpMessage = otpMessageRepository.findByOtpToken(otpToken);
//		if (!optOtpMessage.isPresent()) {
//			log.info("Invalid otp token {}", otpToken);
//			throw new BadRequestAlertException("Invalid OTP Token", ENTITY_NAME, "InvalidOtpToken");
//		}
//		OtpMessage otpMessage = optOtpMessage.get();
//		if (otpMessage.isIsVerified()) {
//			log.info("Otp is Already Verified");
//			throw new BadRequestAlertException("OTP is already veified!", ENTITY_NAME, "OtpVerified");
//		}
//
//		String otpTryParam = parameterManagementRepository.findByName(ParameterManagementEnum.MAXIMUM_NUMBER_OF_OTP_TRY.name()).getValue();
//		Integer maxResendCount = Integer.parseInt(otpTryParam);
//		Integer resendCounts = otpMessage.getResendCount();
//		if (resendCounts >= maxResendCount) {
//			log.info("Otp resend count exceeds");
//			throw new BadRequestAlertException("Maximum number of resend attempts reached", ENTITY_NAME, "MaxResend");
//		}
//
//		Integer maxFailCount = Integer.valueOf(otpTryParam);
//		if (otpMessage.getFailCount() >= maxFailCount) {
//			log.info("Otp fail count exceeds: {}", otpMessage.getFailCount());
//			throw new BadRequestAlertException("OTP failed attempts exceeded", ENTITY_NAME, "MaxFailed");
//		}
//
//		Instant expiryTime = otpMessage.getOtpValidTill();
//		Instant resendRequestTime = Instant.now().plusSeconds(40);
//		if (expiryTime.compareTo(resendRequestTime) > 0) {
//			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
//		} else if (expiryTime.compareTo(resendRequestTime) <= 0) {
//			otpMessage = updateOtpMessageForMobile(otpMessage);
//			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
//		}
//		otpMessage.setOtpSecretKey(RandomUtil.getStringFromSecretKey());
//		otpMessage = otpMessageRepository.save(otpMessage);
//
//		smsMessageService.welcomeLetterOtp(otpMessage.getId(), new SharedSMSMessageRequest(mobileNo));
//
//		GenerateOtpMessageResponseDTO response = new GenerateOtpMessageResponseDTO("OTP has been resend successfully");
//
//		CommonParameterManagement otpValiditySecParam = parameterManagementRepository.findByName(ParameterManagementEnum.OTP_VALIDITY_SECS.name());
//
//		CommonParameterManagement resendOtpTimeParam = parameterManagementRepository.findByName(ParameterManagementEnum.RESEND_OTP_TIME.name());
//
//		response.setValidityInSec(otpValiditySecParam.getValue());
//		response.setOtpToken(otpMessage.getOtpToken());
//		response.setResendOtpTime(resendOtpTimeParam.getValue());
//		return new ResponseEntity<>(response, HttpStatus.OK);
//
//	}
//
//	public ResponseEntity<GenerateOtpMessageResponseDTO> resendOtpViaEmail(String otpToken, String email) throws CodeGenerationException {
//		log.info("Rest token got resend otp with mail is {}",otpToken);
//		Optional<EmailOtpMessage> optOtpMessage = emailOtpMessageRepository.findByOtpToken(otpToken);
//		if (!optOtpMessage.isPresent()) {
//			log.info("Invalid otp token {}", otpToken);
//			throw new BadRequestAlertException("Invalid OTP Token", ENTITY_NAME, "InvalidOtpToken");
//		}
//		EmailOtpMessage otpMessage = optOtpMessage.get();
//		if (otpMessage.isIsVerified()) {
//			log.info("Otp is Already Verified");
//			throw new BadRequestAlertException("OTP is already veified!", ENTITY_NAME, "OtpVerified");
//		}
//		CommonParameterManagement maxResendCountParam = parameterManagementRepository.findByName(ParameterManagementEnum.MAXIMUM_NUMBER_OF_OTP_TRY.name());
//		Integer maxResendCount = Integer.parseInt(maxResendCountParam.getValue());
//		Integer resendCounts = otpMessage.getResendCount();
//		if (resendCounts >= maxResendCount) {
//			log.info("Otp resend count exceeds");
//			throw new BadRequestAlertException("Maximum number of resend attempts reached", ENTITY_NAME, "MaxResend");
//		}
//		Integer maxFailCount = Integer.valueOf(maxResendCountParam.getValue());
//		if (otpMessage.getFailCount() >= maxFailCount) {
//			log.info("Otp fail count exceeds: {}", otpMessage.getFailCount());
//			throw new BadRequestAlertException("OTP failed attempts exceeded", ENTITY_NAME, "MaxFailed");
//		}
//
//		Instant expiryTime = otpMessage.getOtpValidTill();
//		Instant resendRequestTime = Instant.now().plusSeconds(40);
//		if (expiryTime.compareTo(resendRequestTime) > 0) {
//			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
//		} else if (expiryTime.compareTo(resendRequestTime) <= 0) {
//			otpMessage = updateOtpMessageForEmail(otpMessage);
//			otpMessage.setResendCount(otpMessage.getResendCount() + 1);
//		}
//		otpMessage.setOtpSecretKey(RandomUtil.getStringFromSecretKey());
//		otpMessage = emailOtpMessageRepository.save(otpMessage);
//
//		String otp = RandomUtil.getOtp(otpMessage.getOtpSecretKey());
//		this.emailOtpMessageService.sendOtpThroughMailWelcomeLetter(email , otp);
//
//		GenerateOtpMessageResponseDTO response = new GenerateOtpMessageResponseDTO("OTP has been resend successfully");
//
//		CommonParameterManagement otpValiditySecParam = parameterManagementRepository.findByName(ParameterManagementEnum.OTP_VALIDITY_SECS.name());
//
//		CommonParameterManagement resendOtpTimeParam = parameterManagementRepository.findByName(ParameterManagementEnum.RESEND_OTP_TIME.name());
//
//		response.setValidityInSec(otpValiditySecParam.getValue());
//		response.setOtpToken(otpMessage.getOtpToken());
//		response.setResendOtpTime(resendOtpTimeParam.getValue());
//		return new ResponseEntity<>(response, HttpStatus.OK);
//	}
//
//	private OtpMessage updateOtpMessageForMobile(OtpMessage otpMessage) {
//		CommonParameterManagement parameterManagement = parameterManagementRepository.findByName(ParameterManagementEnum.OTP_VALIDITY_SECS.name());
//		otpMessage.setOtpValidTill(Instant.now().plusSeconds(Long.valueOf(parameterManagement.getValue())));
//		otpMessage.setCreatedDate(Instant.now());
//		otpMessage.setOtpToken(RandomUtil.generateOtpToken());
//		return otpMessageRepository.save(otpMessage);
//	}
//
//	public EmailOtpMessage updateOtpMessageForEmail(EmailOtpMessage otpMessage) {
//		CommonParameterManagement parameterManagement = parameterManagementRepository.findByName(ParameterManagementEnum.OTP_VALIDITY_SECS.name());
//		otpMessage.setOtpValidTill(Instant.now().plusSeconds(Long.valueOf(parameterManagement.getValue())));
//		otpMessage.setCreatedDate(Instant.now());
//		otpMessage.setOtpToken(RandomUtil.generateOtpToken());
//		return emailOtpMessageRepository.save(otpMessage);
//	}
//
//}
