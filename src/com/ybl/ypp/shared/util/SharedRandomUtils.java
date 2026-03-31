package com.ybl.ypp.shared.util;

import dev.samstevens.totp.exceptions.CodeGenerationException;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;

@Service
public abstract class SharedRandomUtils {

	public abstract String getClientIp(HttpServletRequest request);

	public abstract String getOtp(String request) throws CodeGenerationException;

	public abstract boolean verifyOtp(String key, String otp, int expiryTime);

	public abstract String getStringFromSecretKey();

	public abstract String generateOtpToken();
}
