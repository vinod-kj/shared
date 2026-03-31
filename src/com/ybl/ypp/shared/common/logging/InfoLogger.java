package com.ybl.ypp.shared.common.logging;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;

import com.ybl.ypp.shared.service.DataMaskingUsingFunctionShared;

public interface InfoLogger extends LoggerSupport {
    

	default void infoCustom(String[] keys, String message, Object... variables) throws IOException {
		//if keys and variable are not empty then call masking
		//String sensitiveData=getMaskingUtil().maskMessage(keys, variables);
		Object[] sensitiveData = getMaskingUtil().maskMessage(keys, variables);
		this.getLogger().info(message, sensitiveData);
	}
	
	default void infoCustom( Object sensitiveJsonData,String message) {
		Object sensitiveData =  getMaskingUtil().maskObjectJson(sensitiveJsonData);
		this.getLogger().info(message, sensitiveData);
	}
	
	default void infoCustom(String jsonStr,String message, Object... keys) {
		Object sensitiveData =  getMaskingUtil().customJsonMasking(jsonStr,keys);
		this.getLogger().info(message, sensitiveData);
	}
	default void infoCustomComplex(String jsonStr,String message, String... keys) {
		Object sensitiveData =  getMaskingUtil().maskSensitiveFieldsJsonComplex(jsonStr, keys);
		this.getLogger().info(message, sensitiveData);
	}
	
//	default void infoCustomComplex(String jsonStr,String message, String... keys) {
//		Object sensitiveData =  getMaskingUtil().maskSensitiveFieldsJsonComplex(jsonStr, keys);
//		this.getLogger().info(message, sensitiveData);
//	}
	//public void info(String marker, Object... objects ) ;
	
	/*default void info(String message, UUID jobId, String operation) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
     String d = dataMaskingUsingFunction.maskMessage("Pan", message);
    this.doLogInfo(message, strJobId, operation, null, null);
    removeJobMDC();
  }
  
  default void info(String message, UUID jobId, String operation, Throwable t) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogInfo(message, strJobId, operation, null, null, t);
    removeJobMDC();
  }

  default void info(String message, UUID jobId, String operation, String itemId) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogInfo(message, strJobId, operation, itemId, null);
    removeJobMDC();
  }

  default void info(String message, UUID jobId, String operation, String itemId, Throwable t) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogInfo(message, strJobId, operation, itemId, null, t);
    removeJobMDC();
  }

  default void info(String message, UUID jobId, String operation, String itemId, String itemType) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogInfo(message, strJobId, operation, itemId, itemType);
    removeJobMDC();
  }

  default void info(String message, UUID jobId, String operation, String itemId, String itemType, Throwable t) {
    String strJobId = Optional.ofNullable(jobId).filter(id -> (null != id)).map(id -> id.toString()).orElse("");
    this.doLogInfo(message, strJobId, operation, itemId, itemType, t);
    removeJobMDC();
  }

  private void doLogInfo(String message, String jobId, String operation, String itemId, String itemType) {
    putMDC(jobId, operation, itemId, itemType);
    this.getLogger().info(message);
  }

  private void doLogInfo(String message, String jobId, String operation, String itemId, String itemType, Throwable t) {
    putMDC(jobId, operation, itemId, itemType);
    this.getLogger().info(message, t);
  }*/
}
