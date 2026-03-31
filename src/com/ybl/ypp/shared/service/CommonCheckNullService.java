package com.ybl.ypp.shared.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Objects;
import org.apache.commons.lang3.reflect.FieldUtils;

import org.springframework.stereotype.Service;

@Service
public class CommonCheckNullService {
	
	private final static Logger log = LoggerFactory.getLogger(CommonCheckNullService.class);

	
    public static boolean allNull(Object target) {

    	log.info("inside allNull function of CommonCheckNullService");
        return Arrays.stream(target.getClass()
                        .getDeclaredFields())
                .peek(f -> f.setAccessible(true))
                .map(f -> getFieldValue(f, target))
                .allMatch(Objects::isNull);
    }
    
    //to solve extended class problem
    public static boolean allNullWithSuperclass(Object target) {
        log.info("inside allNull function of CommonCheckNullService");
        return Arrays.stream(FieldUtils.getAllFields(target.getClass()))
                .peek(f -> f.setAccessible(true))
                .map(f -> getFieldValue(f, target))
                .allMatch(Objects::isNull);
    }

    private static Object getFieldValue(Field field, Object target) {
        try {
        	if(!"serialVersionUID".equals(field.getName()))
            return field.get(target);
        
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
		return null;
		
    }

}
