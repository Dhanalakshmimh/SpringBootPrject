package com.product.crud.dto;

public class ApiResponse<T>{
	
private Boolean isError;
	
	private T data;
	
	private String message;
	
	public ApiResponse(Boolean isError, T data, String message) {
		super();
		this.isError = isError;
		this.data = data;
		this.message = message;
	
}

	public ApiResponse() {
		super();
		
	}

	public Boolean getIsError() {
		return isError;
	}

	public void setIsError(Boolean isError) {
		this.isError = isError;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	
	
	



}
