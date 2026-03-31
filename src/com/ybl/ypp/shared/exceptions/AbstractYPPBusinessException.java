package com.ybl.ypp.shared.exceptions;
import org.zalando.problem.AbstractThrowableProblem;
import org.zalando.problem.Status;
import org.zalando.problem.StatusType;
import org.zalando.problem.ThrowableProblem;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Nullable;

import com.ybl.ypp.shared.constants.Constants;
import com.ybl.ypp.shared.util.RequestJsonSanitizer;

public abstract class AbstractYPPBusinessException extends AbstractThrowableProblem {

		public AbstractYPPBusinessException(URI type, String defaultMessage, Status status, 
                String entityName, String errorKey, String casuse,Map<String, Object> alertParameters)
		{
			super(type, defaultMessage, Status.BAD_REQUEST, null, null, null,alertParameters);			
		}		
}
