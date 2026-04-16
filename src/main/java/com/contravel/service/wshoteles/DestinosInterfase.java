package com.contravel.service.wshoteles;

import com.contravel.data.DestinoResp;

public interface DestinosInterfase {

	public DestinoResp searchDestinos(String destino);
	
	public DestinoResp searchDestinoLatLong(String latitud, String longitud);
}
