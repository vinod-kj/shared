package com.ybl.ypp.shared.service;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.TimeUnit;
import java.util.*;
import javax.servlet.http.HttpServletRequest;

import org.redisson.api.RedissonClient;
import org.redisson.api.RBucket;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.apache.commons.lang3.StringUtils;

import com.ybl.ypp.service.util.DateUtil;
import com.ybl.ypp.repository.ParameterManagementRepository;
import com.ybl.ypp.shared.enumeration.ParameterManagementEnum;



@Service
public class YpnxtSessionCoolingService {
	
	private final Logger log = LoggerFactory.getLogger(YpnxtSessionCoolingService.class);

	private final RedissonClient redissonClient;
	
	private final String redisKeyPrefix = "YPNXT";
	
	private volatile long userSessionInactivityInMinutes;
    private volatile String apiBypassListString;
    private volatile Set<String> apiBypassApis = Collections.emptySet();


    private final ParameterManagementRepository parameterManagementRepository;
    
    public YpnxtSessionCoolingService(
            RedissonClient redissonClient,
            ParameterManagementRepository parameterManagementRepository) {

        this.redissonClient = redissonClient;
        this.parameterManagementRepository = parameterManagementRepository;
    }
	
	public boolean createSessionExpiry(String mobileNumber) {
	    try {
	        RBucket<String> bucket = redissonClient.getBucket(redisKeyPrefix+mobileNumber);
	        Instant now = Instant.now();

	            Instant newExpiry = now.plus(userSessionInactivityInMinutes, ChronoUnit.MINUTES);
	            bucket.set(String.valueOf(newExpiry.toEpochMilli()), userSessionInactivityInMinutes + 2L, TimeUnit.MINUTES);
	            log.info(" setting inactivity expiry for new jwt {}, for number: {}", convertInstantToIst(newExpiry) , mobileNumber);
	            return true;


	    } catch (Exception e) {
	        log.error("Error in extending {}: {}", mobileNumber, e.getMessage(), e);
	    }

	    return false;
	}

	
	public boolean checkAndExtend(String mobileNumber) {
	    try {
            log.info("Inside check session activity");
      

	        String key = redisKeyPrefix+mobileNumber;
	        RBucket<String> bucket = redissonClient.getBucket(key);
	        String storedTime = bucket.get();
	        Instant now = Instant.now();

            HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
            if (request != null) {
            	if (apiBypassApis.contains(request.getRequestURI())) {
                	Instant newExpiry = now.plus(userSessionInactivityInMinutes, ChronoUnit.MINUTES);
        	        bucket.set(String.valueOf(newExpiry.toEpochMilli()), userSessionInactivityInMinutes+2L, TimeUnit.MINUTES);
        	        log.info("Cooldown extending till {} , for bypass api {}", convertInstantToIst(newExpiry), key);
        	        return true;
                } 
            }
            
            if (storedTime == null) {
	            log.info("Session key not found {}", key);
	            return false;
	        }

	        Instant expiry = Instant.ofEpochMilli(Long.parseLong(storedTime));

	        if (now.isAfter(expiry)) {
	            log.info("Maximum Inactivity Reached {},  (expired at {})", key, convertInstantToIst(expiry));
	            return false; 
	        }

	        Instant newExpiry = now.plus(userSessionInactivityInMinutes, ChronoUnit.MINUTES);
	        bucket.set(String.valueOf(newExpiry.toEpochMilli()), userSessionInactivityInMinutes+2L, TimeUnit.MINUTES);
	        log.info("Cooldown extending till {} , for {}", convertInstantToIst(newExpiry), key);
	        return true;

	    } catch (Exception e) {
	        log.error("Error in checkAndExtend for {}: {}", mobileNumber, e.getMessage(), e);
	    }

	    return false;
	}
	
	public String convertInstantToIst(Instant date) {
		if (date == null)
			return null;
		ZoneId india = ZoneId.of("Asia/Kolkata");
		ZonedDateTime zonedDateTime = date.atZone(india);
		DateTimeFormatter dtf = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
		return zonedDateTime.truncatedTo(ChronoUnit.SECONDS).format(dtf);
	}

	public void refreshSessionParameters() {
		this.userSessionInactivityInMinutes = Long.parseLong(parameterManagementRepository
				.findByName(ParameterManagementEnum.YPNXT_USER_INACTIVITY_TIME.name()).getValue());

		this.apiBypassListString = parameterManagementRepository
				.findByName(ParameterManagementEnum.YPNXT_EXCEPTIONAL_ACTIVITIES.name()).getValue();
		this.apiBypassApis = StringUtils.isBlank(apiBypassListString) ? Collections.emptySet()
				: new HashSet<>(Arrays.asList(apiBypassListString.split("\\s*,\\s*")));

		log.info("Shared parameters refreshed: inactivity={} mins, bypass={}", userSessionInactivityInMinutes,
				apiBypassListString);

	}
	

}
