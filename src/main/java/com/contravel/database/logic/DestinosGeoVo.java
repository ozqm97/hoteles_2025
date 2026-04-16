package com.contravel.database.logic;

import java.io.Serializable;
import java.text.ParseException;
import java.util.Date;

import com.contravel.utils.BasicFunctions;

public class DestinosGeoVo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int idDestinosGeo;
	private int catPaisId;
	private String nombre;
	private String usuario;
	private String estatus;
	private String latitud;
	private String longitud;
	private Date fchRegistro;
	private Date fchUpdate;
	private String fchUpdateStr;
	
	public int getIdDestinosGeo() {
		return idDestinosGeo;
	}

	public void setIdDestinosGeo(int idDestinosGeo) {
		this.idDestinosGeo = idDestinosGeo;
	}

	public int getCatPaisId() {
		return catPaisId;
	}

	public void setCatPaisId(int catPaisId) {
		this.catPaisId = catPaisId;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getLatitud() {
		return latitud;
	}

	public void setLatitud(String latitud) {
		this.latitud = latitud;
	}

	public String getLongitud() {
		return longitud;
	}

	public void setLongitud(String longitud) {
		this.longitud = longitud;
	}

	public Date getFchRegistro() {
		return fchRegistro;
	}

	public void setFchRegistro(Date fchRegistro) {
		this.fchRegistro = fchRegistro;
	}

	public Date getFchUpdate() {
		return fchUpdate;
	}

	public void setFchUpdate(Date fchUpdate) {
		this.fchUpdate = fchUpdate;
	}

	public String getFchUpdateStr() {
		return fchUpdateStr;
	}

	public void setFchUpdateStr(String fchUpdateStr) {
		this.fchUpdateStr = fchUpdateStr;
	}

	public String getFchPublicacionStr(){
		if(fchUpdateStr!=null && fchUpdateStr==null){
			try {
				fchUpdateStr = BasicFunctions.dateToString(fchUpdate, "dd 'de' MMMM 'de' yyyy");
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return fchUpdateStr;
	}
	
}
