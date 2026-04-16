package com.contravel.interfaces;

import com.contravel.common.utils.GenericResponse;
import com.contravel.data.HotelBean;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.app.HuespedInfo;

public interface MakeReservation {

	public GenericResponse makeReservation(UsuarioSesion usuario, HotelBean hotel, HuespedInfo info);
	
	public String redirectOnSucces();
	
	public String redirectOnError(GenericResponse response);
}
