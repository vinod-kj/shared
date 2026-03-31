package com.ybl.ypp.shared.exceptions;

public class SequenceLimitExceededException extends RuntimeException {
	
	public SequenceLimitExceededException(String message, Throwable cause) {
        super(message, cause);
    }  
}
