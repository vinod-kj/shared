package com.ybl.ypp.shared.common.logging;

import org.springframework.beans.factory.annotation.Autowired;

//import com.ybl.ypp.DataMaskingUsingFunction;
import com.ybl.ypp.shared.service.DataMaskingUsingFunctionShared;

public class LoggerFactory {
	
	
	//private static final DataMaskingUsingFunction instance = new DataMaskingUsingFunction();
	private static final DataMaskingUsingFunctionShared instance = new DataMaskingUsingFunctionShared();

    // private constructor to avoid client applications using the constructor
    private LoggerFactory(){}

   // public static DataMaskingUsingFunction getInstance() {
     //   return instance;
    //}
    
    public static DataMaskingUsingFunctionShared getInstance() {
    	return instance;
    }

  public static Logger getLogger(String name) {
	 // return new LoggerBase(org.slf4j.LoggerFactory.getLogger(name),new DataMaskingUsingFunction());
    return new LoggerBase(org.slf4j.LoggerFactory.getLogger(name),getInstance());
  }

  public static Logger getLogger(Class<?> clazz) {
	//  return new LoggerBase(org.slf4j.LoggerFactory.getLogger(clazz),new DataMaskingUsingFunction());
    return new LoggerBase(org.slf4j.LoggerFactory.getLogger(clazz),getInstance());
  }
}
