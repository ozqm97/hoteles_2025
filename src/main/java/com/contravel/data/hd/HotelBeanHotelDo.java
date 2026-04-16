package com.contravel.data.hd;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.HotelDetailBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.db.daos.HTSHotelesPlatDao;
import com.contravel.data.HotelBean;
import com.contravel.interfaces.BookingReserva;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.reservation.BookingReservaHoteldo;
import com.contravel.service.bono.BonoPDF;
import com.contravel.service.bono.BonoPDFHoteldo;
import com.contravel.service.dao.hoteldo.SearchHotelDetailHotelDo;
import com.contravel.utils.BasicFunctions;

public class HotelBeanHotelDo extends HotelBean {

	private static final long serialVersionUID = 1L;
	
	public static final Logger logger = Logger.getLogger( HotelBeanHotelDo.class );
	
	private HotelPlataformEnum globalizerType;
	
	private String ip;
	
	private DatosGeneralesManaged datosGenerales;

	public HotelBeanHotelDo() {
		color = "#FF8D09";
		globalizerType = HotelPlataformEnum.TYPE_BD;
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
	}
	
	@Override
	public HotelPlataformEnum getGlobalizerType() {
		return globalizerType;
	}
	
	@Override
	public Double getPrecioTotalMx(){
		return BasicFunctions.getDecimal(2, getPrecioTotal());
	}

	@Override
	public HotelDetailBean getHotelDetail() {
		if(hotelDetail == null){
			SearchHotelDetailHotelDo detail = new SearchHotelDetailHotelDo();
			hotelDetail = detail.obtenHotel(getIdHotel(), getIp());
			if(!isExistDetail()){
				HTSHotelesPlatDao.insertRecord(hotelDetail.getIdHotel(), HotelPlataformEnum.TYPE_BD.toInt(), hotelDetail.getName(), hotelDetail.getDescripcion(), hotelDetail.getAddress(),
						hotelDetail.getCategoriaId(), hotelDetail.getCategoria(), hotelDetail.getCityId(), hotelDetail.getImage(),""+hotelDetail.getLatitude(), ""+hotelDetail.getLongitude());
				setExistDetail(true);
			}
		}
		return hotelDetail;
	}
	
	public void setHotelDetail(HotelDetailBean bean){
		hotelDetail = bean;
	}

	@Override
	public double getComision() {
		//Double total = getPrecioTotal();
		//Double neto = getPrecioNeto();
		//logger.debug("Bestday:"+getCityName()+" - "+getName()+" - "+getIdHotel()+" - Total:"+total+"  Neto:"+neto);
		
		
		//Double comision = BasicFunctions.getDecimal(2, (((total / neto)-1)*100)); //Math.floor(((total / neto)-1)*100);
		
		//Double comision = BasicFunctions.getDecimal(2, (((neto / total)-1)*(-100)));
		Double comisionTotal = datosGenerales.getComisionContravel();
		return comisionTotal;
	}

	@Override
	public double getComisionCliente() {
		
		Double comisionAgencia = datosGenerales.getComisionHoteldo();
		return comisionAgencia;
		//Long comisionAgencia = Math.round(((super.getPrecioTotal()/this.getPrecioAgencia())*100) - 100);
		
		//return comisionAgencia;
	}
	
	
	@Override
	public double getPrecioAgenciaMx() {
		return getPrecioAgencia();
	}

	@Override
	public boolean updateInfo() {
		return true;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	@Override
	public BookingReserva getBookingReserva() {
		return new BookingReservaHoteldo();
	}

	@Override
	public BonoPDF getBonoPDF() {
		return new BonoPDFHoteldo();
	}

	@Override
	public RoomTypeBean getRoomTypeSelected() {
		// TODO Auto-generated method stub
		return null;
	}
	
}
