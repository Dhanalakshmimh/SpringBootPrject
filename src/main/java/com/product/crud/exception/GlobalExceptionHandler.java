package com.product.crud.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.product.crud.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	public ResponseEntity <ApiResponse<Object>> handlerResourceNotFound (ResourceNotFoundException ex) {
		
		ApiResponse<Object> apiResponse = new ApiResponse<>(true, null, ex.getMessage());
		
		return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
		
	}
	
	

}
