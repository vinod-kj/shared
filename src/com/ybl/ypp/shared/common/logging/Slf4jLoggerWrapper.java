package com.ybl.ypp.shared.common.logging;

import org.slf4j.Marker;

public interface Slf4jLoggerWrapper {
  /**
   * {@link org.slf4j.Logger#getName()} 
   */
  public String getName();

  /**
   * {@link org.slf4j.Logger#isTraceEnabled()} 
   */
  public boolean isTraceEnabled();

  /**
   * {@link org.slf4j.Logger#trace(String)} 
   */
  public void trace(String msg);

  /**
   * {@link org.slf4j.Logger#trace(String, Object)} 
   */
  public void trace(String format, Object arg);

  /**
   * {@link org.slf4j.Logger#trace(String, Object, Object)} 
   */
  public void trace(String format, Object arg1, Object arg2);

  /**
   * {@link org.slf4j.Logger#trace(String, Object...)} 
   */
  public void trace(String format, Object... arguments);

  /**
   * {@link org.slf4j.Logger#trace(String, Throwable)} 
   */
  public void trace(String msg, Throwable t);

  /**
   * {@link org.slf4j.Logger#isTraceEnabled(Marker)} 
   */
  public boolean isTraceEnabled(Marker marker);

  /**
   * {@link org.slf4j.Logger#trace(Marker, String)} 
   */
  public void trace(Marker marker, String msg);

  /**
   * {@link org.slf4j.Logger#trace(Marker, String, Object)} 
   */
  public void trace(Marker marker, String format, Object arg);

  /**
   * {@link org.slf4j.Logger#trace(Marker, String, Object, Object)} 
   */
  public void trace(Marker marker, String format, Object arg1, Object arg2);

  /**
   * {@link org.slf4j.Logger#trace(Marker, String, Object...)} 
   */
  public void trace(Marker marker, String format, Object... argArray);

  /**
   * {@link org.slf4j.Logger#trace(Marker, String)} 
   */
  public void trace(Marker marker, String msg, Throwable t);

  /**
   * {@link org.slf4j.Logger#isDebugEnabled()} 
   */
  public boolean isDebugEnabled();

  /**
   * {@link org.slf4j.Logger#debug(String)} 
   */
  public void debug(String msg);

  /**
   * {@link org.slf4j.Logger#debug(String, Object)} 
   */
  public void debug(String format, Object arg);

  /**
   * {@link org.slf4j.Logger#debug(String, Object, Object)} 
   */
  public void debug(String format, Object arg1, Object arg2);

  /**
   * {@link org.slf4j.Logger#debug(String, Object...)} 
   */
  public void debug(String format, Object... arguments);

  /**
   * {@link org.slf4j.Logger#debug(String, Throwable)} 
   */
  public void debug(String msg, Throwable t);

  /**
   * {@link org.slf4j.Logger#isDebugEnabled(Marker)} 
   */
  public boolean isDebugEnabled(Marker marker);

  /**
   * {@link org.slf4j.Logger#debug(Marker, String)} 
   */
  public void debug(Marker marker, String msg);

  /**
   * {@link org.slf4j.Logger#debug(Marker, String, Object)} 
   */
  public void debug(Marker marker, String format, Object arg);

  /**
   * {@link org.slf4j.Logger#debug(Marker, String, Object, Object)} 
   */
  public void debug(Marker marker, String format, Object arg1, Object arg2);

  /**
   * {@link org.slf4j.Logger#debug(Marker, String, Object...)} 
   */
  public void debug(Marker marker, String format, Object... arguments);

  /**
   * {@link org.slf4j.Logger#debug(Marker, String, Throwable)} 
   */
  public void debug(Marker marker, String msg, Throwable t);

  /**
   * {@link org.slf4j.Logger#isInfoEnabled()} 
   */
  public boolean isInfoEnabled();

  /**
   * {@link org.slf4j.Logger#info(String)} 
   */
  public void info(String msg);

  /**
   * {@link org.slf4j.Logger#info(String, Object)} 
   */
  public void info(String format, Object arg);

  /**
   * {@link org.slf4j.Logger#info(String, Object, Object)} 
   */
  //public void info(String format, Object arg1, Object arg2);

  /**
   * {@link org.slf4j.Logger#info(String, Object...)} 
   */
  public void info(String format, Object... arguments);

