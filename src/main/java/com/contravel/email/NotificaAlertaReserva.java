package com.contravel.email;

import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.contravel.utils.FileHelperXML;
import com.contravel.lang.HotelPlataformEnum;


public class NotificaAlertaReserva {
	
	public static final Logger logger = Logger.getLogger(NotificaAlertaReserva.class);
	
	FileHelperXML fileXml = null;
	
	public NotificaAlertaReserva() {
		fileXml = new FileHelperXML("/softw/app/contravel/");
	}
	
	public String generaHtml(Map<String, String> parametros){
		
		try{
			List<String> lineas = fileXml.readFileLines("plantillas/plantillaAlertaReserva.2019.html");
			
			for(int i = 0; i < lineas.size(); i++){
				String newLine = EmailUtils.replaceWordLine(lineas.get(i), parametros);
				lineas.set(i, newLine);
			}
			
			StringBuffer textHtml = new StringBuffer();
			for(String lin :lineas){
				textHtml.append(lin);
			}
			//System.out.println(bono.toString());
			return textHtml.toString();
			
		}catch(Exception e){
			logger.debug("No se pudo crear el html ",e);
		}
		
		return null;
	}
	
	public void addProvedorLogo(List<String> imgs, String proveedor){
		
		HotelPlataformEnum prov = HotelPlataformEnum.toEnumName(proveedor);
		
		if(prov!=null){
			imgs.add(prov.getEmailLogo());
		}
	}

}
