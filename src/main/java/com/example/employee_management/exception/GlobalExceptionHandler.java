package com.example.employee_management.exception;


import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ApiError> handleEmployeeNotFound(EmployeeNotFoundException ex){
		
		ApiError error=new ApiError(
		
		HttpStatus.NOT_FOUND.value(),
		"Employee Not Found",
		ex.getMessage());
		
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleGenricException(Exception ex){
		
		ApiError error=new ApiError(HttpStatus.INTERNAL_SERVER_ERROR.value(),
				"Internal Server Error",
				ex.getMessage());
		
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(FileStorageException.class)
	public ResponseEntity<ApiError> handleFileStorageException(Exception ex){
		ApiError error=new ApiError(
				HttpStatus.INTERNAL_SERVER_ERROR.value(),
				"FIle Storage Error",
				ex.getMessage());
		
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
				
	}
	@ExceptionHandler(InvalidImageException.class)
	public ResponseEntity<ApiError> handleInvelidException(Exception ex){
		
		ApiError error= new ApiError(
				HttpStatus.BAD_REQUEST.value(),
				"Invalid Image",
				ex.getMessage());
		
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidationErrors(MethodArgumentNotValidException ex){
		
		String message=ex.getBindingResult()
				.getFieldErrors().stream()
				.map(error -> error.getField() + ":" + error.getDefaultMessage())
				.collect(Collectors.joining(", "));
		
		ApiError error=new ApiError(
				HttpStatus.BAD_REQUEST.value(),
				"Validation Error",
                   message);
		
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<?> handleAccessDenied(AccessDeniedException ex){
		return ResponseEntity
				.status(HttpStatus.FORBIDDEN)
				.body("You are not Autherised to access this resource");
	}
	@ExceptionHandler(AuthenticationException.class)
	public ResponseEntity<?> handleAuth(AuthenticationException ex){
		return ResponseEntity
				.status(HttpStatus.UNAUTHORIZED)
				.body("Invalid or Expired Toker");
	}
	
	
	
	
}
