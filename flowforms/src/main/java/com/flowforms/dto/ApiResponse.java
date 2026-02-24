package com.flowforms.dto;

// Generic class for response
public class ApiResponse<T> {
	
	private ResponseStatus status;
	private String message;
	private T payload;
	
	public ApiResponse(ResponseStatus status, String message, T payload) {
		super();
		this.status = status;
		this.message = message;
		this.payload = payload;
	}
	
	public ResponseStatus getStatus() {
		return status;
	}
	public void setStatus(ResponseStatus status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public T getPayload() {
		return payload;
	}
	public void setPayload(T payload) {
		this.payload = payload;
	}	
	
}
