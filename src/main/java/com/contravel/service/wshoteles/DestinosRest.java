package com.contravel.service.wshoteles;

import java.util.Arrays;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.DestinoRequest;
import com.contravel.data.DestinoResp;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;

@Service
public class DestinosRest implements DestinosInterfase {

	public DestinoResp searchDestinos(String destino){
		DatosGeneralesManaged dataGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
		
		RestTemplate template = new RestTemplate();
		
		HttpHeaders requestHeaders = new HttpHeaders();
        requestHeaders.setContentType(MediaType.APPLICATION_JSON);
        requestHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        
        DestinoRequest request = new DestinoRequest();
        request.setAddress(destino);
        request.setLimit(20);
        request.setUser(dataGenerales.getFormBeanUser().getUsuario());
       
		
		HttpEntity<DestinoRequest> requestEntity = new HttpEntity<>(request, requestHeaders);
		
		ResponseEntity<DestinoResp> response = template.exchange(VariablesApp.getConexiones().get("CONEXION_WSCON_REST").getValueParam("URL")+"/rest/destino/geo", 
				HttpMethod.POST,
				requestEntity,
				  new ParameterizedTypeReference<DestinoResp>(){});
		return response.getBody();
	}
	
	public DestinoResp searchDestinoLatLong(String latitud, String longitud){
		RestTemplate template = new RestTemplate();
		
		HttpHeaders requestHeaders = new HttpHeaders();
        requestHeaders.setContentType(MediaType.APPLICATION_JSON);
        requestHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        
        DestinoRequest request = new DestinoRequest();
       
		
		HttpEntity<DestinoRequest> requestEntity = new HttpEntity<>(request, requestHeaders);
		
		ResponseEntity<DestinoResp> response = template.exchange(VariablesApp.getConexiones().get("CONEXION_WSCON_REST").getValueParam("URL")+"/rest/destino/geo", 
				HttpMethod.POST,
				requestEntity,
				  new ParameterizedTypeReference<DestinoResp>(){});
		
		return response.getBody();
	}

	
}
