package com.contravel.utils;

public class GenericResponse {

	private int codeError;
	private String message;
	private Object objectResponse;
	private String responseMessage;
	private String responseMessage2;
	private boolean retry;
	
	public GenericResponse() {
		
	}
	
	public GenericResponse(int codeError, String message, boolean retry){
		this.codeError = codeError;
		this.message = message;
		this.retry = retry;
	}
	
	public Object getObjectResponse() {
		return objectResponse;
	}
	public void setObjectResponse(Object objectResponse) {
		this.objectResponse = objectResponse;
	}
	public int getCodeError() {
		return codeError;
	}
	public void setCodeError(int codeError) {
		this.codeError = codeError;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isRetry() {
		return retry;
	}

	public void setRetry(boolean retry) {
		this.retry = retry;
	}

	public String getResponseMessage() {
		return responseMessage;
	}

	public void setResponseMessage(String responseMessage) {
		this.responseMessage = responseMessage;
	}

	public String getResponseMessage2() {
		return responseMessage2;
	}

	public void setResponseMessage2(String responseMessage2) {
		this.responseMessage2 = responseMessage2;
	}
}