  /**
   * {@link org.slf4j.Logger#info(String, Throwable)} 
   */
  public void info(String msg, Throwable t);

  /**
   * {@link org.slf4j.Logger#isInfoEnabled(Marker)} 
   */
  public boolean isInfoEnabled(Marker marker);

  /**
   * {@link org.slf4j.Logger#info(Marker, String)} 
   */
  public void info(Marker marker, String msg);

  /**
   * {@link org.slf4j.Logger#info(Marker, String, Object)} 
   */
  public void info(Marker marker, String format, Object arg);

  /**
   * {@link org.slf4j.Logger#info(Marker, String, Object, Object)} 
   */
  public void info(Marker marker, String format, Object arg1, Object arg2);

  /**
   * {@link org.slf4j.Logger#info(Marker, String, Object...)} 
   */
  public void info(Marker marker, String format, Object... arguments);

  /**
   * {@link org.slf4j.Logger#info(Marker, String, Throwable)} 
   */
  public void info(Marker marker, String msg, Throwable t);

  /**
   * {@link org.slf4j.Logger#isWarnEnabled()} 
   */
  public boolean isWarnEnabled();

  /**
   * {@link org.slf4j.Logger#warn(String)} 
   */
  public void warn(String msg);

  /**
   * {@link org.slf4j.Logger#warn(String, Object)} 
   */
  public void warn(String format, Object arg);

  /**
   * {@link org.slf4j.Logger#warn(String, Object...)} 
   */
  public void warn(String format, Object... arguments);

  /**
   * {@link org.slf4j.Logger#warn(String, Object, Object)} 
   */
  public void warn(String format, Object arg1, Object arg2);

  /**
   * {@link org.slf4j.Logger#warn(String, Throwable)} 
   */
  public void warn(String msg, Throwable t);

  /**
   * {@link org.slf4j.Logger#isWarnEnabled(Marker)} 
   */
  public boolean isWarnEnabled(Marker marker);

  /**
   * {@link org.slf4j.Logger#warn(Marker, String)} 
   */
  public void warn(Marker marker, String msg);

  /**
   * {@link org.slf4j.Logger#warn(Marker, String, Object)} 
   */
  public void warn(Marker marker, String format, Object arg);

  /**
   * {@link org.slf4j.Logger#warn(Marker, String, Object, Object)} 
   */
  public void warn(Marker marker, String format, Object arg1, Object arg2);

  /**
   * {@link org.slf4j.Logger#warn(Marker, String, Object...)} 
   */
  public void warn(Marker marker, String format, Object... arguments);

  /**
   * {@link org.slf4j.Logger#warn(Marker, String, Throwable)} 
   */
  public void warn(Marker marker, String msg, Throwable t);

  /**
   * {@link org.slf4j.Logger#isErrorEnabled()} 
   */
  public boolean isErrorEnabled();

  /**
   * {@link org.slf4j.Logger#error(String)} 
   */
  public void error(String msg);

  /**
   * {@link org.slf4j.Logger#error(String, Object)} 
   */
  public void error(String format, Object arg);

  /**
   * {@link org.slf4j.Logger#error(String, Object, Object)} 
   */
  public void error(String format, Object arg1, Object arg2);

  /**
   * {@link org.slf4j.Logger#error(String, Object...)} 
   */
  public void error(String format, Object... arguments);

  /**
   * {@link org.slf4j.Logger#error(String, Throwable)} 
   */
  public void error(String msg, Throwable t);

  /**
   * {@link org.slf4j.Logger#isErrorEnabled(Marker)} 
   */
  public boolean isErrorEnabled(Marker marker);

  /**
   * {@link org.slf4j.Logger#error(Marker, String)} 
   */
  public void error(Marker marker, String msg);

  /**
   * {@link org.slf4j.Logger#error(Marker, String, Object)} 
   */
  public void error(Marker marker, String format, Object arg);

  /**
   * {@link org.slf4j.Logger#error(Marker, String, Object, Object)} 
   */
  public void error(Marker marker, String format, Object arg1, Object arg2);

  /**
   * {@link org.slf4j.Logger#error(Marker, String, Object...)} 
   */
  public void error(Marker marker, String format, Object... arguments);

  /**
   * {@link org.slf4j.Logger#error(Marker, String, Throwable)} 
   */
  public void error(Marker marker, String msg, Throwable t);
}
