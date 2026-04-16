/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.contravel.data;

import java.io.Serializable;
import java.util.List;

import org.primefaces.event.map.OverlaySelectEvent;
import org.primefaces.model.map.DefaultMapModel;
import org.primefaces.model.map.MapModel;
import org.primefaces.model.map.Marker;

import com.contravel.lang.HotelPlataformEnum;

/**
 *
 * @author Gmtrejo
 */
public class HotelDetailBean implements Serializable
{

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String name = "";
    private String address = "";
    private String postalCode = "";
    private String state;
    private String city = "";
    private String cityId = "";
    private String province = "";
    private String zoneCode = "";
    private String zoneDesc= "";
    private String country = "";
    private String telephone = "";
    private String fax = "";
    private String descripcion;
    private String descripcionMin;
    private String image = "";
    private String categoria = "";
    private String idHotel = "";
    private String idGroupHotel;
    private Integer numCuartos;
    private int numPisos;
    private String availStatus;
    private String categoriaId = "";
    private String locationDesc = "";
    private String locationName = "";
    private String destino="";
    private String destinoId;
    private HotelPlataformEnum plataforma;
	private List<HotelFoto> imagesHotel;
    private List<HotelServicios> servicios;
    private List<HotelRestaurant> restaurat;
    private List<HotelCuratosTipos> tipoCuartos;
    private List<HotelInstalaciones> instalaciones;
    private List<HotelPuntosInteres> puntosInteres;
    
    private double latitude;
    private double longitude;
    
    private String checkinTime;
    private String checkoutTime;
    
    private MapModel advancedModel;
    
    private Marker marker;
    
    private boolean descripcionMas = true;

    public String getCenterMap(){
    	return latitude + ","+ longitude;
    }
    /**
     *
     * @return
     */
    public String getCategoriaId()
    {
        return categoriaId;
    }

