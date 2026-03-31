package com.ybl.ypp.shared.common.logging;

import org.slf4j.Marker;

//import com.ybl.ypp.DataMaskingUsingFunction;
import com.ybl.ypp.shared.service.DataMaskingUsingFunctionShared;

public class Slf4jLoggerWrapperImpl {
  protected org.slf4j.Logger log;
 // protected DataMaskingUsingFunction getMaskingUtil;
  protected DataMaskingUsingFunctionShared getMaskingUtil;

  /**
   * {@link Slf4jLoggerWrapper#getName()} 
   */
  public String getName() {
    return this.log.getName();
  }

  /**
   * {@link Slf4jLoggerWrapper#isTraceEnabled()} 
   */
  public boolean isTraceEnabled() {
    return this.isTraceEnabled();
  }

  /**
   * {@link Slf4jLoggerWrapper#trace(String)} 
   */
  public void trace(String msg) {
    this.log.trace(msg);
  }

  /**
   * {@link Slf4jLoggerWrapper#trace(String, Object)} 
   */
  public void trace(String format, Object arg) {
    this.log.trace(format, arg);
  }

  /**
   * {@link Slf4jLoggerWrapper#trace(String, Object, Object)} 
   */
  public void trace(String format, Object arg1, Object arg2) {
    this.log.trace(format, arg1, arg2);
  }

  /**
   * {@link Slf4jLoggerWrapper#trace(String, Object...)} 
   */
  public void trace(String format, Object... arguments) {
    this.log.trace(format, arguments);
  }

  /**
   * {@link Slf4jLoggerWrapper#trace(String, Throwable)} 
   */
  public void trace(String msg, Throwable t) {
    this.trace(msg, t);
  }

  /**
   * {@link Slf4jLoggerWrapper#isTraceEnabled(Marker)} 
   */
  public boolean isTraceEnabled(Marker marker) {
    return this.log.isTraceEnabled(marker);
  }

  /**
   * {@link Slf4jLoggerWrapper#trace(Marker, String)} 
   */
  public void trace(Marker marker, String msg) {
    this.log.trace(marker, msg);
  }

  /**
   * {@link Slf4jLoggerWrapper#trace(Marker, String, Object)} 
   */
  public void trace(Marker marker, String format, Object arg) {
    this.log.trace(marker, format, arg);
  }

  /**
   * {@link Slf4jLoggerWrapper#trace(Marker, String, Object, Object)} 
   */
  public void trace(Marker marker, String format, Object arg1, Object arg2) {
    this.log.trace(marker, format, arg1, arg2);
  }

  /**
   * {@link Slf4jLoggerWrapper#trace(Marker, String, Object...)} 
   */
  public void trace(Marker marker, String format, Object... argArray) {
    this.log.trace(marker, format, argArray);
  }

  /**
   * {@link Slf4jLoggerWrapper#trace(Marker, String)} 
   */
  public void trace(Marker marker, String msg, Throwable t) {
    this.log.trace(marker, msg, t);
  }

  /**
   * {@link Slf4jLoggerWrapper#isDebugEnabled()} 
   */
  public boolean isDebugEnabled() {
    return this.log.isDebugEnabled();
  };

  /**
   * {@link Slf4jLoggerWrapper#debug(String)} 
   */
  public void debug(String msg) {
    this.log.debug(msg);
  }

  /**
   * {@link Slf4jLoggerWrapper#debug(String, Object)} 
   */
  public void debug(String format, Object arg) {
    this.log.debug(format, arg);
  }

  /**
   * {@link Slf4jLoggerWrapper#debug(String, Object, Object)} 
   */
  public void debug(String format, Object arg1, Object arg2) {
    this.log.debug(format, arg1, arg2);
  }

  /**
   * {@link Slf4jLoggerWrapper#debug(String, Object...)} 
   */
  public void debug(String format, Object... arguments) {
	  try {
		  String result= this.getMaskingUtil.info(format, arguments);
		  //this.log.debug(format, arguments);
		  this.log.debug(result);
	  } catch (Exception e) {
		  log.error("Exception:", e);
		  this.log.debug(format,arguments);
	  }
  }

  /**
   * {@link Slf4jLoggerWrapper#debug(String, Throwable)} 
   */
  public void debug(String msg, Throwable t) {
    this.log.debug(msg, t);
  }

  /**
   * {@link Slf4jLoggerWrapper#isDebugEnabled(Marker)} 
   */
  public boolean isDebugEnabled(Marker marker) {
    return this.log.isDebugEnabled(marker);
  }

  /**
   * {@link Slf4jLoggerWrapper#debug(Marker, String)} 
   */
  public void debug(Marker marker, String msg) {
    this.log.debug(marker, msg);
  }

