package com.contravel.exceptions;

public class MessageXMLException extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String xmlMessage;
	
	public MessageXMLException(String message){
		xmlMessage = message;
	}
	
	public String getXMLMessage(){
		return xmlMessage;
	}
}
