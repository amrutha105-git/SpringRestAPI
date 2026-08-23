package com.rest.excep;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.rest.response.ApiResponse;





@RestControllerAdvice
public class GlobalExceptionHandler {
	
	public ResponseEntity<?> handleAppException(AppException exception){
		ApiResponse response=new ApiResponse<>(exception.getMessage(),null, exception.getHttpStatus());
		return new ResponseEntity<>(response , exception.getHttpStatus());
	
		
	}

}
