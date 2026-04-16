package com.contravel.common.utils;

import java.io.Serializable;

import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class FacesContextUtils implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static ExternalContext getObjectContext(String object){
		FacesContext fc = FacesContext.getCurrentInstance();
		
		ExternalContext context = fc.getExternalContext();
		
		return context;
	}

	public void setObjectContext(String name,Object object){
		FacesContext fc = FacesContext.getCurrentInstance();
		
		HttpServletRequest request = (HttpServletRequest)fc.getExternalContext().getRequest();
		
		request.setAttribute(name, object);
	}
	
	public static HttpSession getSession(){
		FacesContext fc = FacesContext.getCurrentInstance();
		
		HttpSession session = (HttpSession)fc.getExternalContext().getSession(false);
		
		return session;
	}
	
	public static HttpServletRequest getRequest(){
		FacesContext fc = FacesContext.getCurrentInstance();
		
		HttpServletRequest session = (HttpServletRequest)fc.getExternalContext().getRequest();
		
		return session;
	}
	
	public static HttpServletResponse getResponse(){
		FacesContext fc = FacesContext.getCurrentInstance();
		
		HttpServletResponse session = (HttpServletResponse)fc.getExternalContext().getResponse();
		
		return session;
	}
}
