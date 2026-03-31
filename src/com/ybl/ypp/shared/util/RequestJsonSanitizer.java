package com.ybl.ypp.shared.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ybl.ypp.shared.constants.Constants;
import com.ybl.ypp.web.rest.errors.BadRequestAlertException;

public class RequestJsonSanitizer {

	private final static Logger log = LoggerFactory.getLogger(RequestJsonSanitizer.class);

	public static final <T> T parseJson(String jsonStr, Class<T> klass) throws Exception {
		try {
			log.debug("Validate duplicated properties in request");
			ObjectMapper mapper = new ObjectMapper();
			mapper.enable(JsonParser.Feature.STRICT_DUPLICATE_DETECTION);
			return mapper.readValue(jsonStr, klass);
		} catch (Exception e) {
			if (null != e && null != e.getMessage() && e.getMessage().startsWith(Constants.DUPLICATE_FIELD)) {
				// throw new BadRequestAlertException(e.getMessage(), e);
				throw new BadRequestAlertException(e.getMessage(), null, "Duplicate field");
			} else {
				throw e;
			}
		}
	}
}
