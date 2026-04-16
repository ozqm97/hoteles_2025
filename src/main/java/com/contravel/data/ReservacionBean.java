package com.contravel.data;

import java.util.ArrayList;
import java.util.List;

import com.contravel.data.app.PaymentData;
import com.contravel.database.logic.HConHuespedVo;
import com.contravel.database.logic.HConPosterioresVo;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.database.logic.HtsHabitacionVo;
import com.contravel.database.logic.StatusReservaEnum;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.TipoMontoPagadoEnum;
import com.contravel.service.RateService;
import com.contravel.service.pago.OperationsCard;

public class ReservacionBean {
	
	private String idReserva;
	private HConReservationsVo reserva;
	private HConHuespedVo titular;
	private HotelPlataformEnum plataforma;
	private String urlImage;
	private HConPosterioresVo posterior;
	private String tipoPago;
	private String referencia;
	private String tipoMonto;
	private String confirmo;
	private Double montoCobrado;
	private Double precioSinCargoBancario;
	private String tarjeta;
	private boolean btnCancel;
	private boolean verFormasPago = true;
	private boolean verMercadoP = false;
	private boolean verPaypal = false;
	private boolean modificaPrecio = false;
	private boolean verConfirmaPago = false;
	private boolean verPagoCredito = false;
	private boolean verPagoTarjeta = false;
	
	private List<HtsHabitacionVo> habitaciones;
	
	private List<String> montosRegistrar;
	
	//parametros para confirmaciones
	private String tipoMontoSelect;
	private Double precioCobro;
	
	//parametros para pago con tarjeta
	private PaymentData payment;
	
	//mensaje en pantalla
	private String msgReserva;
	
	//valor final mostrado en pantalla
	public Double getPrecioTotalPago(){
		if(reserva.getStatusReserva() == StatusReservaEnum.STATUS_PAID){
			return montoCobrado;
		}else{
			return reserva.getPrecioTotalMx();
		}
	}
	
	public List<String> getMontosRegistrar(){
		if(montosRegistrar == null){
			montosRegistrar = new ArrayList<>();
			
			montosRegistrar.add(TipoMontoPagadoEnum.TYPE_PUBLICO.toString());
//			if(getPrecioSinCargoBancario() != null){
//				montosRegistrar.add(TipoMontoPagadoEnum.TYPE_PUBLICO_SIN_CB.toString());
//			}
			montosRegistrar.add(TipoMontoPagadoEnum.TYPE_AGENCIA.toString());
			
		}
		
		return montosRegistrar;
	}
	
	public String getIdReserva() {
		return idReserva;
	}
	public void setIdReserva(String idReserva) {
		this.idReserva = idReserva;
	}
	public HConReservationsVo getReserva() {
		return reserva;
	}
	public void setReserva(HConReservationsVo reserva) {
		this.reserva = reserva;
	}
	public HConHuespedVo getTitular() {
		return titular;
	}
	public void setTitular(HConHuespedVo titular) {
		this.titular = titular;
	}
	public HotelPlataformEnum getPlataforma() {
		return plataforma;
	}
	public void setPlataforma(HotelPlataformEnum plataforma) {
		this.plataforma = plataforma;
	}
	public HConPosterioresVo getPosterior() {
		return posterior;
	}
	public void setPosterior(HConPosterioresVo posterior) {
		this.posterior = posterior;
	}
	public String getUrlImage() {
		return urlImage;
	}
	public void setUrlImage(String urlImage) {
		this.urlImage = urlImage;
	}
	public boolean isBtnCancel() {
		return btnCancel;
	}
	public void setBtnCancel(boolean btnCancel) {
		this.btnCancel = btnCancel;
	}
	public boolean isVerFormasPago() {
		return verFormasPago;
	}
	public void setVerFormasPago(boolean verformasPago) {
		this.verFormasPago = verformasPago;
	}
	public boolean isVerMercadoP() {
		return verMercadoP;
	}
	public void setVerMercadoP(boolean verMercadoP) {
		this.verMercadoP = verMercadoP;
	}
	public boolean isVerPaypal() {
		return verPaypal;
	}
	public void setVerPaypal(boolean verPaypal) {
		this.verPaypal = verPaypal;
	}
	public boolean isModificaPrecio() {
		return modificaPrecio;
	}
	public void setModificaPrecio(boolean modificaPrecio) {
		this.modificaPrecio = modificaPrecio;
	}
	public boolean isVerConfirmaPago() {
		return verConfirmaPago;
	}
	public void setVerConfirmaPago(boolean verConfirmaPago) {
		this.verConfirmaPago = verConfirmaPago;
	}
	public String getTipoPago() {
		return tipoPago;
	}
	public void setTipoPago(String tipoPago) {
		this.tipoPago = tipoPago;
	}
	
