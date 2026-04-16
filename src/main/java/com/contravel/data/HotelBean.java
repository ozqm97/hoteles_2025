package com.contravel.data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import com.contravel.data.app.PoliticaCanBean;
import com.contravel.db.daos.HTSHotelesPlatVo;
import com.contravel.interfaces.BookingReserva;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.service.bono.BonoPDF;
import com.contravel.utils.BasicFunctions;

public abstract class HotelBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String name = "";
	private String nameCompare = "";
	private String idHotel = "";
	private String address = "";
	private String cityId = "";
	private String cityName = "";
	private String country = "";
	private String categoriaDesc = "";
	private String idCategoria = "";
	private Double categoriNum;
	private String descripcion = "";
	private String descripcionMin;
	private String imageURL = "";
	private String availStatus = "";
	private Double precioTotalDia = 0.0d;
	private Double precioTotalPublico = 0.0d;
	private Double precioTotal = 0.0d;
	private Double precioNeto = 0.0d;
	private Double precioNetoAux = 0.0d;
	private Double precioAgencia = 0.0d;
	private Double precioTotalMx = 0.0d;
	//private Double precioCalculo = 0.0d;
	private String Moneda = "";
	private String suplementos = "";
	private String tiposComida = "";
	private String comidaSelect= "";
	protected String color = "";
	protected boolean pagoDirecto;
	private boolean bookable = true;
	private String idBusqueda;
	
	private boolean existDetail = false;
	
	protected HotelDetailBean hotelDetail;
	
	protected Map<String, RoomTypeBean> roomsType;
	
	//public List<RoomTypeBean> listTypeRoom;
	
	public HTSHotelesPlatVo hotelPlatBase;
	
	private String idHotelTripAdv = "";
	
	private boolean descripcionMas;
	
	private String observacionesHotel;
	
	private String msgAlerta;
	
	private String terminosCondiciones;
	
	private PoliticaCanBean politicas;
	
	public List<Map.Entry<String, RoomTypeBean>> getRoomsEntry(){
		
		List<Map.Entry<String, RoomTypeBean>> entrySet = new ArrayList<Map.Entry<String, RoomTypeBean>>(roomsType.entrySet());
//		if(rooms!=null){
//			Iterator<List<RoomBean>> r = rooms.values().iterator();
//			return r.next();
//		}else{
//			return new ArrayList<RoomBean>();
//		}
		return entrySet;
	}
	
	public List<RoomTypeBean> getListTypeRoom(){
		
		Collection<RoomTypeBean> type = roomsType.values();
		return new LinkedList<RoomTypeBean>(type);
	}
	
	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNameCompare() {
		return nameCompare;
	}

	public void setNameCompare(String nameCompare) {
		this.nameCompare = nameCompare;
	}

	public String getIdHotel() {
		return idHotel;
	}

	public void setIdHotel(String idHotel) {
		this.idHotel = idHotel;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCityId() {
		return cityId;
	}

	public void setCityId(String cityId) {
		this.cityId = cityId;
	}

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getCategoriaDesc() {
		return categoriaDesc;
	}

	public void setCategoriaDesc(String categoriaDesc) {
		this.categoriaDesc = categoriaDesc;
	}

	public String getIdCategoria() {
		return idCategoria;
	}

	public void setIdCategoria(String idCategoria) {
		this.idCategoria = idCategoria;
	}

	public Double getCategoriNum() {
		return categoriNum;
	}

	public void setCategoriNum(Double categoriNum) {
		this.categoriNum = categoriNum;
	}
	
	public Integer getCategoriNumInt() {
		return categoriNum.intValue();
	}

//	public void setCategoriNumInt(Integer categoriNum) {
//		//this.categoriNum = ;
//	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String description) {
		this.descripcion = description;
		
		if (descripcion != null && this.descripcion.contains("no disponible")) {
            this.descripcion = "";
        }
        
        if(this.descripcion != null && this.descripcion.length() > 300){
			this.descripcionMin = this.descripcion.substring(0, 300)+"...";
		}else{
			this.descripcionMin = this.descripcion;
		}
	}

	public String getDescripcionMin() {
		return descripcionMin;
	}

	public void setDescripcionMin(String descripcionMin) {
		this.descripcionMin = descripcionMin;
	}
	
	public void changeDescMas(){
		if(descripcionMas){
			descripcionMas = false;
		}else{
			descripcionMas = true;
		}
	}

	public String getImageURL() {
		return imageURL;
	}

	public boolean getPagoDirecto() {
		return pagoDirecto;
	}

	public void setPagoDirecto(boolean pagoDirecto) {
		this.pagoDirecto = pagoDirecto;
	}

	public void setImageURL(String imageURL) {
		this.imageURL = imageURL;
	}

	public String getAvailStatus() {
		return availStatus;
	}

	public boolean isExistDetail() {
		return existDetail;
	}

	public void setExistDetail(boolean existDetail) {
		this.existDetail = existDetail;
	}

	public void setAvailStatus(String availStatus) {
		this.availStatus = availStatus;
	}

	public Double getPrecioTotalDia() {
		return precioTotalDia;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public void setPrecioTotalDia(Double precioTotalDia) {
		this.precioTotalDia = precioTotalDia;
	}

	public String getPrecioTotalString() {
		if(precioTotal!=null){
			 return String.format("%.2f", precioTotal);
		}
		return "";
	}

	public Double getPrecioTotal() {
		
		return precioTotal;
	}

	public void setPrecioTotal(Double precioTotal) {
		this.precioTotal = precioTotal;
	}
	
	public void actualizaPrecioTotal(){
		Map<String, RoomTypeBean> roomMap = getRoomsType();
		double precio =  0.0;
		double precioNeto = 0.0;
		double precioAgencia = 0.0;
		if(roomMap!=null){
			for(RoomTypeBean r : roomMap.values()){
				precio += r.getPrecioType();
				//precioCalculo += r.getPrecioCalculo();
				precioNeto += r.getPrecioNeto();
				precioAgencia += r.getPrecioAgencia(); 
			}
		}
		
		setPrecioTotal(BasicFunctions.getDecimal(2,precio));
		setPrecioNeto(BasicFunctions.getDecimal(2,precioNeto));
		setPrecioTotalPublico(BasicFunctions.getDecimal(2,precio));
		setPrecioAgencia(BasicFunctions.getDecimal(2,precioAgencia));
	}

	public Double getPrecioTotalPublico() {
		return precioTotalPublico;
	}

	public void setPrecioTotalPublico(Double precioTotalPublico) {
		this.precioTotalPublico = precioTotalPublico;
	}

	public Double getPrecioNeto() {
		return precioNeto;
	}

	public void setPrecioNeto(Double precioNeto) {
		if(precioNeto!=null){
			this.precioNeto = BasicFunctions.getDecimal(2, precioNeto);
		}
	}

//	public Double getPrecioTotalMx() {
//		return precioTotalMx;
//	}
//	
//	public void setPrecioTotalMx(Double precioTotalMx) {
//		this.precioTotalMx = precioTotalMx;
//	}

//	public Double getPrecioCalculo() {
//		return precioCalculo;
//	}
//
//	public void setPrecioCalculo(Double precioCalculo) {
//		this.precioCalculo = precioCalculo;
//	}

	public String getMoneda() {
		return Moneda;
	}

	public void setMoneda(String moneda) {
		Moneda = moneda;
	}

	public String getSuplementos() {
		return suplementos;
	}

	public void setSuplementos(String suplementos) {
		this.suplementos = suplementos;
	}

	public Map<String, RoomTypeBean> getRoomsType() {
		if(roomsType == null){
			roomsType = new HashMap<String, RoomTypeBean>();
		}
		return roomsType;
	}
	
	public int getNumCuartos(){
		if(roomsType != null){
			int cantidad = 0;
			for ( RoomTypeBean rooms : roomsType.values()){
				cantidad += rooms.getCantidadMax();
			}
			return cantidad;
		}
		return 0;
	}

	public void setRoomsType(Map<String, RoomTypeBean> rooms) {
		this.roomsType = rooms;
	}

	public String getTiposComida() {
		if(this.tiposComida == null){
			getComidaSelect();
		}
		return tiposComida;
	}

	public void setTiposComida(String tiposComida) {
		this.tiposComida = tiposComida;
	}
	
	public void restartComidaSelect(){
		tiposComida = "";
		getComidaSelect();
	}
	
	public String getComidaSelect(){
		
//		String open = "<REP>";
//		String close = "</REP>";
//		if(name.equalsIgnoreCase("Banyan Tree Cabo Marques")){
//			System.out.println("  ");
//		}

		if((tiposComida == null || tiposComida.length() == 0) && roomsType != null){
			//Map<String, String> planes = new HashMap<String, String>();
			for(RoomTypeBean room : roomsType.values()){
				if(room.getPlanesComida() != null){
					//Map<String, String> tiposMap = room.getPlanesComida();
					//planes.putAll(tiposMap);
					if(room.getPlanComidaSelect() != null){
						comidaSelect = room.getPlanComidaSelect().getDescPlanComida().toUpperCase();
					}
				}
			}
//			for(String plan:planes.values()){
//				if(plan.indexOf(open) >=0 ){
//					plan = plan.substring(plan.indexOf(open)+open.length(),plan.indexOf(close));
//					comidaSelect = plan.toUpperCase();
//				}
////					else if(tiposComida == null || tiposComida.length()<=0){
////						tiposComida = plan;
////					}
//				else{
//					tiposComida = tiposComida +", "+ plan;
//				}
//			}
		}
		
		return comidaSelect;
		
		
	}
	
	public abstract BookingReserva getBookingReserva();
	
	public abstract BonoPDF getBonoPDF();
	
	public abstract HotelPlataformEnum getGlobalizerType();
	
	public abstract double getComision();
	
	public abstract double getComisionCliente();
	
	public abstract boolean updateInfo();
	
	public abstract double getPrecioAgenciaMx();
	
	public abstract Double getPrecioTotalMx();
	
	public String getGlobalizerName(){
		return getGlobalizerType().getName();
	}

//	public HTSHotelesPlatVo getHotelPlatBase() {
//		return hotelPlatBase;
//	}
//
//	public void setHotelPlatBase(HTSHotelesPlatVo hotelPlatBase) {
//		this.hotelPlatBase = hotelPlatBase;
//	}
	
	public abstract RoomTypeBean getRoomTypeSelected();

	public String getIdHotelTripAdv() {
		return idHotelTripAdv;
	}

	public void setIdHotelTripAdv(String idHotelTripAdv) {
		this.idHotelTripAdv = idHotelTripAdv;
	}

	public String getIdBusqueda() {
		return idBusqueda;
	}

	public void setIdBusqueda(String idBusqueda) {
		this.idBusqueda = idBusqueda;
	}

	public HotelDetailBean getHotelDetail() {
		return hotelDetail;
	}

	public void setHotelDetail(HotelDetailBean hotelDetail) {
		this.hotelDetail = hotelDetail;
	}

	public boolean isBookable() {
		return bookable;
	}

	public void setBookable(boolean bookable) {
		this.bookable = bookable;
	}

	public boolean isDescripcionMas() {
		return descripcionMas;
	}

	public void setDescripcionMas(boolean descripcionMas) {
		this.descripcionMas = descripcionMas;
	}

	public String getObservacionesHotel() {
		return observacionesHotel;
	}

	public void setObservacionesHotel(String observacionesHotel) {
		this.observacionesHotel = observacionesHotel;
	}

	public String getMsgAlerta() {
		return msgAlerta;
	}

	public void setMsgAlerta(String msgAlerta) {
		this.msgAlerta = msgAlerta;
	}

	public Double getPrecioAgencia() {
		return precioAgencia;
	}

	public void setPrecioAgencia(Double precioAgencia) {
		this.precioAgencia = precioAgencia;
	}

	public String getTerminosCondiciones() {
		return terminosCondiciones;
	}

	public void setTerminosCondiciones(String terminosCondiciones) {
		this.terminosCondiciones = terminosCondiciones;
	}

	public Double getPrecioNetoAux() {
		return precioNetoAux;
	}

	public void setPrecioNetoAux(Double precioNetoAux) {
		this.precioNetoAux = precioNetoAux;
	}

	public PoliticaCanBean getPoliticas() {
		return politicas;
	}

	public void setPoliticas(PoliticaCanBean politicas) {
		this.politicas = politicas;
	}

	@Override
	public String toString() {
		return "HotelBean [name=" + name + ", nameCompare=" + nameCompare + ", idHotel=" + idHotel + ", address="
				+ address + ", cityId=" + cityId + ", cityName=" + cityName + ", country=" + country
				+ ", categoriaDesc=" + categoriaDesc + ", idCategoria=" + idCategoria + ", categoriNum=" + categoriNum
				+ ", descripcion=" + descripcion + ", descripcionMin=" + descripcionMin + ", imageURL=" + imageURL
				+ ", availStatus=" + availStatus + ", precioTotalDia=" + precioTotalDia + ", precioTotalPublico="
				+ precioTotalPublico + ", precioTotal=" + precioTotal + ", precioNeto=" + precioNeto
				+ ", precioNetoAux=" + precioNetoAux + ", precioAgencia=" + precioAgencia + ", precioTotalMx="
				+ precioTotalMx + ", Moneda=" + Moneda + ", suplementos=" + suplementos + ", tiposComida=" + tiposComida
				+ ", comidaSelect=" + comidaSelect + ", color=" + color + ", pagoDirecto=" + pagoDirecto + ", bookable="
				+ bookable + ", idBusqueda=" + idBusqueda + ", existDetail=" + existDetail + ", hotelDetail="
				+ hotelDetail + ", roomsType=" + roomsType + ", hotelPlatBase=" + hotelPlatBase + ", idHotelTripAdv="
				+ idHotelTripAdv + ", descripcionMas=" + descripcionMas + ", observacionesHotel=" + observacionesHotel
				+ ", msgAlerta=" + msgAlerta + ", terminosCondiciones=" + terminosCondiciones + ", politicas="
				+ politicas + "]";
	}
	
	
}

