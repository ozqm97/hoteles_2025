package com.contravel.data.hotel.avail;

import java.util.List;
import java.util.Map;

import com.contravel.data.HotelDetailBean;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.utils.BasicFunctions;

public class HotelAvailExt extends HotelAvail {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private boolean recomendado = false;
	
	private Double precioTotal = 0.0;
	private Double precioNetoAgencia = 0.0;
	private Double precioNeto = 0.0;
	private RegimenAvail planAlimentos;
	private Integer numCuartos = 0;
	private String msgAlert;
	private boolean reordenaChilds = false;
	
	private String nombreCompare = "";
	
	private Map<String, List<RoomAvail>> mapCuartos;
	
	private HotelDetailBean hotelDetail;
	
	private String urlTripAdv = "";
	
	private HotelPlataformEnum plataforma;
	
	private boolean showPromo;
	private boolean descripcionMas;
	private String descripcionHotelMin;
	
	public HotelAvailExt() {
		super();
	}

	public HotelAvailExt(HotelAvail hotel) {
		super(hotel.getNombre(), hotel.getHotelId(), hotel.getDistancia(), hotel.getSessionId(), hotel.getDescripcionHotel(), hotel.getDireccion(), hotel.getUbicacionGeo(), hotel.getDestinoId(), hotel.getCiudadId(),
				hotel.getCiudadNombre(), hotel.getPais(), hotel.getCategoriaDesc(), hotel.getCategoriaId(), hotel.getCategoriaNum(), hotel.getImageURL(), hotel.getPlataformaImg(), hotel.getEstatusDisponibilidad(),
				hotel.getPlataformaId(), hotel.getRatingTripAdvisor(), hotel.getCuarto(), hotel.getMaxchildage(), hotel.getMinchildage());
	}

	public Double getPrecioTotal(){
		
		if(precioTotal == null || precioTotal == 0.0){
			precioNetoAgencia = 0.0;
			precioNeto = 0.0;
			for(RoomAvail c: cuarto){
				
				RegimenAvail regimen = c.getRegimenSelect();
				
				// se usaba cuando se obtenia el precio total en un solo cuarto
//				if(precioTotal == 0.0 || precioTotal >  regimen.getPrecioPublico()){
//					precioTotal = regimen.getPrecioPublico();
//				}
				
//				if(getNombre().startsWith("VILLAS LA LUPITA")){
//					System.out.println("");
//				}
				
				//se suman las cantidades de los cuartos
				if(plataforma == HotelPlataformEnum.TYPE_LCI){
					precioTotal += regimen.getPrecioPublico()*c.getNumCuartos();
					precioNetoAgencia += regimen.getPrecioNetoAgencia()*c.getNumCuartos();
					precioNeto += regimen.getPrecioNeto()*c.getNumCuartos();
				}else{
					precioTotal += regimen.getPrecioPublico();
					precioNetoAgencia += regimen.getPrecioNetoAgencia();
					precioNeto += regimen.getPrecioNeto();
				}
				
			}
			precioTotal = BasicFunctions.getDecimal(2, precioTotal);
			precioNetoAgencia = BasicFunctions.getDecimal(2, precioNetoAgencia);
			precioNeto =  BasicFunctions.getDecimal(2, precioNeto);
		}
		
		return precioTotal;
	}
	
	public String getPrecioMU() {
		Double total = precioTotal - precioNetoAgencia;
		return BasicFunctions.formatNumber("###,###.##", total);
	}
	
	public Double getPrecioNetoAgencia(){
		
		if(precioNetoAgencia == null || precioNetoAgencia == 0.0){
			precioNetoAgencia = 0.0;
			precioNeto = 0.0;
			for(RoomAvail c: cuarto){
				
				RegimenAvail regimen = c.getRegimenSelect();
				
				// se usaba cuando se obtenia el precio total en un solo cuarto
//				if(precioTotal == 0.0 || precioTotal >  regimen.getPrecioPublico()){
//					precioTotal = regimen.getPrecioPublico();
//				}
				
				//se suman las cantidades de los cuartos
				if(plataforma == HotelPlataformEnum.TYPE_LCI){
					precioTotal += regimen.getPrecioPublico()*c.getNumCuartos();
					precioNetoAgencia += regimen.getPrecioNetoAgencia()*c.getNumCuartos();
					precioNeto += regimen.getPrecioNeto()*c.getNumCuartos();
				}else{
					precioTotal += regimen.getPrecioPublico();
					precioNetoAgencia += regimen.getPrecioNetoAgencia();
					precioNeto += regimen.getPrecioNeto();
				}
				
			}
			precioTotal = BasicFunctions.getDecimal(2, precioTotal);
			precioNetoAgencia = BasicFunctions.getDecimal(2, precioNetoAgencia);
			precioNeto =  BasicFunctions.getDecimal(2, precioNeto);
		}
		
		return precioNetoAgencia;
	}
	
	public void setPrecioTotal(Double precioTotal){
		this.precioTotal = precioTotal;
	}
	
