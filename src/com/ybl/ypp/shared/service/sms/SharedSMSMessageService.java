package com.ybl.ypp.shared.service.sms;

import com.ybl.ypp.shared.domain.CommonOtpMessage;
import com.ybl.ypp.shared.domain.CommonSMSMessage;
import com.ybl.ypp.shared.enumeration.OtpMessageOwnerType;
import com.ybl.ypp.shared.enumeration.OtpMessagePurpose;
import com.ybl.ypp.shared.enumeration.PurposeEnum;
import com.ybl.ypp.shared.util.SharedRandomUtils;
import dev.samstevens.totp.exceptions.CodeGenerationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import com.ybl.ypp.shared.domain.CommonSmsTemplate;

/**
 * Service Implementation for managing {@link CommonSMSMessage}.
 */
@Service
@Transactional
public abstract class SharedSMSMessageService {

    private final Logger log = LoggerFactory.getLogger(SharedSMSMessageService.class);

	@Autowired
    private AbstractCommonKarixMessageService karixMessageService;

	@Autowired
	private SharedRandomUtils sharedRandomUtils;
	
    public abstract CommonOtpMessage saveOtpMessage(CommonOtpMessage otpMessage);
    
    public abstract CommonSMSMessage saveSmsMessage(CommonSMSMessage smsMessage);
    
    public abstract CommonOtpMessage saveAndFlushOtpMessage(CommonOtpMessage otpMessage);
    
    public abstract Optional<CommonOtpMessage> getOtpMessageById(Long id);
    
    public abstract Optional<CommonSMSMessage> findOneSmsMessageById(Long id);
    
    public abstract Page<CommonSMSMessage> findAllSmsMessage(Pageable pageable);
    
    
    @Value("${karix-sms.enabled:true}")
    private boolean isSMSMessageEnabled;


