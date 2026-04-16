package com.contravel.data.app;

import com.contravel.common.utils.GenericResponse;
import com.contravel.lang.HotelPlataformEnum;

public class BookingResponse extends GenericResponse {
	
	private String cveReserva;
	private HotelPlataformEnum plataforma;
	private PoliticaCanBean politicaCancel;
	private String descripcionError;
	private boolean pagado;
	private boolean redirect;
	private boolean pendienteConfirmacion;
	private String descripcionErrorPendiente;
	
	public BookingResponse(int codeError, String message, boolean retry){
		super.setCodeError(codeError);
		super.setMessage(message);
		super.setRetry(retry);
	}
	
	public String getCveReserva() {
		return cveReserva;
	}
	public void setCveReserva(String cveReserva) {
		this.cveReserva = cveReserva;
	}
	public PoliticaCanBean getPoliticaCancel() {
		return politicaCancel;
	}
	public void setPoliticaCancel(PoliticaCanBean politicaCancel) {
		this.politicaCancel = politicaCancel;
	}

	public HotelPlataformEnum getPlataforma() {
		return plataforma;
	}

	public void setPlataforma(HotelPlataformEnum plataforma) {
		this.plataforma = plataforma;
	}
	
	public String getDescripcionError() {
		return descripcionError;
	}

	public void setDescripcionError(String descripcionError) {
		this.descripcionError = descripcionError;
	}

	public boolean isPagado() {
		return pagado;
	}

	public void setPagado(boolean pagado) {
		this.pagado = pagado;
	}

	public boolean isRedirect() {
		return redirect;
	}

	public void setRedirect(boolean redirect) {
		this.redirect = redirect;
	}

	public boolean isPendienteConfirmacion() {
		return pendienteConfirmacion;
	}

	public void setPendienteConfirmacion(boolean pendienteConfirmacion) {
		this.pendienteConfirmacion = pendienteConfirmacion;
	}

	public String getDescripcionErrorPendiente() {
		return descripcionErrorPendiente;
	}

	public void setDescripcionErrorPendiente(String descripcionErrorPendiente) {
		this.descripcionErrorPendiente = descripcionErrorPendiente;
	}

	@Override
	public String toString() {
		return "BookingResponse [cveReserva=" + cveReserva + ", plataforma=" + plataforma + ", politicaCancel="
				+ politicaCancel + ", descripcionError=" + descripcionError + ", pagado=" + pagado + ", redirect="
				+ redirect + ", pendienteConfirmacion=" + pendienteConfirmacion + ", descripcionErrorPendiente="
				+ descripcionErrorPendiente + "]";
	}


}
