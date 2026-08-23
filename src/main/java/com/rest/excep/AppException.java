package com.rest.excep;

import org.springframework.http.HttpStatus;

public class AppException  extends RuntimeException{
	
	private HttpStatus httpStatus;

	public AppException( String message ,HttpStatus httpStatus) {
		super();
		this.httpStatus = httpStatus;
	}
	
	public HttpStatus getHttpStatus() {
		return httpStatus;
	}

}
