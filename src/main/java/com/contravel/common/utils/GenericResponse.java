package com.contravel.common.utils;

public class GenericResponse {

	private int codeError;
	private String message;
	private String messageCode;
	private Object objectResponse;
	private Object objectResponse2;
	private String responseMessage;
	private String responseMessage2;
	private String reference;
	private String emisorBank;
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

	public Object getObjectResponse2() {
		return objectResponse2;
	}

	public void setObjectResponse2(Object objectResponse2) {
		this.objectResponse2 = objectResponse2;
	}

	public String getMessageCode() {
		return messageCode;
	}

	public void setMessageCode(String messageCode) {
		this.messageCode = messageCode;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getEmisorBank() {
		return emisorBank;
	}

	public void setEmisorBank(String emisorBank) {
		this.emisorBank = emisorBank;
	}

	@Override
	public String toString() {
		return "GenericResponse [codeError=" + codeError + ", message=" + message + ", messageCode=" + messageCode
				+ ", objectResponse=" + objectResponse + ", objectResponse2=" + objectResponse2 + ", responseMessage="
				+ responseMessage + ", responseMessage2=" + responseMessage2 + ", reference=" + reference
				+ ", emisorBank=" + emisorBank + ", retry=" + retry + "]";
	}
	
}
