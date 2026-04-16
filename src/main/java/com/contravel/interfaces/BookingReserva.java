package com.contravel.interfaces;

import com.contravel.data.HotelBean;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.HuespedInfo;
import com.contravel.data.app.UsuarioSesion;

public interface BookingReserva {

	public BookingResponse makeReservation(UsuarioSesion usuario, HotelBean hotel, HuespedInfo info);
	
	
}
