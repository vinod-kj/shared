package com.ybl.ypp.shared.config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.util.StringUtils;

import java.lang.reflect.Method;

public class ErrorCodeKeyGenerator implements KeyGenerator {
    private final Logger log = LoggerFactory.getLogger(ErrorCodeKeyGenerator.class);
    @Override
    public Object generate(Object target, Method method, Object... params) {
        String cacheKey = null;
        cacheKey = StringUtils.arrayToDelimitedString(params, com.ybl.ypp.shared.constants.Constants.HYPHEN);
        log.debug("cacheKey: {}",cacheKey);
        return cacheKey;
    }
}
