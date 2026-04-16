package com.contravel.managed;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.RateEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;
import org.primefaces.model.UploadedFile;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.SpringApplicationContext;

import lombok.extern.log4j.Log4j;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.HotelBean;
import com.contravel.data.ReservacionBean;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.logic.config.HtsComentariosDao;
import com.contravel.database.logic.config.HtsComentariosVo;
import com.contravel.database.logic.config.HtsComentariosDao.TypeCommentEnum;
import com.contravel.db.hoteles.HtsPagos3d;
import com.contravel.db.hoteles.HtsPagos3dRepository;
import com.contravel.database.logic.HtsRatingDao;
import com.contravel.database.logic.HtsRatingVo;
import com.contravel.email.EmailUtils;
import com.contravel.email.EmailsDaoJdbc;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

@Log4j
public class ListenerPagoManaged implements Serializable {
		
	public ListenerPagoManaged(){
		
		FacesContext fc = FacesContext.getCurrentInstance();
		javax.servlet.ServletContext servletContext = (javax.servlet.ServletContext)fc.getExternalContext().getContext();
		
		
		HttpSession session = FacesContextUtils.getSession();
		
		HttpServletResponse response =  FacesContextUtils.getResponse();
		
		HttpServletRequest request =  FacesContextUtils.getRequest();
		
//		while(request.getSession().getAttributeNames().hasMoreElements()) {
//			String name = request.getSession().getAttributeNames().nextElement();
//			
//			
//		}
		try {
			
			String id = request.getParameter("idpy");
			
			if(id!=null && !id.isEmpty()) {
				HtsPagos3dRepository repoPagos =(HtsPagos3dRepository)SpringApplicationContext.getBean("htsPagos3dRepository");
				HtsPagos3d record = repoPagos.findByIdAndEstatus(Integer.parseInt(id),"AC");
				
//				PaymentData payment = null;
//				Object datos = FacesContextUtils.getSession().getAttribute("datosTarjeta");
//				if(datos!=null) payment = (PaymentData)datos;
//				
//				if(payment !=null) {
					String paymentFlow = (String)session.getAttribute("paymentFlow");
					//flujo de creacion de reserva
					if("Reserva".contentEquals(paymentFlow)) {
						
						HotelBean hotel = (HotelBean)session.getAttribute("hotelSelect");
						FacesContextUtils.getSession().setAttribute("record3dId", id);

							log.debug("URL DE REDIRECCIONAMIENTO: " + request.getContextPath()+"/"+hotel.getGlobalizerType().redirectPayment());
							response.sendRedirect(request.getContextPath()+"/"+hotel.getGlobalizerType().redirectPayment());

					}
					
					//flujo pago de una reserva anteriormente creada
					if("PostReserva".equals(paymentFlow)){
						FacesContextUtils.getSession().setAttribute("record3dId", id);
						response.sendRedirect(request.getContextPath()+"/pagotarjeta.jsf");
					}
					
					session.removeAttribute("paymentFlow");
				//}
				
			}
			
			log.debug(request.getSession().getAttribute("param"));
			
			if(request.getParameterMap()!=null){
				//imprime los parametros de respuesta
				for(String value : request.getParameterMap().keySet()){
					for(String v : request.getParameterMap().get(value)){
						log.debug(value+" "+v);
						request.getSession().setAttribute(value, v);
					}
				}
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
		}
		
	}
	
	public String getConexion() {
		return "No se pudo redireccionar";
	}
}
