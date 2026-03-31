package com.ybl.ypp.shared.common.logging;

//import com.ybl.ypp.DataMaskingUsingFunction;
import com.ybl.ypp.shared.service.DataMaskingUsingFunctionShared;

public class LoggerBase extends Slf4jLoggerWrapperImpl implements Logger {
	/*LoggerBase(org.slf4j.Logger log,DataMaskingUsingFunction getMaskingUtil) {
    this.log = log;
    this.getMaskingUtil = getMaskingUtil;
  }*/
  
  LoggerBase(org.slf4j.Logger log,DataMaskingUsingFunctionShared getMaskingUtil) {
	    this.log = log;
	    this.getMaskingUtil = getMaskingUtil;
	  }

  @Override
  public org.slf4j.Logger getLogger() {
    return this.log;
  }
  
 /* @Override
  public DataMaskingUsingFunction getMaskingUtil() {
	return this.getMaskingUtil;
	  
  }*/
  
  @Override
  public DataMaskingUsingFunctionShared getMaskingUtil() {
	return this.getMaskingUtil;
	  
  }
}
