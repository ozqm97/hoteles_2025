package com.contravel.managed;

import java.io.Serializable;

import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.app.UsuarioSesion;

public class SessionManaged implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final Logger logger = Logger.getLogger( SessionManaged.class );
	
	public void verificaLoggin(){
		verificaSession();
		
		try{
			UsuarioSesion usuario = (UsuarioSesion)FacesContextUtils.getSession().getAttribute("usuarioSesionForm");
			
			if(usuario == null){
				FacesContext.getCurrentInstance().getExternalContext().redirect("./inicio.jsf");
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void verificaSession(){
		
		HttpSession session = FacesContextUtils.getSession();
		
		if(session == null){
			HttpServletRequest request =  FacesContextUtils.getRequest();
			String path = request.getContextPath();
			try {
				logger.error("Se termino la session, redirect:");
				FacesContext facesContext = FacesContext.getCurrentInstance();
				ExternalContext externalContext = facesContext.getExternalContext();
				externalContext.redirect(path+"/inicio.jsf");
                facesContext.getPartialViewContext().setRenderAll(true);
                facesContext.renderResponse();
                return;

			} catch (Exception ex) {
				logger.error("Error al redirigir session terminada:", ex);
			}
		}
	}

}
