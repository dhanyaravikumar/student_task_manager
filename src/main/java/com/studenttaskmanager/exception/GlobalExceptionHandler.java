package com.studenttaskmanager.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleValidatiionErrors(MethodArgumentNotValidException ex){
		List<String> errors = new ArrayList<>();
		
		ex.getBindingResult().getFieldErrors().forEach(error -> {
			errors.add(error.getDefaultMessage());
		});
		
		Map<String, Object>response = new HashMap<>();
		
		response.put("status", 400);
		response.put("message", "Validation failed");
		response.put("errors", errors);
		
		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}
}
