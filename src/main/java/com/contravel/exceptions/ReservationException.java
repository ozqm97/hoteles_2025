package com.contravel.exceptions;

public class ReservationException extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String xmlMessage;
	
	public ReservationException(String message){
		xmlMessage = message;
	}
	
	public String getMessage(){
		return xmlMessage;
	}
}