  /**
   * {@link Slf4jLoggerWrapper#debug(Marker, String, Object)} 
   */
  public void debug(Marker marker, String format, Object arg) {
    this.log.debug(marker, format, arg);
  }

  /**
   * {@link Slf4jLoggerWrapper#debug(Marker, String, Object, Object)} 
   */
  public void debug(Marker marker, String format, Object arg1, Object arg2) {
    this.log.debug(marker, format, arg1, arg2);
  }

  /**
   * {@link Slf4jLoggerWrapper#debug(Marker, String, Object...)} 
   */
  public void debug(Marker marker, String format, Object... arguments) {
    this.log.debug(marker, format, arguments);
  }

  /**
   * {@link Slf4jLoggerWrapper#debug(Marker, String, Throwable)} 
   */
  public void debug(Marker marker, String msg, Throwable t) {
    this.log.debug(marker, msg, t);
  }

  /**
   * {@link Slf4jLoggerWrapper#isInfoEnabled()} 
   */
  public boolean isInfoEnabled() {
    return this.log.isInfoEnabled();
  }

  /**
   * {@link Slf4jLoggerWrapper#info(String)} 
   */
  public void info(String msg) {
    this.log.info(msg);
  }

  /**
   * {@link Slf4jLoggerWrapper#info(String, Object)} 
   */
  public void info(String format, Object arg) {
	 try { 
	  if(null == arg ) {
		  this.log.info(format,arg);
	  }
	  else if(this.getMaskingUtil.isValid(arg.toString())) {
	  //Object sensitiveData = this.getMaskingUtil.maskObjectJson(arg);
	  Object sensitiveData = this.getMaskingUtil.jsonMasking(arg.toString());
    //this.log.info(format, arg);
	  this.log.info(format,sensitiveData);
	  }else {
		  String result= this.getMaskingUtil.info(format, arg);
		    //this.log.info(format, arguments);
			 this.log.info(result);
	  }
	 }catch (Exception e) {
		 log.error("Exception:", e);
		 this.log.info(format,arg);
	 } 
  }

  /**
   * {@link Slf4jLoggerWrapper#info(String, Object, Object)} 
   */
  public void info(String format, Object arg1, Object arg2) {
    this.log.info(format, arg1, arg2);
  }

  /**
   * {@link Slf4jLoggerWrapper#info(String, Object...)} 
   */
  public void info(String format, Object... arguments) {
	try {
	 String result= this.getMaskingUtil.info(format, arguments);
    //this.log.info(format, arguments);
	 this.log.info(result);
	}catch (Exception e) {
		 log.error("Exception:", e);
		 this.log.info(format,arguments);
	 }
  }

  /**
   * {@link Slf4jLoggerWrapper#info(String, Throwable)} 
   */
  public void info(String msg, Throwable t) {
    this.log.info(msg, t);
  }

  /**
   * {@link Slf4jLoggerWrapper#isInfoEnabled(Marker)} 
   */
  public boolean isInfoEnabled(Marker marker) {
    return this.log.isInfoEnabled(marker);
  }

  /**
   * {@link Slf4jLoggerWrapper#info(Marker, String)} 
   */
  public void info(Marker marker, String msg) {
    this.log.info(marker, msg);
  }

  /**
   * {@link Slf4jLoggerWrapper#info(Marker, String, Object)} 
   */
  public void info(Marker marker, String format, Object arg) {
    this.log.info(marker, format, arg);
  }

  /**
   * {@link Slf4jLoggerWrapper#info(Marker, String, Object, Object)} 
   */
  public void info(Marker marker, String format, Object arg1, Object arg2) {
    this.log.info(marker, format, arg1, arg2);
  }

  /**
   * {@link Slf4jLoggerWrapper#info(Marker, String, Object...)} 
   */
  public void info(Marker marker, String format, Object... arguments) {
    this.log.info(marker, format, arguments);
  }

  /**
   * {@link Slf4jLoggerWrapper#info(Marker, String, Throwable)} 
   */
  public void info(Marker marker, String msg, Throwable t) {
    this.log.info(marker, msg, t);
  }

  /**
   * {@link Slf4jLoggerWrapper#isWarnEnabled()} 
   */
  public boolean isWarnEnabled() {
    return this.log.isWarnEnabled();
  }

  /**
   * {@link Slf4jLoggerWrapper#warn(String)} 
   */
  public void warn(String msg) {
    this.log.warn(msg);
  }

