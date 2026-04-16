package com.contravel.common.utils;

import java.io.Serializable;

public class GeneralMessageError implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static String PAGE_MESSAGES = "page-messages";
	
	public static String PAGE_BUSQUEDA = "nueva-busqueda";
	
	public static int RESERVA_PAID_SUSCCESS = 0;
	public static int RESERVA_PAID_FAIL = 10;
	public static int RESERVA_INSUFFICIENT_CREDIT = 11;
	
	private int codeError;
	private String message;
	private String pageRedirect;
	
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
	public String getPageRedirect() {
		return pageRedirect;
	}
	public void setPageRedirect(String pageRedirect) {
		this.pageRedirect = pageRedirect;
	}
	
	
	

}
