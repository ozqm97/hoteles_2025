package com.contravel.servlet;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.contravel.data.app.Tpv3dAmexResponse;
import com.contravel.data.app.Tpv3dBankResponse;
import com.contravel.db.hoteles.HtsPagos3d;
import com.contravel.db.hoteles.HtsPagos3dRepository;
import com.contravel.utils.SpringApplicationContext;
import com.google.gson.Gson;

import lombok.extern.log4j.Log4j;

@Log4j
@WebServlet(
		  name = "ListenerPagos",
		  description = "Servlet para eventos slack",
		  urlPatterns = {"/servlet/listener"}
		)
public class ListenerPagos extends HttpServlet {

	
	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		try {
			
			if(request.getParameterMap()!=null){
				//imprime los parametros de respuesta
				log.debug("VALORES TOMADOS DESDE EL SERVLET");
				for(String value : request.getParameterMap().keySet()){
					for(String v : request.getParameterMap().get(value)){
						log.debug(value+" "+v);
						request.getSession().setAttribute(value, v);
					}
				}
			}
			HtsPagos3dRepository repoPagos =(HtsPagos3dRepository)SpringApplicationContext.getBean("htsPagos3dRepository");
			log.debug("Recibiendo respuesta de ListenerPagos......");
			String estatus = request.getParameter("Status");
			//String paRes = request.getParameter("PaRes");
			String paRes = request.getParameter("response.gatewayRecommendation");

			String id = null;
			
			if(estatus!=null && !estatus.isEmpty()){
				Tpv3dBankResponse resp = new Tpv3dBankResponse();
				resp.setXid(request.getParameter("XID"));
				resp.setCavv(request.getParameter("CAVV"));
				resp.setCardType(request.getParameter("CardType"));
				resp.setStatus(request.getParameter("Status"));
				resp.setEci(request.getParameter("ECI"));
				resp.setReference(request.getParameter("REFERENCE3D"));
				resp.setTotal(request.getParameter("Total"));
				
				HtsPagos3d record = new HtsPagos3d();
				record.setEstatus("AC");
				record.setTipo("BANK");
				record.setDatos(new Gson().toJson(resp));
				log.debug("Guardando Respuest ListenerPagos Cybersource en BD.....");
				HtsPagos3d recordSave = repoPagos.save(record);
				
				id = ""+recordSave.getId();
				
			}
			if(paRes!=null && !paRes.isEmpty()){
				String orderId = request.getParameter("order.id");
				String transactionId = request.getParameter("transaction.id");
				String delegate = request.getParameter("delegate");
				String Result = request.getParameter("result");
				Tpv3dAmexResponse resp = new Tpv3dAmexResponse();
				resp.setPaRes(paRes);
				resp.setOrder(orderId);
				resp.setDelegate(delegate);
				resp.setResult(Result);
				resp.setTransaction(transactionId);
				
				HtsPagos3d record = new HtsPagos3d();
				record.setEstatus("AC");
				record.setTipo("AMEX");
				record.setDatos(new Gson().toJson(resp));
				log.debug("Guardando Respuest ListenerPagos SafeKey en BD.....");
				HtsPagos3d recordSave = repoPagos.save(record);
				
				id = ""+recordSave.getId();
				
			}
			
			response.sendRedirect(request.getContextPath()+"/pagos.jsf?idpy="+id);
			    
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
		}
		
	}
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}

	/**
	 * Initialization of the servlet. <br>
	 *
	 * @throws ServletException if an error occurs
	 */
	public void init() throws ServletException {
		// Put your code here
	}

}