	public String getTipoPagoDesc(){
		
		if(TipoPagoEnum.toEnum(tipoPago)!= null){
		
			return TipoPagoEnum.toEnum(tipoPago).getDescripcion();
		}else{
			return tipoPago;
		}
			
	}
	
	public String getTipoMonto() {
		return tipoMonto;
	}
	public void setTipoMonto(String tipoMonto) {
		this.tipoMonto = tipoMonto;
	}
	
	public String getComisionAgenciaMonto(){
		if(reserva!=null){
			if(reserva.getPrecioTotalMx() != null && reserva.getPagoAgenciaMx()!=null && !reserva.getPagoAgenciaMx().isEmpty()){
				double precioMx = reserva.getPrecioTotalMx();
				double agenciaMx = Double.parseDouble(reserva.getPagoAgenciaMx());
				double comision = precioMx - agenciaMx;
				return String.format("%.2f", comision);
			}
		}
		return "";
		
//		if(reserva!=null){
//			if(reserva.getPrecioTotalMx() != null && !reserva.getPrecioTotalMx().isEmpty() && reserva.getPagoAgenciaMx()!=null && !reserva.getPagoAgenciaMx().isEmpty()){
//				double comision = Double.parseDouble(reserva.getPrecioTotalMx())/100*reserva.getComisionCliente();
//				return String.format("%.2f", comision);
//			}
//		}
//		return "";
	}
	public String getComisionAgenciaPorcentaje(){
		if(reserva!=null){
			if(reserva.getPrecioTotalMx() != null && reserva.getPagoAgenciaMx()!=null && !reserva.getPagoAgenciaMx().isEmpty()){
				double precioMx = reserva.getPrecioTotalMx();
				double agenciaMx = Double.parseDouble(reserva.getPagoAgenciaMx());
				double comision = RateService.calculatePercentMarkup(agenciaMx, precioMx);
				return String.format("%.2f", comision);
			}
			
		}
		return "";
	}
	
	public Double getPrecioSinCargoBancario(){
		
		if(precioSinCargoBancario==null){
			OperationsCard operaciones  = new OperationsCard();
			if(operaciones.getCargoElegido(getReserva().getFormaPago()) > 0){
				precioSinCargoBancario = RateService.removeBankCharge(getReserva().getPrecioTotalMx(), operaciones.getCargoElegido(getReserva().getFormaPago()));
			}
		}
		return precioSinCargoBancario;
	}
	
	public List<HtsHabitacionVo> getHabitaciones() {
		return habitaciones;
	}
	public void setHabitaciones(List<HtsHabitacionVo> habitaciones) {
		this.habitaciones = habitaciones;
	}
	public String getConfirmo() {
		return confirmo;
	}
	public void setConfirmo(String confirmo) {
		this.confirmo = confirmo;
	}
	public String getTipoMontoSelect() {
		return tipoMontoSelect;
	}
	public void setTipoMontoSelect(String tipoMontoSelect) {
		this.tipoMontoSelect = tipoMontoSelect;
	}
	public Double getPrecioCobro() {
		return precioCobro;
	}
	public void setPrecioCobro(Double precioCobro) {
		this.precioCobro = precioCobro;
	}
	public Double getMontoCobrado() {
		return montoCobrado;
	}
	public void setMontoCobrado(Double montoCobrado) {
		this.montoCobrado = montoCobrado;
	}
	
	public boolean isDescontarComBancaria(){
		if(TipoMontoPagadoEnum.TYPE_PUBLICO.getName().equals(tipoMonto)){
			if("TARJETA_VISA".equals(tipoPago) || "TARJETA_MC".equals(tipoPago)){
				return true;
			}
		}
		return false;
	}
	public PaymentData getPayment() {
		return payment;
	}
	public void setPayment(PaymentData payment) {
		this.payment = payment;
	}
	public boolean isVerPagoCredito() {
		return verPagoCredito;
	}
	public void setVerPagoCredito(boolean verPagoCredito) {
		this.verPagoCredito = verPagoCredito;
	}
	public boolean isVerPagoTarjeta() {
		return verPagoTarjeta;
	}
	public void setVerPagoTarjeta(boolean verPagoTarjeta) {
		this.verPagoTarjeta = verPagoTarjeta;
	}
	public String getTarjeta() {
		return tarjeta;
	}
	public void setTarjeta(String tarjeta) {
		this.tarjeta = tarjeta;
	}
	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getMsgReserva() {
		return msgReserva;
	}

	public void setMsgReserva(String msgReserva) {
		this.msgReserva = msgReserva;
	}

	@Override
	public String toString() {
		return "ReservacionBean [idReserva=" + idReserva + ", reserva=" + reserva + ", plataforma=" + plataforma
				+ ", confirmo=" + confirmo + "]";
	}
	
	

}
