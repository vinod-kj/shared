package com.ybl.ypp.shared.service.email;

import com.ybl.ypp.shared.domain.CommonDynamicUrls;
import com.ybl.ypp.shared.domain.CommonEmailOtpMessage;
import com.ybl.ypp.shared.enumeration.DynamicUrlOwnerTypeEnum;
import com.ybl.ypp.shared.enumeration.DynamicUrlPurposeEnum;
import com.ybl.ypp.shared.util.SharedRandomUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Arrays;

@Service
@Transactional
public abstract class SharedEmailOtpMessageService {

	private final Logger log = LoggerFactory.getLogger(SharedEmailOtpMessageService.class);
    
	@Autowired
    private  SharedMailService mailService;

	@Autowired
	private SharedRandomUtils sharedRandomUtils;
	
    public abstract CommonEmailOtpMessage saveAndFlushOtpMessage(CommonEmailOtpMessage otpMessage);


	@Autowired
	private Environment env;

    public SharedEmailOtpMessageService() {
		
	}
    
    public CommonEmailOtpMessage generateOtpMessageForWelcomeLetter(String ip,String emailId, CommonDynamicUrls dynamicUrl, String resendOtpTime, DynamicUrlPurposeEnum purpose) {
        CommonEmailOtpMessage otpMessage = new CommonEmailOtpMessage();
		otpMessage.setOtpSecretKey(sharedRandomUtils.getStringFromSecretKey());
		otpMessage.setOtpToken(sharedRandomUtils.generateOtpToken());
		otpMessage.setOtpValidTill(Instant.now().plusSeconds(Long.valueOf(resendOtpTime)));
		otpMessage.setEmailId(emailId);
		otpMessage.setIp(ip);
		otpMessage.setCreatedDate(Instant.now());
		otpMessage.setFailCount(0);
		otpMessage.setResendCount(0);
		otpMessage.setIsVerified(false);
		otpMessage.setOwnerType(DynamicUrlOwnerTypeEnum.DYNAMIC_URL);
		otpMessage.setPurpose(purpose);
		otpMessage.setOwnerId(dynamicUrl.getId());
	    return saveAndFlushOtpMessage(otpMessage);
	}
    
   

    public void sendOtpThroughMail(String userName,String otp) {
		StringBuilder sb = new StringBuilder();
		sb.append("Dear "+userName+","+"<br><br>");
		sb.append(otp +" is your One-Time Password (OTP) for updating your Email ID on YES PAY NEXT app. <br>");
		sb.append("<br><br>");
		sb.append("Regards,<br>");
		sb.append("YES Bank.");
		boolean uatProfile = Arrays.asList(env.getActiveProfiles()).contains("uat");
		log.debug("active profile for update email is {}",env.getActiveProfiles());
		String subject = uatProfile ? "[UAT]-" : "";
		subject = subject +  "YES PAY NEXT OTP validation for Email ID ";
		this.mailService.sendEmail(userName, subject, sb.toString(), false, true);
	}

    public void sendOtpThroughMail(String email, String userName,String otp) {
		StringBuilder sb = new StringBuilder();
		sb.append("Dear "+userName+","+"<br><br>");
		sb.append(otp +" is your One-Time Password (OTP) for updating your Email ID on YES PAY NEXT app. <br>");
		sb.append("<br>");
		sb.append("Regards<br>");
		sb.append("Yes Bank Ltd.");
		boolean uatProfile = Arrays.asList(env.getActiveProfiles()).contains("uat");
		log.debug("active profile for update email is {}",env.getActiveProfiles());
		String subject = uatProfile ? "[UAT]-" : "";
		subject = subject +  "YES PAY NEXT OTP validation for Email ID ";
		this.mailService.sendEmail(email, subject, sb.toString(), false, true);
	}
    
    public void sendOtpThroughMailWelcomeLetter(String email, String otp) {
		StringBuilder sb = new StringBuilder();
		sb.append("Dear "+"Merchant"+","+"<br><br>");
		sb.append(otp +" is the OTP to access your welcome letter on YES PAY HUB Portal. <br>");
		sb.append("<br>");
		sb.append("Regards<br>");
		sb.append("YES BANK LTD");
		boolean uatProfile = Arrays.asList(env.getActiveProfiles()).contains("uat");
		log.debug("active profile for update email is {}",env.getActiveProfiles());
		String subject = uatProfile ? "[UAT]-" : "";
		subject = subject +  "YES PAY HUB OTP validation for Email ID ";
		this.mailService.sendEmail(email, subject, sb.toString(), false, true);
	}
    
    public void sendOtpThroughMailForPsOptOut(String email, String otp) {
		StringBuilder sb = new StringBuilder();
		sb.append(otp +" is the OTP for opting out of UPI QR services. Do NOT disclose it to anyone. – YES BANK LTD <br>");
		boolean uatProfile = Arrays.asList(env.getActiveProfiles()).contains("uat");
		log.debug("active profile for update email is {}",env.getActiveProfiles());
		String subject = uatProfile ? "[UAT]-" : "";
		subject = subject +  "YES PAY HUB OTP validation for Email ID ";
		this.mailService.sendEmail(email, subject, sb.toString(), false, true);
	}

	
}
