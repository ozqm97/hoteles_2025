package com.contravel.email;

import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.contravel.utils.FileHelperXML;
import com.contravel.lang.HotelPlataformEnum;


public class ConfirmacionHotelContravel {
	
	public static final Logger logger = Logger.getLogger(ConfirmacionHotelContravel.class);
	
	FileHelperXML fileXml = null;
	
	public ConfirmacionHotelContravel() {
		fileXml = new FileHelperXML("/softw/app/contravel/");
	}
	
	public String generaHtml(Map<String, String> parametros){
		
		try{
			List<String> lineas = fileXml.readFileLines("plantillas/plantillaConfirmacionContravel.2019.html");
			
//			replaceWordLine(lineas, "[RECORD]",parametros.get("RECORD"));
//			replaceWordLine(lineas, "[AGENCIA]",parametros.get("REFERENCIA_AGENCIA")+" "+parametros.get("AGENCIA"));
//			replaceWordLine(lineas, "[USUARIO]",parametros.get("USUARIO"));
//			replaceWordLine(lineas, "[PLAT]",parametros.get("PLATAFORMA"));
//			replaceWordLine(lineas, "[MONTO]",parametros.get("MONTO"));
//			replaceWordLine(lineas, "[TIP_CAMBIO]",parametros.get("TIP_CAMBIO")!=null?parametros.get("TIP_CAMBIO"):"");
//			replaceWordLine(lineas, "[HOTEL]",parametros.get("HOTEL"));
//			replaceWordLine(lineas, "[NETO]",parametros.get("MONTO_NETO"));
//			replaceWordLine(lineas, "[FCH_ENTRADA]",parametros.get("FCH_ENTRADA"));
//			replaceWordLine(lineas, "[COMISION]",parametros.get("COMISION"));
//			replaceWordLine(lineas, "[FCH_SALIDA]",parametros.get("FCH_SALIDA"));
//			replaceWordLine(lineas, "[COM_AGENCIA]",parametros.get("COMISION_CLIENTE"));
//			replaceWordLine(lineas, "[FCH_LIMITE_CON]",parametros.get("FCH_LIMITE_CANCELACION"));
//			replaceWordLine(lineas, "[PAGO_AGENCIA]",parametros.get("PAGO_AGENCIA"));
//			replaceWordLine(lineas, "[FCH_LIMITE_AG]",parametros.get("FCH_LIMITE_CLIENTE"));
//			replaceWordLine(lineas, "[LINK_TARIFAS]",parametros.get("LINK_TARIFAS"));
			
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
