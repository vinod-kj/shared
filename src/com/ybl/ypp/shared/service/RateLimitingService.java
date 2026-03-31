package com.ybl.ypp.shared.service;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.redisson.api.RedissonClient;
import org.redisson.api.RBucket;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class RateLimitingService {

	private final Logger log = LoggerFactory.getLogger(RateLimitingService.class);

	private final RedissonClient redissonClient;

	public RateLimitingService(RedissonClient redissonClient) {
		this.redissonClient = redissonClient;
	}
	public boolean trySetBucket(String key, long timeToLive, TimeUnit timeUnit) {
		// if key is not present it'll set the key and return true, otherwise false
		try {
			return redissonClient.getBucket(key).trySet("present", timeToLive, timeUnit);
		} catch (Exception e) {
			log.error("Exception in putBucketIfAbsent: {}", e.getMessage(), e);
		}
		return true;
	}

	public void deleteBucket(String key) {
		try {
			redissonClient.getBucket(key).delete();
		} catch (Exception e) {
			log.error("Exception in deleteBucket: {}", e.getMessage(), e);
		}
	}

	public void removeKeysFromRequestContext(Set<String> rateLimitingKeys) {
		log.debug("Inside removeKeysFromRequestContext");
		if (rateLimitingKeys == null)
			return;
		for (String key : rateLimitingKeys) {
			deleteBucket(key);
		}
	}

	public void addKeyToRequestContext(Set<String> rateLimitingKeys, String key) {
		if (null != rateLimitingKeys) {
			rateLimitingKeys.add(key);
			return;
		}
	}

	public boolean existByKey(Set<String> rateLimitingKeys, String key, Integer ttl) {
		if (!trySetBucket(key, ttl, TimeUnit.SECONDS))
			return true;
		addKeyToRequestContext(rateLimitingKeys, key);
		return false;
	}

	public boolean checkToken(String key) {
		try {
			return redissonClient.getBucket(key).isExists();
		} catch (Exception e) {
			log.error("Exception in checkToken: {}", e.getMessage(), e);
		}
		return false;
	}
	
	public boolean trySetBucketWithValue(String key, String value, long timeToLive, TimeUnit timeUnit) {
		// if key is not present it'll set the key and return true, otherwise false
		try {
	        return redissonClient.getBucket(key).trySet(value, timeToLive, timeUnit);
		} catch(Exception e) {
			log.error("Exception in putBucketIfAbsent: {}", e.getMessage(), e);
		}
		return true;
	}
	
	public String getValueForKey(String key) {
		try {
			RBucket<Object> bucket = redissonClient.getBucket(key);
			if (bucket != null && null != bucket.get()) {
				return bucket.get().toString();
			}
		}catch(Exception e) {
			log.error("Exception in checkToken: {}", e.getMessage(), e);
		}
		return null;
	}
	
}
