package com.ybl.ypp.shared.exceptions;

import java.sql.DriverManager;
import java.sql.SQLWarning;

public class PurposeNotFoundException extends RuntimeException  {
	
//	   public PurposeNotFoundException(String reason, String SQLState, int vendorCode) {
//	        super(reason);
//	        this.SQLState = SQLState;
//	        this.vendorCode = vendorCode;
//	        if (!(this instanceof SQLWarning)) {
//	            if (DriverManager.getLogWriter() != null) {
//	                DriverManager.println("SQLState(" + SQLState +
//	                                                ") vendor code(" + vendorCode + ")");
//	                printStackTrace(DriverManager.getLogWriter());
//	            }
//	        }
//	    }
	   
	   
	   public PurposeNotFoundException(String message, Throwable cause) {
	        super(message, cause);
	    }
}
