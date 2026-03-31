package com.ybl.ypp.shared.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.zalando.problem.spring.web.advice.ProblemHandling;
import org.zalando.problem.spring.web.advice.security.SecurityAdviceTrait;


@ControllerAdvice
public class ExceptionController  implements ProblemHandling, SecurityAdviceTrait{

    private static final String MESSAGE_KEY = "message";

	 @ExceptionHandler(PurposeNotFoundException.class)
	 public ResponseEntity<Object> handlePurposeNotFoundException(com.ybl.ypp.shared.exceptions.PurposeNotFoundException ex) {
	        return new ResponseEntity(ex.getMessage(),HttpStatus.NOT_FOUND);
	 }
	 
	 @ExceptionHandler(SequenceLimitExceededException.class)
	 public ResponseEntity<Object> handleSequenceLimitExceededException(com.ybl.ypp.shared.exceptions.SequenceLimitExceededException ex) {
	        return new ResponseEntity(ex.getMessage(),HttpStatus.BAD_REQUEST);
	 }
	 
	 @ExceptionHandler(RequestDecryptionException.class)
	 public ResponseEntity<String> handleRequestDecryptionException(RequestDecryptionException ex) {
		 String errorMessage = "Request decryption error: " + ex.getMessage();
		 return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMessage);
	 }


	 @ExceptionHandler(ResponseEncryptionException.class)
	 public ResponseEntity<String> handleResponseEncryptionException(ResponseEncryptionException ex) {
		 String errorMessage = "Response encryption error: " + ex.getMessage();
		 return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMessage);
	 }	 

}
