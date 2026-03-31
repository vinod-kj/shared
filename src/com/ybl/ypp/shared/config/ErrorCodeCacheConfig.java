package com.ybl.ypp.shared.config;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ErrorCodeCacheConfig {
    @Bean("errorCodeKeyGenerator")
    public KeyGenerator keyGenerator() {
        return new ErrorCodeKeyGenerator();
    }
}
