package com.ybl.ypp.shared.service;

import java.util.Collections;
import java.util.Enumeration;
import java.util.ResourceBundle;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DataMaskingUtils {

	private final static Logger log = LoggerFactory.getLogger(DataMaskingUtils.class);

	private static  ResourceBundle rdCustom ;

	private static final Boolean bundleLoaded =false;

	private static ResourceBundle getRdCustom() {
		if(rdCustom != null) {
			return rdCustom;
		}
		synchronized(bundleLoaded) {
			try {
				rdCustom  = ResourceBundle.getBundle("masking");
				return rdCustom;
			}catch(Exception e) {
				log.error("Exception ", e);
			}
		}
		return new DummyResourceBundle();
	}

	public static String maskString(String value, String maskingPatternKey) {
		// ResourceBundle rdCustom = ResourceBundle.getBundle("masking");
		if(StringUtils.isNotBlank(value) && StringUtils.isNotBlank(maskingPatternKey) ) {
			String maskingReg = getRdCustom().getString(maskingPatternKey.toUpperCase());
			if( StringUtils.isNotBlank(maskingReg)) {
				return value.replaceAll(maskingReg, "*");
			}
		}
		return value;
	}

	private static class DummyResourceBundle extends ResourceBundle {
		private static final String OBJECT = "";
		private static final Enumeration<String> ENUMERATION = Collections.emptyEnumeration();

		@Override
		protected Object handleGetObject(String key) {
			return OBJECT;
		}

		@Override
		public Enumeration<String> getKeys() {
			return ENUMERATION;
		}

	}
}
