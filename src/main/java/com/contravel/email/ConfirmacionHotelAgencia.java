package com.contravel.email;

import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.contravel.utils.FileHelperXML;


public class ConfirmacionHotelAgencia {
	
	public static final Logger logger = Logger.getLogger(ConfirmacionHotelAgencia.class);
	
	FileHelperXML fileXml = null;
	
	public ConfirmacionHotelAgencia() {
		fileXml = new FileHelperXML("/softw/app/contravel/");
	}
	
	public String generaHtml(Map<String, String> parametros){
		
		try{
			List<String> lineas = fileXml.readFileLines("plantillas/plantillaConfirmacionAgencia.2019.html");
			
//			replaceWordLine(lineas, "[FCH_LIMITE_AG]",parametros.get("FCH_LIMITE_PAGO"));
//			replaceWordLine(lineas, "[RECORD]",parametros.get("RECORD"));
//			replaceWordLine(lineas, "[FCH_ENTRADA]",parametros.get("FCH_ENTRADA"));
//			replaceWordLine(lineas, "[FCH_SALIDA]",parametros.get("FCH_SALIDA"));
//			replaceWordLine(lineas, "[HOTEL]",parametros.get("HOTEL"));
//			replaceWordLine(lineas, "[HUESPED]",parametros.get("CLIENTE"));
//			replaceWordLine(lineas, "[MONTO]",parametros.get("MONTO"));
//			replaceWordLine(lineas, "[PAGO_AGENCIA]",parametros.get("PAGO_AGENCIA"));
//			replaceWordLine(lineas, "[LINK_PAGO]",parametros.get("LINK_PAGO"));
//			replaceWordLine(lineas, "[NOTAS]",parametros.get("MENSAJE_CANCELA"));
//			replaceWordLine(lineas, "[CONTACTO]",parametros.get("CONTACTO_CLIENTE"));
			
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

}
