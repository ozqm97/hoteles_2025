package com.contravel.data.rs;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.HotelBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.interfaces.BookingReserva;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.reservation.BookingReservaRestel;
import com.contravel.service.bono.BonoPDF;
import com.contravel.service.bono.BonoPDFRestel;
import com.contravel.utils.BasicFunctions;

public class HotelBeanRestel extends HotelBean {

	private static final long serialVersionUID = 1L;
	
	public static final Logger logger = Logger.getLogger( HotelBeanRestel.class );
	
	private HotelPlataformEnum globalizerType;
	
	private DatosGeneralesManaged datosGenerales;

	public HotelBeanRestel() {
		color = "#6D0821";
		globalizerType = HotelPlataformEnum.TYPE_RS;
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
	}

	@Override
	public HotelPlataformEnum getGlobalizerType() {
		return globalizerType;
	}
	
	@Override
	public Double getPrecioTotalMx(){
		
		double tipoCambio = datosGenerales.getTipoCambio();
		
		if(getPrecioTotal() !=null ){
			 double precioMx = getPrecioTotal();
			 return BasicFunctions.getDecimal(2, precioMx);
		}
		return 0.0;
	}
	
	@Override
	public double getComision() {
//		Double comision = datosGenerales.getComisionRestel()+datosGenerales.getComisionContravel();
//		return comision;
//		Long comision =  Math.round(((this.getPrecioAgencia() / super.getPrecioTotal())-1)*(-100));
//		
//		return comision;
		//Double comisionTotal =  BasicFunctions.getDecimal(2,((this.getPrecioNeto() / super.getPrecioTotal())-1)*(-100));
		
		//return comisionTotal;
		Double comisionTotal = datosGenerales.getComisionContravel();
		return comisionTotal;
	}

	@Override
	public double getComisionCliente() {
		// TODO Auto-generated method stub
//		Double comision = datosGenerales.getComisionRestel();
//		return comision;
		//Long comisionAgencia =  Math.round(((this.getPrecioAgencia() / super.getPrecioTotal())-1)*(-100));
		
		//Long comisionAgencia = Math.round(((super.getPrecioTotal()/this.getPrecioAgencia())*100) - 100);
		
		//return comisionAgencia;
		Double comisionAgencia = datosGenerales.getComisionRestel();
		return comisionAgencia;
		
	}

	@Override
	public boolean updateInfo() {
		// TODO Auto-generated method stub
		return false;
	}
	
//	@Override
//	public double getPagoAgencia() {
//		Double precioTotal = getPrecioTotal();
//		
//		Double pagoAgencia = (precioTotal/100)*(100-getComisionCliente());
//		
//		return BasicFunctions.getDecimal(2, pagoAgencia);
//		//return String.format("%.2f", pagoAgencia);
//	}
	
//	@Override
//	public double getPrecioAgenciaMx() {
//		Double precioTotal = getPrecioTotalMx();
//		
//		Double pagoAgencia = (precioTotal/100)*(100-getComisionCliente());
//		
//		return BasicFunctions.getDecimal(2, pagoAgencia);
//		//return String.format("%.2f", pagoAgencia);
//	}
	
	@Override
	public double getPrecioAgenciaMx() {
		
		double tipoCambio = datosGenerales.getTipoCambio();
		
		if(getPrecioAgencia() !=null ){
			 double precioMx = getPrecioAgencia();
			 return BasicFunctions.getDecimal(2, precioMx);
		}
		return 0.0;
	}

	@Override
	public BookingReserva getBookingReserva() {
		return new BookingReservaRestel();
	}

	@Override
	public BonoPDF getBonoPDF() {
		
		return new BonoPDFRestel();
	}

	@Override
	public RoomTypeBean getRoomTypeSelected() {
		// TODO Auto-generated method stub
		return null;
	}
}
