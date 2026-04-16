package com.contravel.email;

import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.contravel.utils.FileHelperXML;
import com.contravel.lang.HotelPlataformEnum;


public class PagoCreditoContravel {
	
	public static final Logger logger = Logger.getLogger(PagoCreditoContravel.class);
	
	FileHelperXML fileXml = null;
	
	public PagoCreditoContravel() {
		fileXml = new FileHelperXML("/softw/app/contravel/");
	}
	
	public String generaHtml(Map<String, String> parametros){
		
		try{
			List<String> lineas = fileXml.readFileLines("plantillas/plantillaPagoCreditoContravel.2019.html");
			
//			replaceWordLine(lineas, "[RECORD]",parametros.get("RECORD"));
//			replaceWordLine(lineas, "[AGENCIA]",parametros.get("REFERENCIA_AGENCIA")+" "+parametros.get("AGENCIA"));
//			replaceWordLine(lineas, "[FCH_ENTRADA]",parametros.get("FCH_ENTRADA"));
//			replaceWordLine(lineas, "[FCH_SALIDA]",parametros.get("FCH_SALIDA"));
//			replaceWordLine(lineas, "[USUARIO]",parametros.get("USUARIO"));
//			replaceWordLine(lineas, "[PLATAFORMA]",parametros.get("PLATAFORMA"));
//			replaceWordLine(lineas, "[HOTEL]",parametros.get("HOTEL"));
//			replaceWordLine(lineas, "[MONTO]",parametros.get("MONTO"));
//			replaceWordLine(lineas, "[MONTO_NETO]",parametros.get("MONTO_NETO"));
//			replaceWordLine(lineas, "[COMISION]",parametros.get("COMISION"));
//			replaceWordLine(lineas, "[PAGO_AGENCIA]",parametros.get("PAGO_AGENCIA"));
//			replaceWordLine(lineas, "[COM_AGENCIA]",parametros.get("COMISION_CLIENTE"));
//			replaceWordLine(lineas, "[NOTAS]",parametros.get("MENSAJE_CANCELA"));
			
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
