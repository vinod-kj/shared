package com.ybl.ypp.shared.util;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.spec.PKCS8EncodedKeySpec;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.crypto.Cipher;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import com.ybl.ypp.shared.enumeration.LimitOwnerType;

import dev.samstevens.totp.code.DefaultCodeGenerator;
import dev.samstevens.totp.code.DefaultCodeVerifier;
import dev.samstevens.totp.exceptions.CodeGenerationException;
import dev.samstevens.totp.exceptions.TimeProviderException;
import dev.samstevens.totp.secret.DefaultSecretGenerator;
import dev.samstevens.totp.time.SystemTimeProvider;
import dev.samstevens.totp.time.TimeProvider;

/**
 * Utility class for generating random Strings.
 */
public final class RandomUtil {

    private static final int DEF_COUNT = 20;

    private static final SecureRandom SECURE_RANDOM;

    private static final Logger log = LoggerFactory.getLogger(RandomUtil.class);

    static {
        SECURE_RANDOM = new SecureRandom();
        SECURE_RANDOM.nextBytes(new byte[64]);
    }

    private RandomUtil() {
    }

    public static String getClientIp(HttpServletRequest request) {
        String remoteAddr = "";
        if (request != null) {
            remoteAddr = request.getHeader("X-FORWARDED-FOR");
            if (remoteAddr == null || remoteAddr.isEmpty()) {
            	remoteAddr = request.getHeader("x-forwarded-for");
            }
            if (remoteAddr == null || remoteAddr.isEmpty()) {
            	remoteAddr = request.getHeader("X-Forwared-For");
            }
            if (remoteAddr == null || "".equals(remoteAddr)) {
                remoteAddr = request.getRemoteAddr();
            }
            List<String> ips = Arrays.asList(remoteAddr.split(", "));
            remoteAddr = ips.size()>1 ? ips.get(ips.size()-2) : remoteAddr;
        }
        MDC.put("client_ip", remoteAddr);
        log.info("Client IP: {}",remoteAddr);
        return remoteAddr;
    }

    private static String generateRandomAlphanumericString() {
        return RandomStringUtils.random(DEF_COUNT, 0, 0, true, true, null, SECURE_RANDOM);
    }

    /**
     * Generate a password.
     *
     * @return the generated password.
     */
    public static String generatePassword() {
        return generateRandomAlphanumericString();
    }

    public static Date getExpiryTime(Integer time, ChronoUnit unit) {
        return Date.from(Instant.now().plus(time, unit));
    }
    
    /**
     * Generate an activation key.
     *
     * @return the generated activation key.
     */
    public static String generateActivationKey() {
        return generateRandomAlphanumericString();
    }

    /**
     * Generate a reset key.
     *
     * @return the generated reset key.
     */
    public static String generateResetKey() {
        return generateRandomAlphanumericString();
    }

	public static String getClientUserAgent(HttpServletRequest request) {
		String userAgent = "";
		if (request != null) {
			userAgent = request.getHeader("User-Agent");
		}
		if(!StringUtils.isEmpty(userAgent)) {
			return StringUtils.substring(userAgent, 0, 900);
		}

		return userAgent;
	}

    public static PrivateKey getPrivateKey(String privateKey) {
		PrivateKey key = null;
		try {
		    PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(Base64.decodeBase64(privateKey.getBytes()));
		    KeyFactory keyFactory = KeyFactory.getInstance("RSA");
		    key = keyFactory.generatePrivate(keySpec);
        } catch (Exception e) {
		    log.error("Private Key Exception ", e);
        }
		return key;
	}

    public static byte[] getSHA(String input) throws NoSuchAlgorithmException {
        // Static getInstance method is called with hashing SHA
        MessageDigest md = MessageDigest.getInstance("SHA-256");
 
        // digest() method called
        // to calculate message digest of an input
        // and return array of byte
        return md.digest(input.getBytes(StandardCharsets.UTF_8));
    }
    
    public static String rsaDecrypt(byte[] encrypted, PrivateKey key) {
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(Cipher.DECRYPT_MODE, key);
            return new String(cipher.doFinal(encrypted));
        } catch (Exception e) {
            log.error("RSA Decrypt Exception ", e);
        }
        return null;
    }
    
    public static String getOtp(String key) throws CodeGenerationException {
        TimeProvider timeProvider = new SystemTimeProvider();
        DefaultCodeGenerator codeGenerator = new DefaultCodeGenerator();
        return codeGenerator.generate(key, Math.floorDiv(timeProvider.getTime(), 1));
    }

    public static String getStringFromSecretKey() {
        return new DefaultSecretGenerator(64).generate();
    }
    public static String generateOtpToken() {
        return generateRandomAlphanumericString(64);
    }
    private static String generateRandomAlphanumericString(int defCount) {
        return RandomStringUtils.random(defCount, 0, 0, true, true, null, SECURE_RANDOM);
    }
    public static boolean verifyOtp(String key, String otp, int expiryTime) {
        DefaultCodeGenerator codeGenerator = new DefaultCodeGenerator();
        TimeProvider timeProvider = new SystemTimeProvider();
        DefaultCodeVerifier verifier = new DefaultCodeVerifier(codeGenerator, timeProvider);
        verifier.setTimePeriod(1);
        verifier.setAllowedTimePeriodDiscrepancy(expiryTime);
        return verifier.isValidCode(key, otp);
    }

	public static boolean isValidPassword(String password) {
    	// Regex to check valid password.
    	String regex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$";
    	Pattern p = Pattern.compile(regex);
    	if (password == null) {
    		return false;
    	}
    	Matcher m = p.matcher(password);
    	return m.matches();
    }
	
	  
	 // Java method to create SHA-25 checksum
	    public static String getSHA256Hash(String data) throws Exception {
	    	MessageDigest digest = MessageDigest.getInstance("SHA-256");
	    	byte[] hash = digest.digest(data.getBytes("UTF-8"));
	    	return bytesToHex(hash); // make it printable
	    }
	    
	    public static boolean validateChecksum(String data,String checksum) {
			try {
				String checksumToMatch = getSHA256Hash(data);
				if (null != checksum && checksum.equals(checksumToMatch)) {
					return true;
				}
			} catch (Exception e) {
				log.error("Exception in validateChecksum: {}", e.getMessage(), e);
			}
			return false;

		}
	    
	    public static String bytesToHex(byte[] hash) {
	        StringBuilder hexString = new StringBuilder(2 * hash.length);
	        for (int i = 0; i < hash.length; i++) {
	            String hex = Integer.toHexString(0xff & hash[i]);
	            if (hex.length() == 1) {
	                hexString.append('0');
	            }
	            hexString.append(hex);
	        }
	        return hexString.toString();
	    }
	    
		public static String getLimitReconTxnOwnerTypeString(LimitOwnerType ownerType) {
			switch (ownerType) {
	    		case PARTNER_CLIENT: return "CL";
	    		case PA_PARTNER_REFUND: return "AR";
	    		case PA_PARTNER_COMM: return "AC";
	    		case PARTNER_MERCHANT: return "PM";
	    		case PARTNER_SELLER: return "PS";
	    		case PARTNER_CONSUMER: return "CN";
	    		case CUSTOMER_ENGAGEMENT: return "CE";
	    		case YES_PAY_NEXT: return "YPN";
	    		default: break;
				}
				return "LM";
			}

}
