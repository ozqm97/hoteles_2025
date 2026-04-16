package com.contravel.data.hotel.avail;

import java.io.Serializable;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

import com.contravel.data.hotel.avail.GeoLocation;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {
		"nombre", 
		"hotelId", 
		"plataformaId", 
		"direccion",
		"descripcionHotel",
		"destinoId",
		"ciudadId",
		"ciudadNombre",
		"pais",
		"categoriaDesc",
		"categoriaId",
		"categoriaNum",
		"imageURL",
		"plataformaImg",
		"estatusDisponibilidad",
		"ratingTripAdvisor",
		"ubicacionGeo",
		"distancia",
		"cuarto",
		"sessionId",
		"maxchildage",
		"minchildage"}
		)
@XmlRootElement(name = "hotel")
public class HotelAvail implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@XmlElement
	protected String nombre = "";
	@XmlElement
	protected String hotelId = "";
	@XmlElement
	protected Double distancia;
	@XmlElement
	protected String sessionId = "";
	@XmlElement
	protected String descripcionHotel = "";
	@XmlElement
	protected String direccion = "";
	@XmlElement
	protected GeoLocation ubicacionGeo;
	@XmlElement
	protected String destinoId = "";
	@XmlElement
	protected String ciudadId = "";
	@XmlElement
	protected String ciudadNombre = "";
	@XmlElement
	protected String pais = "";
	@XmlElement
	protected String categoriaDesc = "";
	@XmlElement
	protected String categoriaId = "";
	@XmlElement
	protected Double categoriaNum;
	@XmlElement
	protected String imageURL = "";
	@XmlElement
	protected String plataformaImg;
	@XmlElement
	protected String estatusDisponibilidad = "";
	@XmlElement
	protected int plataformaId;
	@XmlElement
	protected Float ratingTripAdvisor;
	@XmlElement
	protected List<RoomAvail> cuarto;
	@XmlElement
	protected Integer maxchildage;
	@XmlElement
	protected Integer minchildage;
	
	public HotelAvail(){
		
	}

	public HotelAvail(String nombre, String hotelId, Double distancia, String sessionId, String descripcionHotel,
			String direccion, GeoLocation ubicacionGeo, String destinoId, String ciudadId, String ciudadNombre,
			String pais, String categoriaDesc, String categoriaId, Double categoriaNum, String imageURL,
			String plataformaImg, String estatusDisponibilidad, int plataformaId, Float ratingTripAdvisor,
			List<RoomAvail> cuarto, Integer maxchildage, Integer minchildage) {
		super();
		this.nombre = nombre;
		this.hotelId = hotelId;
		this.distancia = distancia;
		this.sessionId = sessionId;
		this.descripcionHotel = descripcionHotel;
		this.direccion = direccion;
		this.ubicacionGeo = ubicacionGeo;
		this.destinoId = destinoId;
		this.ciudadId = ciudadId;
		this.ciudadNombre = ciudadNombre;
		this.pais = pais;
		this.categoriaDesc = categoriaDesc;
		this.categoriaId = categoriaId;
		this.categoriaNum = categoriaNum;
		this.imageURL = imageURL;
		this.plataformaImg = plataformaImg;
		this.estatusDisponibilidad = estatusDisponibilidad;
		this.plataformaId = plataformaId;
		this.ratingTripAdvisor = ratingTripAdvisor;
		this.cuarto = cuarto;
		this.maxchildage = maxchildage;
		this.minchildage = minchildage;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getHotelId() {
		return hotelId;
	}

	public void setHotelId(String hotelId) {
		this.hotelId = hotelId;
	}

	public String getSessionId() {
		return sessionId;
	}

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	public String getDescripcionHotel() {
		return descripcionHotel;
	}

	public void setDescripcionHotel(String descripcionHotel) {
		this.descripcionHotel = descripcionHotel;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public GeoLocation getUbicacionGeo() {
		return ubicacionGeo;
	}

	public void setUbicacionGeo(GeoLocation ubicacionGeo) {
		this.ubicacionGeo = ubicacionGeo;
	}

	public String getDestinoId() {
		return destinoId;
	}

	public void setDestinoId(String destinoId) {
		this.destinoId = destinoId;
	}

	public String getCiudadId() {
		return ciudadId;
	}

	public void setCiudadId(String ciudadId) {
		this.ciudadId = ciudadId;
	}

	public String getCiudadNombre() {
		return ciudadNombre;
	}

	public void setCiudadNombre(String ciudadNombre) {
		this.ciudadNombre = ciudadNombre;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public String getCategoriaDesc() {
		return categoriaDesc;
	}

	public void setCategoriaDesc(String categoriaDesc) {
		this.categoriaDesc = categoriaDesc;
	}

	public String getCategoriaId() {
		return categoriaId;
	}

	public void setCategoriaId(String categoriaId) {
		this.categoriaId = categoriaId;
	}

	public Double getCategoriaNum() {
		return categoriaNum;
	}

	public void setCategoriaNum(Double categoriaNum) {
		this.categoriaNum = categoriaNum;
	}

	public String getImageURL() {
		return imageURL;
	}

	public void setImageURL(String imageURL) {
		this.imageURL = imageURL;
	}

	public String getEstatusDisponibilidad() {
		return estatusDisponibilidad;
	}

	public void setEstatusDisponibilidad(String estatusDisponibilidad) {
		this.estatusDisponibilidad = estatusDisponibilidad;
	}
	
	public Float getRatingTripAdvisor() {
		return ratingTripAdvisor;
	}

	public void setRatingTripAdvisor(Float ratingTripAdvisor) {
		this.ratingTripAdvisor = ratingTripAdvisor;
	}

	public List<RoomAvail> getCuarto() {
		return cuarto;
	}

	public void setCuarto(List<RoomAvail> cuarto) {
		this.cuarto = cuarto;
	}
	
	public int getPlataformaId() {
		return plataformaId;
	}

	public void setPlataformaId(int plataformaId) {
		this.plataformaId = plataformaId;
	}

	public String getPlataformaImg() {
		return plataformaImg;
	}

	public void setPlataformaImg(String plataformaImg) {
		this.plataformaImg = plataformaImg;
	}

	public Double getDistancia() {
		return distancia;
	}

	public void setDistancia(Double distancia) {
		this.distancia = distancia;
	}

	public Integer getMaxchildage() {
		return maxchildage;
	}

	public void setMaxchildage(Integer maxchildage) {
		this.maxchildage = maxchildage;
	}

	public Integer getMinchildage() {
		return minchildage;
	}

	public void setMinchildage(Integer minchildage) {
		this.minchildage = minchildage;
	}

	@Override
	public String toString() {
		return "HotelAvail [nombre=" + nombre + ", hotelId=" + hotelId + ", distancia=" + distancia + ", sessionId="
				+ sessionId + ", descripcionHotel=" + descripcionHotel + ", direccion=" + direccion + ", ubicacionGeo="
				+ ubicacionGeo + ", destinoId=" + destinoId + ", ciudadId=" + ciudadId + ", ciudadNombre="
				+ ciudadNombre + ", pais=" + pais + ", categoriaDesc=" + categoriaDesc + ", categoriaId=" + categoriaId
				+ ", categoriaNum=" + categoriaNum + ", imageURL=" + imageURL + ", plataformaImg=" + plataformaImg
				+ ", estatusDisponibilidad=" + estatusDisponibilidad + ", plataformaId=" + plataformaId
				+ ", ratingTripAdvisor=" + ratingTripAdvisor + ", cuarto=" + cuarto + ", maxchildage=" + maxchildage
				+ ", minchildage=" + minchildage + "]";
	}
	
	
	
}