	public RegimenAvail getPlanAlimentos(){
		
		if(planAlimentos == null){
			
			for(RoomAvail c: cuarto){
				
				RegimenAvail regimen = c.getRegimenSelect();
				if(precioTotal == 0.0 || precioTotal >=  regimen.getPrecioPublico()){
					planAlimentos = regimen;
				}
			}
		}
		
		return planAlimentos;
	}
	
	public Double getComisionCliente(){
		if(plataforma == HotelPlataformEnum.TYPE_RS){ 
			return VariablesApp.getDatosGenerales().getComisionRestel();
		}if(plataforma == HotelPlataformEnum.TYPE_HB){
			return VariablesApp.getDatosGenerales().getComisionHotelbeds();
		}else if(plataforma == HotelPlataformEnum.TYPE_BD){
			
			DatosGeneralesManaged datosManaged = VariablesApp.getDatosGenerales();
			
			if(datosManaged.getComisionHoteldo() != null){
				return datosManaged.getComisionHoteldo();
			}	
		}
		return 0d;
	}
	
	public boolean isShowPromo(){
		int porcentaje = getPlanAlimentos().getPorcentajePromo();
		//System.out.println(nombre +" "+porcentaje);
		if( porcentaje < 10 ){
			return false;
		}
		return showPromo;
	}
	
	public void setShowPromo(boolean showPromo){
		this.showPromo = showPromo;
	}
	
	public boolean isRecomendado() {
		return recomendado;
	}

	public void setRecomendado(boolean recomendado) {
		this.recomendado = recomendado;
	}
	
	public String getNombreCompare() {
		return nombreCompare;
	}

	public void setNombreCompare(String nombreCompare) {
		this.nombreCompare = nombreCompare;
	}
	
	public HotelPlataformEnum getPlataforma(){
		if(plataforma == null){
			plataforma = HotelPlataformEnum.toEnum(plataformaId);
		}
		return plataforma;
	}
	
	public String getPlataformaImgMin(){
		return getPlataforma().getPlataformaImgMin();
	}
	
	public String getMsgAlert() {
		return msgAlert;
	}

	public void setMsgAlert(String msgAlert) {
		this.msgAlert = msgAlert;
	}

	public boolean isReordenaChilds() {
		return reordenaChilds;
	}

	public void setReordenaChilds(boolean reordenaChilds) {
		this.reordenaChilds = reordenaChilds;
	}
	
	public Map<String, List<RoomAvail>> getMapCuartos() {
		return mapCuartos;
	}

	public void setMapCuartos(Map<String, List<RoomAvail>> mapCuartos) {
		this.mapCuartos = mapCuartos;
	}

	public Integer getNumCuartos(){
		
		if(numCuartos ==null || numCuartos == 0){
			for(RoomAvail c: cuarto){
				numCuartos += c.getNumCuartos();
			}
		}
		return numCuartos;
	}

	public void setNumCuartos(Integer numCuartos) {
		this.numCuartos = numCuartos;
	}

	public HotelDetailBean getHotelDetail() {
		return hotelDetail;
	}

	public void setHotelDetail(HotelDetailBean hotelDetail) {
		this.hotelDetail = hotelDetail;
	}
	public String getUrlTripAdv() {
		return urlTripAdv;
	}

	public void setUrlTripAdv(String urlTripAdv) {
		this.urlTripAdv = urlTripAdv;
	}
	
	public Integer getCategoriNumInt() {
		return categoriaNum.intValue();
	}

	public void setCategoriNumInt(Integer categoriNum) {
		//this.categoriNum = ;
	}
	public boolean isDescripcionMas() {
		return descripcionMas;
	}

	public void setDescripcionMas(boolean descripcionMas) {
		this.descripcionMas = descripcionMas;
	}
	
	public void changeDescMas(){
		if(descripcionMas){
			descripcionMas = false;
		}else{
			descripcionMas = true;
		}
	}
	
	public String getDescripcionHotelMin(){
		return descripcionHotelMin;
	}

	public void setDescripcionHotel(String descripcionHotel) {
		this.descripcionHotel = descripcionHotel;
		if(descripcionHotel != null && descripcionHotel.length() > 500){
			this.descripcionHotelMin = descripcionHotel.substring(0, 500)+"...";
		}else{
			this.descripcionHotelMin = descripcionHotel;
		}
	}

	@Override
	public String toString() {
		return "HotelAvailExt [recomendado=" + recomendado + ", precioTotal=" + precioTotal + ", precioNetoAgencia="
				+ precioNetoAgencia + ", precioNeto=" + precioNeto + ", planAlimentos=" + planAlimentos
				+ ", numCuartos=" + numCuartos + ", msgAlert=" + msgAlert + ", reordenaChilds=" + reordenaChilds
				+ ", nombreCompare=" + nombreCompare + ", mapCuartos=" + mapCuartos + ", hotelDetail=" + hotelDetail
				+ ", urlTripAdv=" + urlTripAdv + ", plataforma=" + plataforma + ", showPromo=" + showPromo
				+ ", descripcionMas=" + descripcionMas + ", descripcionHotelMin=" + descripcionHotelMin + "]";
	}
	
	
}