  /**
   * {@link Slf4jLoggerWrapper#warn(String, Object)} 
   */
 public void warn(String format, Object arg) {
	  System.out.println("In warn method");
	  try {
		  if(null == arg ) {
			  this.log.warn(format,arg);
		  }
		  else if(this.getMaskingUtil.isValid(arg.toString())) {
			  //Object sensitiveData = this.getMaskingUtil.maskObjectJson(arg);
			  Object sensitiveData = this.getMaskingUtil.jsonMasking(arg.toString());
			  //this.log.info(format, arg);
			  this.log.warn(format,sensitiveData);
		  }else {
			  String result= this.getMaskingUtil.info(format, arg);
			  //this.log.info(format, arguments);
			  this.log.warn(result);
		  }
	  }catch (Exception e) {
		  log.error("Exception:", e);
		  this.log.warn(format,arg);
	  } 
  }

  /**
   * {@link Slf4jLoggerWrapper#warn(String, Object...)} 
   */
  public void warn(String format, Object... arguments) {
    this.log.warn(format, arguments);
  }

  /**
   * {@link Slf4jLoggerWrapper#warn(String, Object, Object)} 
   */
  public void warn(String format, Object arg1, Object arg2) {
    this.log.warn(format, arg1, arg2);
  }

  /**
   * {@link Slf4jLoggerWrapper#warn(String, Throwable)} 
   */
  public void warn(String msg, Throwable t) {
    this.log.warn(msg, t);
  }

  /**
   * {@link Slf4jLoggerWrapper#isWarnEnabled(Marker)} 
   */
  public boolean isWarnEnabled(Marker marker) {
    return this.log.isWarnEnabled(marker);   
  }

  /**
   * {@link Slf4jLoggerWrapper#warn(Marker, String)} 
   */
  public void warn(Marker marker, String msg) {
    this.log.warn(marker, msg);
  }

  /**
   * {@link Slf4jLoggerWrapper#warn(Marker, String, Object)} 
   */
  public void warn(Marker marker, String format, Object arg) {
    this.log.warn(marker, format, arg);
  }

  /**
   * {@link Slf4jLoggerWrapper#warn(Marker, String, Object, Object)} 
   */
  public void warn(Marker marker, String format, Object arg1, Object arg2) {
    this.log.warn(marker, format, arg1, arg2);
  }

  /**
   * {@link Slf4jLoggerWrapper#warn(Marker, String, Object...)} 
   */
  public void warn(Marker marker, String format, Object... arguments) {
    this.log.warn(marker, format, arguments);
  }

  /**
   * {@link Slf4jLoggerWrapper#warn(Marker, String, Throwable)} 
   */
  public void warn(Marker marker, String msg, Throwable t) {
    this.log.warn(marker, msg, t);
  }

  /**
   * {@link Slf4jLoggerWrapper#isErrorEnabled()} 
   */
  public boolean isErrorEnabled() {
    return this.log.isErrorEnabled();
  }

  /**
   * {@link Slf4jLoggerWrapper#error(String)} 
   */
  public void error(String msg) {
    this.log.error(msg);
  }

  /**
   * {@link Slf4jLoggerWrapper#error(String, Object)} 
   */
  public void error(String format, Object arg) {
    this.log.error(format, arg);
  }

  /**
   * {@link Slf4jLoggerWrapper#error(String, Object, Object)} 
   */
  public void error(String format, Object arg1, Object arg2) {
    this.log.error(format, arg1, arg2);
  }

  /**
   * {@link Slf4jLoggerWrapper#error(String, Object...)} 
   */
  public void error(String format, Object... arguments) {
    this.log.error(format, arguments);
  }

  /**
   * {@link Slf4jLoggerWrapper#error(String, Throwable)} 
   */
  public void error(String msg, Throwable t) {
    this.log.error(msg, t);
  }

  /**
   * {@link Slf4jLoggerWrapper#isErrorEnabled(Marker)} 
   */
  public boolean isErrorEnabled(Marker marker) {
    return this.log.isErrorEnabled(marker);
  }

  /**
   * {@link Slf4jLoggerWrapper#error(Marker, String)} 
   */
  public void error(Marker marker, String msg) {
    this.log.error(marker, msg);
  }

  /**
   * {@link Slf4jLoggerWrapper#error(Marker, String, Object)} 
   */
  public void error(Marker marker, String format, Object arg) {
    this.log.error(marker, format, arg);
  }

  /**
   * {@link Slf4jLoggerWrapper#error(Marker, String, Object, Object)} 
   */
  public void error(Marker marker, String format, Object arg1, Object arg2) {
    this.log.error(marker, format, arg1, arg2);
  }

  /**
   * {@link Slf4jLoggerWrapper#error(Marker, String, Object...)} 
   */
  public void error(Marker marker, String format, Object... arguments) {
    this.log.error(marker, format, arguments);
  }

  /**
   * {@link Slf4jLoggerWrapper#error(Marker, String, Throwable)} 
   */
  public void error(Marker marker, String msg, Throwable t) {
    this.log.error(marker, msg, t);
  }
}