    /**
     * Get all the sMSMessages.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<CommonSMSMessage> findAll(Pageable pageable) {
        log.info("Request to get all SMSMessages");
        return findAllSmsMessage(pageable);
    }

    /**
     * Get one sMSMessage by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<CommonSMSMessage> findOne(Long id) {
        log.info("Request to get CommonSMSMessage : {}", id);
        return findOneSmsMessageById(id);
    }

    public void sendOfllineSellerDueDililigenceOtpMessage(Long otpMessageId, SharedSMSMessageRequest smsMessageRequest) {
		Optional<CommonOtpMessage> otpMessage = getOtpMessageById(otpMessageId);
		if (otpMessage.isPresent()) {
			try {
				String otp = sharedRandomUtils.getOtp(otpMessage.get().getOtpSecretKey());
				String plainText = String.format(SharedSMSMessageConstants.UPGRADE_SELLER_DUE_DILIGENCE, otp);
				String maskedOtpText = String.format(SharedSMSMessageConstants.UPGRADE_SELLER_DUE_DILIGENCE, "XXXXXX");
				smsMessageRequest.setText(maskedOtpText);
				sendOtpMessage(smsMessageRequest, SharedSMSMessageConstants.UPGRADE_SELLER_DUE_DILIGENCE_TYPE, otpMessage.get(), plainText);
			} catch (CodeGenerationException e) {
				log.error("error while generating otp {}", e.toString());
			}
		}
	}
    
    public void sendYphubUserPasswordResetSms(CommonOtpMessage otpMessage, SharedSMSMessageRequest smsMessageRequest)
			throws CodeGenerationException {
		String otp = sharedRandomUtils.getOtp(otpMessage.getOtpSecretKey());
        String plainText = String.format(SharedSMSMessageConstants.YPHUB_PASSWORD_RESET_MESSAGE, otp);
        String maskedOtpText = String.format(SharedSMSMessageConstants.YPHUB_PASSWORD_RESET_MESSAGE, "XXXXXX");
        smsMessageRequest.setText(maskedOtpText);

//		smsMessageRequest.setText(String.format(SMSMessageConstants.YPHUB_PASSWORD_RESET_MESSAGE, otp));
        sendOtpMessage(smsMessageRequest, SharedSMSMessageConstants.YPHUB_PASSWORD_RESET_OTP,otpMessage, plainText);
	}

    @Deprecated
    private void sendOtpMessage(SharedSMSMessageRequest smsMessageRequest, String messageType, CommonOtpMessage otpMessage,
                                String plainText) {
        if (!isSMSMessageEnabled) {
            log.info("Karix SMS API is disabled");
            return;
        }
        try {
            CommonSMSMessage smsMessage = saveMessageData(smsMessageRequest, messageType);
            otpMessage.setSMSMessage(smsMessage);
            log.info("SMSMessage for the OTP Message has been saved");
            otpMessage=   saveOtpMessage(otpMessage);
            log.info("SmsMessage saved with ID {}",otpMessage.getId());
            smsMessageRequest.setText(plainText);
            SharedSMSMessageResponse smsMessageResponse = karixMessageService.sendSmsMessage(smsMessageRequest);
            log.info("SMSMessage has been sent");
            saveMessageResponse(smsMessage, smsMessageResponse);

        } catch (SharedSMSRequestNotValidException e) {
            log.error("Error message request data: {}", e.toString());
        }
    }

    private CommonSMSMessage saveMessageData(SharedSMSMessageRequest smsMessageRequest, String messageType) {
        CommonSMSMessage smsMessage = new CommonSMSMessage();
        smsMessage.setMessage(smsMessageRequest.getText());
        smsMessage.setMessageType(messageType);
        smsMessage.setPhoneNumber(smsMessageRequest.getPhoneNumber());
        log.info("Saving SMS Message Data");
        return saveSmsMessage(smsMessage);
    }

    private void saveMessageResponse(CommonSMSMessage smsMessage, SharedSMSMessageResponse smsMessageResponse) {
        smsMessage.setMessageId(smsMessageResponse.getMessageId());
        smsMessage.setResponseStatusCode(smsMessageResponse.getStatusCode());
        smsMessage.setResponseStatus(smsMessageResponse.getStatusInfo());
        smsMessage.setResponseMessage(smsMessageResponse.getResponseMessage());
        smsMessage.setRetryCount(smsMessageResponse.getRetryCount());
        saveSmsMessage(smsMessage);
    }
    
    public void welcomeLetterOtp(Long otpMessageId, SharedSMSMessageRequest smsMessageRequest) throws CodeGenerationException {
		Optional<CommonOtpMessage> otpMessage = getOtpMessageById(otpMessageId);
		if (otpMessage.isPresent()) {
			try {
				String otp = sharedRandomUtils.getOtp(otpMessage.get().getOtpSecretKey());
				String plainText = String.format(SharedSMSMessageConstants.WELCOME_LETTER_MESSAGE, otp);
				String maskedOtpText = String.format(SharedSMSMessageConstants.WELCOME_LETTER_MESSAGE, "XXXXXX");
				smsMessageRequest.setText(maskedOtpText);
				sendOtpMessage(smsMessageRequest, SharedSMSMessageConstants.WELCOME_LETTER_MESSAGE_VALUE, otpMessage.get(), plainText);
			} catch (CodeGenerationException e) {
				log.error("error while generating otp {}", e.toString());
			}
		}
	}
    
    public CommonOtpMessage generateOtpMessage(Long ownerId, OtpMessageOwnerType ownerType, OtpMessagePurpose purpose, String mobileNo, String resendOtpTime) {
        CommonOtpMessage otpMessage = new CommonOtpMessage();
		otpMessage.setOtpSecretKey(sharedRandomUtils.getStringFromSecretKey());
		otpMessage.setOtpToken(sharedRandomUtils.generateOtpToken());
		otpMessage.setOtpValidTill(Instant.now().plusSeconds(Long.valueOf(resendOtpTime)));
		otpMessage.setOwnerType(ownerType);
		otpMessage.setOwnerId(ownerId);
		otpMessage.setPurpose(purpose);
		otpMessage.setMobileNumber(mobileNo);
		otpMessage.setCreatedDate(Instant.now());
	    return saveAndFlushOtpMessage(otpMessage);
	}

    public void sendYPBizUserForgotOTPMessage(Long otpMessageId, SharedSMSMessageRequest smsMessageRequest) {
        Optional<CommonOtpMessage> otpMessage = getOtpMessageById(otpMessageId);
        if (otpMessage.isPresent()) {
            try {
                String otp = sharedRandomUtils.getOtp(otpMessage.get().getOtpSecretKey());
                String plainText = String.format(SharedSMSMessageConstants.YPBIZ_RESET_PASSCODE_OTP, otp);
                String maskedOtpText = String.format(SharedSMSMessageConstants.YPBIZ_RESET_PASSCODE_OTP, "XXXXXX");
                smsMessageRequest.setText(maskedOtpText);
                sendOtpMessage(smsMessageRequest, SharedSMSMessageConstants.YPBIZ_RESET_PASSCODE_OTP_VALUE, otpMessage.get(),
                    plainText);
            } catch (CodeGenerationException e) {
                log.error("error while generating otp {}", e.toString());
            }
        }
    }

	public void sendOTPMessage(Long otpMessageId, SharedSMSMessageRequest smsMessageRequest, String smsContent, String smsContentValue, String... agrs) {
		Optional<CommonOtpMessage> otpMessage = getOtpMessageById(otpMessageId);
		if (otpMessage.isPresent()) {
			try {
				String otp = sharedRandomUtils.getOtp(otpMessage.get().getOtpSecretKey());
				String plainText = String.format(smsContent, agrs, otp);
				String maskedOtpText = String.format(smsContent, agrs, "XXXXXX");

				if(null != agrs && agrs.length == 1) {
					plainText = String.format(smsContent, agrs[0], otp);
					maskedOtpText = String.format(smsContent, agrs[0], "XXXXXX");
				}
				smsMessageRequest.setText(maskedOtpText);
				sendOtpMessage(smsMessageRequest, smsContentValue, otpMessage.get(), plainText);
			} catch (CodeGenerationException e) {
				log.error("error while generating otp {}", e.toString());
			}
		}
	}
	
	private void sendOtpMessage(SharedSMSMessageRequest smsMessageRequest, String messageType, CommonOtpMessage otpMessage,
			String plainText, int retryCount, int timeoutSeconds) {
		if (!isSMSMessageEnabled) {
			log.info("Karix SMS API is disabled");
			return;
		}
		try {
			CommonSMSMessage smsMessage = saveMessageData(smsMessageRequest, messageType);
			otpMessage.setSMSMessage(smsMessage);
			log.info("SMSMessage for the OTP Message has been saved");
			otpMessage=   saveOtpMessage(otpMessage);
			log.info("SmsMessage saved with ID {}",otpMessage.getId());
			smsMessageRequest.setText(plainText);
			SharedSMSMessageResponse smsMessageResponse = karixMessageService.sendSmsMessage(smsMessageRequest, timeoutSeconds, retryCount);
			log.info("SMSMessage has been sent");
			saveMessageResponse(smsMessage, smsMessageResponse);

		} catch (SharedSMSRequestNotValidException e) {
			log.error("Error message request data: {}", e.toString());
		}
}
	
	public void sendErupiVoucherQrValidatationMessage(Long otpMessageId, SharedSMSMessageRequest smsMessageRequest) {
		Optional<CommonOtpMessage> otpMessage = getOtpMessageById(otpMessageId);
		if (otpMessage.isPresent()) {
			try {
				String otp = sharedRandomUtils.getOtp(otpMessage.get().getOtpSecretKey());
				String plainText = String.format(SharedSMSMessageConstants.E_RUPI_QR_VALIDATION_MESSAGE, otp);
				String maskedOtpText = String.format(SharedSMSMessageConstants.E_RUPI_QR_VALIDATION_MESSAGE, "XXXXXX");
				smsMessageRequest.setText(maskedOtpText);
				sendOtpMessage(smsMessageRequest, SharedSMSMessageConstants.E_RUPI_QR_VALIDATION_MESSAGE_VALUE, otpMessage.get(), plainText);
			} catch (CodeGenerationException e) {
				log.error("error while generating otp {}", e.toString());
			}
		}
	}
	 public void welcomeLetterSellerOptOutOtp(Long otpMessageId, SharedSMSMessageRequest smsMessageRequest) throws CodeGenerationException {
			Optional<CommonOtpMessage> otpMessage = getOtpMessageById(otpMessageId);
			if (otpMessage.isPresent()) {
				try {
					String otp = sharedRandomUtils.getOtp(otpMessage.get().getOtpSecretKey());
					String plainText = String.format(SharedSMSMessageConstants.WELCOME_LETTER_OPT_OUT_SELLER, otp);
					String maskedOtpText = String.format(SharedSMSMessageConstants.WELCOME_LETTER_OPT_OUT_SELLER, "XXXXXX");
					smsMessageRequest.setText(maskedOtpText);
					sendOtpMessage(smsMessageRequest, SharedSMSMessageConstants.PS_OPT_OUT_OTP, otpMessage.get(), plainText);
				} catch (CodeGenerationException e) {
					log.error("error while generating otp {}", e.toString());
				}
			}
		}

	 public void sendOtpForTravelCardPdf(Long otpMessageId, SharedSMSMessageRequest smsMessageRequest) throws CodeGenerationException {
			Optional<CommonOtpMessage> otpMessage = getOtpMessageById(otpMessageId);
			if (otpMessage.isPresent()) {
				try {
					String otp = sharedRandomUtils.getOtp(otpMessage.get().getOtpSecretKey());
					String plainText = String.format(SharedSMSMessageConstants.TC_LEAD_PDF_OTP_MESSAGE, otp);
					String maskedOtpText = String.format(SharedSMSMessageConstants.TC_LEAD_PDF_OTP_MESSAGE, "XXXXXX");
					smsMessageRequest.setText(maskedOtpText);
					sendOtpMessage(smsMessageRequest, SharedSMSMessageConstants.TC_LEAD_PDF_OTP_MESSAGE_VALUE, otpMessage.get(), plainText);
				} catch (CodeGenerationException e) {
					log.error("error while generating otp {}", e.toString());
				}
			}
		}
	 
	 public void sendOtpForCcCollection(Long otpMessageId, SharedSMSMessageRequest smsMessageRequest,CommonSmsTemplate commonSmsTemplate) throws CodeGenerationException {
			 log.info("Row id for sms template table is {}", commonSmsTemplate.getId());
			 Optional<CommonOtpMessage> otpMessage = getOtpMessageById(otpMessageId);
			 if (otpMessage.isPresent()) {
				 try {
					 String otp = sharedRandomUtils.getOtp(otpMessage.get().getOtpSecretKey());
					 String plainText = String.format(commonSmsTemplate.getSmsTemplate(), otp);
					 String maskedOtpText = String.format(commonSmsTemplate.getSmsTemplate(), "XXXXXX");
					 smsMessageRequest.setText(maskedOtpText);
					 log.info("plainText: {}",plainText); //logs added for testing
					 sendOtpMessage(smsMessageRequest, PurposeEnum.CC_COLLECTION_LOGIN.name(), otpMessage.get(), plainText);
				 } catch (CodeGenerationException e) {
					 log.error("error while generating otp {}", e.toString());
				 }
			 }
		 }

	 public void sendOtp(Long otpMessageId, SharedSMSMessageRequest smsMessageRequest, PurposeEnum purpose, String applicationName, String hash ) throws CodeGenerationException {
		 Optional<CommonOtpMessage> otpMessage = getOtpMessageById(otpMessageId);
		 if (otpMessage.isPresent()) {
			 try {
				 String otp = sharedRandomUtils.getOtp(otpMessage.get().getOtpSecretKey());
				 String otpToken = otpMessage.get().getOtpToken();
				 String otpId = otpToken.substring(otpMessage.get().getOtpToken().length() - 4);
				 String plainText = String.format(SharedSMSMessageConstants.INWARD_SMS, otp, applicationName, otpId, hash);
				 String maskedOtpText = String.format(SharedSMSMessageConstants.INWARD_SMS, "XXXXXX", applicationName, "XXXX", hash);
//				 String plainText = String.format(SharedSMSMessageConstants.YPNXT_ANDROID_REGISTRATION_OTP, otp, otpToken ,"yY37JrFTvsE");
//				 String maskedOtpText = String.format(SharedSMSMessageConstants.YPNXT_ANDROID_REGISTRATION_OTP, "XXXXXX", "XXXX" ,"yY37JrFTvsE");
//		         smsMessageService.sendMessageViaShared(smsMessageRequest, SharedSMSMessageConstants.YPNXT_ANDROID_REGISTRATION_OTP_VALUE);
				 smsMessageRequest.setText(maskedOtpText);
				 sendOtpMessage(smsMessageRequest, purpose.name(), otpMessage.get(), plainText);
			 } catch (CodeGenerationException e) {
				 log.error("error while generating otp {}", e.toString());
			 }
		 }
	 }

	
}