    /**
     * 
     * @param idCategoria
     */
    public void setCategoriaId(String categoriaId)
    {
        this.categoriaId = categoriaId;
    }
    
    
    public String getZoneCode() {
		return zoneCode;
	}
	public void setZoneCode(String zoneCode) {
		this.zoneCode = zoneCode;
	}
	public String getZoneDesc() {
		return zoneDesc;
	}
	public void setZoneDesc(String zoneDesc) {
		this.zoneDesc = zoneDesc;
	}
	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}


    /**
     *
     * @return
     */
    public String getCategoria()
    {
        return categoria;
    }

    /**
     *
     * @param category
     */
    public void setCategoria(String categoria)
    {
        this.categoria = categoria;
    }

    public String getLocationDesc() {
		return locationDesc;
	}

	public void setLocationDesc(String locationDesc) {
		this.locationDesc = locationDesc;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	/**
     *
     * @return
     */
    public String getIdHotel()
    {
        return idHotel;
    }

    /**
     *
     * @param idHotel
     */
    public void setIdHotel(String idHotel)
    {
        this.idHotel = idHotel;
    }

    /**
     *
     * @return
     */
    public String getImage()
    {
        return image;
    }

    /**
     *
     * @param image
     */
    public void setImage(String image)
    {
        this.image = image;
    }

    public String getAvailStatus()
    {
        return availStatus;
    }

    /**
     *
     * @param availStatus
     */
    public void setAvailStatus(String availStatus)
    {
//        this.availStatus = availStatus;
//        //"A" para disponible 
//        //"R" para en peticion  
//        //"X" que indica que uno o varios dias esta en peticion y el resto disponible. Con la llamada GetRoomDetails
//        if (this.availStatus.compareTo("A") == 0) {
//            this.estado = "DISPONIBLE";
//        } else if (this.availStatus.compareTo("R") == 0) {
//            this.estado = "POR PETICION";
//        } else if (this.availStatus.compareTo("X") == 0) {
//            this.estado = "MIXTO";
//        }
    }


    /**
     *
     * @return
     */
    public String getAddress()
    {
        return address;
    }

    /**
     *
     * @param address
     */
    public void setAddress(String address)
    {
        this.address = address;
    }

    /**
     *
     * @return
     */
    public String getCity()
    {
        return city;
    }

    /**
     *
     * @param city
     */
    public void setCity(String city)
    {
        this.city = city;
    }

    public String getCityId() {
		return cityId;
	}

	public void setCityId(String cityId) {
		this.cityId = cityId;
	}

	/**
     *
     * @return
     */
    public String getCountry()
    {
        return country;
    }

    /**
     *
     * @param country
     */
    public void setCountry(String country)
    {
        this.country = country;
    }

    /**
     *
     * @return
     */
    public String getDescripcion()
    {
        
        if(descripcionMas){
        	return descripcion;
		}else{
			return descripcionMin;
		}
    }

    /**
     *
     * @param descripcion
     */
    public void setDescripcion(String descripcion)
    {
        this.descripcion = descripcion;
        if (descripcion != null && this.descripcion.contains("no disponible")) {
            this.descripcion = "";
        }
        if(descripcion != null){
	        if(this.descripcion.length() > 300){
				this.descripcionMin = this.descripcion.substring(0, 300)+"...";
			}else{
				this.descripcionMin = this.descripcion;
			}
        }
       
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

    /**
     *
     * @return
     */
    public String getFax()
    {
        return fax;
    }

    /**
     *
     * @param fax
     */
    public void setFax(String fax)
    {
        this.fax = fax;
    }


    /**
     *
     * @return
     */
    public String getName()
    {
        return name;
    }

    /**
     *
     * @param name
     */
    public void setName(String name)
    {
        this.name = name;
    }

    /**
     *
     * @return
     */
    public String getPostalCode()
    {
        return postalCode;
    }

    /**
     *
     * @param postalCOde
     */
    public void setPostalCode(String postalCOde)
    {
        this.postalCode = postalCOde;
    }

    /**
     *
     * @return
     */
    public String getProvince()
    {
        return province;
    }

    /**
     *
     * @param province
     */
    public void setProvince(String province)
    {
        this.province = province;
    }

    /**
     *
     * @return
     */
    public String getTelephone()
    {
        return telephone;
    }

    /**
     *
     * @param telephone
     */
    public void setTelephone(String telephone)
    {
        this.telephone = telephone;
    }
    
    public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	public double getLongitude() {
		return longitude;
	}

	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}

	public void setImagesHotel(List<HotelFoto> imagesHotel) {
		this.imagesHotel = imagesHotel;
	}

	public List<HotelFoto> getImagesHotel() {
		return imagesHotel;
	}

	public Integer getNumCuartos() {
		return numCuartos;
	}

	public void setNumCuartos(Integer numCuartos) {
		this.numCuartos = numCuartos;
	}

	public int getNumPisos() {
		return numPisos;
	}

	public void setNumPisos(int numPisos) {
		this.numPisos = numPisos;
	}

	public List<HotelServicios> getServicios() {
		return servicios;
	}

	public void setServicios(List<HotelServicios> servicios) {
		this.servicios = servicios;
	}
	
	public int getServiciosSize(){
		if(servicios != null){
			return servicios.size();
		}
		return 0;
	}
	
	public int getInstalacionesSize(){
		if(instalaciones != null){
			return instalaciones.size();
		}
		return 0;
	}

	public List<HotelRestaurant> getRestaurat() {
		return restaurat;
	}

	public void setRestaurat(List<HotelRestaurant> restaurat) {
		this.restaurat = restaurat;
	}

	public List<HotelCuratosTipos> getTipoCuartos() {
		return tipoCuartos;
	}

	public void setTipoCuartos(List<HotelCuratosTipos> tipoCuartos) {
		this.tipoCuartos = tipoCuartos;
	}

	public String getCheckinTime() {
		return checkinTime;
	}

	public void setCheckinTime(String checkinTime) {
		this.checkinTime = checkinTime;
	}

	public String getCheckoutTime() {
		return checkoutTime;
	}

	public void setCheckoutTime(String checkoutTime) {
		this.checkoutTime = checkoutTime;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public List<HotelInstalaciones> getInstalaciones() {
		return instalaciones;
	}

	public void setInstalaciones(List<HotelInstalaciones> instalaciones) {
		this.instalaciones = instalaciones;
	}

	public List<HotelPuntosInteres> getPuntosInteres() {
		return puntosInteres;
	}

	public void setPuntosInteres(List<HotelPuntosInteres> puntosInteres) {
		this.puntosInteres = puntosInteres;
	}

	public MapModel getAdvancedModel() {
		if(advancedModel== null){
			advancedModel = new DefaultMapModel();
		}
		return advancedModel;
	}
	public void setAdvancedModel(MapModel advancedModel) {
		this.advancedModel = advancedModel;
	}
	
	public void onMarkerSelect(OverlaySelectEvent event) {
//    	Marker select = (Marker) event.getOverlay();
//    	if(select != null && select.getData() != null){
    		marker = (Marker) event.getOverlay();
    	//}
    }
	public Marker getMarker() {
		return marker;
	}
	public void setMarker(Marker marker) {
		this.marker = marker;
	}
	public String getDescripcionMin() {
		return descripcionMin;
	}
	public void setDescripcionMin(String descripcionMin) {
		this.descripcionMin = descripcionMin;
	}
	public String getDestinoId() {
		return destinoId;
	}
	public void setDestinoId(String destinoId) {
		this.destinoId = destinoId;
	}
	public HotelPlataformEnum getPlataforma() {
		return plataforma;
	}
	public void setPlataforma(HotelPlataformEnum plataforma) {
		this.plataforma = plataforma;
	}
	public String getIdGroupHotel() {
		return idGroupHotel;
	}
	public void setIdGroupHotel(String idGroupHotel) {
		this.idGroupHotel = idGroupHotel;
	}
	
	@Override
	public String toString() {
		return "HotelDetailBean [name=" + name + ", address=" + address + ", postalCode=" + postalCode + ", state="
				+ state + ", city=" + city + ", cityId=" + cityId + ", province=" + province + ", zoneCode=" + zoneCode
				+ ", zoneDesc=" + zoneDesc + ", country=" + country + ", telephone=" + telephone + ", fax=" + fax
				+ ", descripcion=" + descripcion + ", descripcionMin=" + descripcionMin + ", image=" + image
				+ ", categoria=" + categoria + ", idHotel=" + idHotel + ", idGroupHotel=" + idGroupHotel
				+ ", numCuartos=" + numCuartos + ", numPisos=" + numPisos + ", availStatus=" + availStatus
				+ ", categoriaId=" + categoriaId + ", locationDesc=" + locationDesc + ", locationName=" + locationName
				+ ", destino=" + destino + ", destinoId=" + destinoId + ", plataforma=" + plataforma + ", imagesHotel="
				+ imagesHotel + ", servicios=" + servicios + ", restaurat=" + restaurat + ", tipoCuartos=" + tipoCuartos
				+ ", instalaciones=" + instalaciones + ", puntosInteres=" + puntosInteres + ", latitude=" + latitude
				+ ", longitude=" + longitude + ", checkinTime=" + checkinTime + ", checkoutTime=" + checkoutTime
				+ ", advancedModel=" + advancedModel + ", marker=" + marker + ", descripcionMas=" + descripcionMas
				+ "]";
	}
	
	
	
}
