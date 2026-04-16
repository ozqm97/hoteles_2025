package com.contravel.db.hoteles;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.contravel.lang.HotelPlataformEnum;

@Entity
@Table(name="hts_categorias2")
public class HtsCategorias {
	
	@Id
	@Column(name="ID_CATEGORIA")
	private Integer idCategoria;
	@Column(name="CLAVE")
	private String clave;
	@Column(name="NUM_CATEGORIA")
	private Integer numCategoria;
	@Column(name="DESCRIPCION")
	private String descripcion;
	@Column(name="NOMBRE")
	private String nombre;
	@Column(name="CAT_PLATAFORMA_ID")
	private Integer plataformaId;
	
	@Transient
	private HotelPlataformEnum plataforma;

	public HotelPlataformEnum getPlataforma() {
		if(plataforma == null){
			plataforma = HotelPlataformEnum.toEnum(plataformaId);
		}
		return plataforma;
	}

	public void setPlataforma(HotelPlataformEnum plataforma) {
		this.plataforma = plataforma;
	}

	public Integer getIdCategoria() {
		return idCategoria;
	}

	public void setIdCategoria(Integer idCategoria) {
		this.idCategoria = idCategoria;
	}

	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

	public Integer getNumCategoria() {
		return numCategoria;
	}

	public void setNumCategoria(Integer numCategoria) {
		this.numCategoria = numCategoria;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Integer getPlataformaId() {
		return plataformaId;
	}

	public void setPlataformaId(Integer plataformaId) {
		this.plataformaId = plataformaId;
	}

}
