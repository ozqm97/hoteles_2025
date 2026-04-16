package com.contravel.exceptions;

import org.springframework.dao.DataAccessException;


public class DBDataAccessException extends Exception {
	
	private static final long serialVersionUID = -8660988084503573389L;

	private int m_response;
	
	public DBDataAccessException(DataAccessException exception) {
		super(exception);
	}
	
	public DBDataAccessException(DataAccessException exception, String message) {
		super(message, exception);
	}
	
	public DBDataAccessException(Throwable exception, String message) {
		super(message, exception);
	}
	
	public int getResponse() {
		return m_response;
	}
}