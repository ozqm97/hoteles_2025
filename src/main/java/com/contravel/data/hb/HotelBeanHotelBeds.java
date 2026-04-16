package com.contravel.data.hb;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.HotelBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.interfaces.BookingReserva;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.reservation.BookingReservaHotelbeds;
import com.contravel.service.bono.BonoPDF;
import com.contravel.service.bono.BonoPDFHotelBeds;
import com.contravel.utils.BasicFunctions;

public class HotelBeanHotelBeds extends HotelBean {

	private static final long serialVersionUID = 1L;
	
	public static final Logger logger = Logger.getLogger( HotelBeanHotelBeds.class );
	
	private HotelPlataformEnum globalizerType;
	
	private DatosGeneralesManaged datosGenerales;

	public HotelBeanHotelBeds() {
		color = "#6D0821";
		globalizerType = HotelPlataformEnum.TYPE_HB;
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
	}

	@Override
	public HotelPlataformEnum getGlobalizerType() {
		return globalizerType;
	}
	
	@Override
	public Double getPrecioTotalMx(){
		
		double tipoCambio = getTipoCambio();
		
		if(getPrecioTotal() !=null ){
			 double precioMx = getPrecioTotal() * tipoCambio;
			 return BasicFunctions.getDecimal(2, precioMx);
		}
		return 0.0;
	}
	
	public double getComision() {
		Double comisionTotal = datosGenerales.getComisionContravel();
//		return comision;
		
		//Double comisionTotal =  BasicFunctions.getDecimal(2,((this.getPrecioNeto() / super.getPrecioTotal())-1)*(-100));
		
		return comisionTotal;
	}
	
	public double getComisionCliente() {
		Double comisionAgencia = datosGenerales.getComisionHotelbeds();
		return comisionAgencia;
		//Double comision = ((this.getPrecioAgencia() / super.getPrecioTotal())-1)*(-100);
		
		//Double comision = ((super.getPrecioTotal()/this.getPrecioAgencia())*100) - 100;
		
		//Long comisionAgencia =  Math.round(comision);
		
		/*Double dif = Math.abs(comision-comisionAgencia);
		
		if(dif < 0.1 || dif > 0.9){
			return comisionAgencia;
		}*/
		//return BasicFunctions.getDecimal(2, comision);
		
		
	}

	@Override
	public boolean updateInfo() {
		// TODO Auto-generated method stub
		return false;
	}

	private double getTipoCambio() {
		String moneda = getMoneda();
		if(moneda!=null && !moneda.isEmpty()){
			if("MXN".equals(moneda)){
				return 1;
			}else if("USD".equals(moneda)){
				return datosGenerales.getTipoCambio();
			}
		}
		return 0;
	}

	@Override
	public double getPrecioAgenciaMx() {
		
		double tipoCambio = getTipoCambio();
		
		if(getPrecioAgencia() !=null ){
			 double precioMx = getPrecioAgencia() * tipoCambio;
			 return BasicFunctions.getDecimal(2, precioMx);
		}
		return 0.0;
	}

	@Override
	public BookingReserva getBookingReserva() {
		return new BookingReservaHotelbeds();
	}

	@Override
	public BonoPDF getBonoPDF() {
		return new BonoPDFHotelBeds();
	}

	@Override
	public RoomTypeBean getRoomTypeSelected() {
		// TODO Auto-generated method stub
		return null;
	}
}
