package com.contravel.database.logic.config;

import java.io.InputStream;
import java.io.Serializable;
import java.sql.Blob;
import java.text.ParseException;
import java.util.Date;


import com.contravel.data.SearchVo;
import com.contravel.database.logic.config.HtsComentariosDao.TypeCommentEnum;
import com.contravel.utils.BasicFunctions;

public class HtsComentariosVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int idComentario;
	private String cveAgencia;
	private String usuario;
	private String descripcion;
	private Blob imgData;
	private int fileType;
	private TypeCommentEnum tipoDato;
	private String estatus;
	private String titulo;
	private String nombre = "";
	private Integer rating = 0;
	private Date fchRegistro;
	private InputStream inputStream;
	
	private String archivoNombre;
	
	private boolean imageFile;
	
	private SearchVo search;
	
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Blob getImgData() {
		return imgData;
	}
	public void setImgData(Blob imgData) {
		this.imgData = imgData;
	}
	
	private String fchRegistroStr;
	
	public String getFchRegistroStr(){
		if(fchRegistroStr==null){
			try {
				fchRegistroStr = BasicFunctions.dateToString(fchRegistro, "dd MMMM yyyy HH:mm:ss");
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return fchRegistroStr;
	}
	public Date getFchRegistro() {
		return fchRegistro;
	}
	public void setFchRegistro(Date fchRegistro) {
		this.fchRegistro = fchRegistro;
	}
	public int getIdComentario() {
		return idComentario;
	}
	public void setIdComentario(int idComentario) {
		this.idComentario = idComentario;
	}
	public String getCveAgencia() {
		return cveAgencia;
	}
	public void setCveAgencia(String cveAgencia) {
		this.cveAgencia = cveAgencia;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public TypeCommentEnum getTipoDato() {
		return tipoDato;
	}
	public void setTipoDato(TypeCommentEnum tipoDato) {
		this.tipoDato = tipoDato;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public InputStream getInputStream() {
		return inputStream;
	}
	public void setInputStream(InputStream inputStream) {
		this.inputStream = inputStream;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public String getArchivoNombre() {
		return archivoNombre;
	}
	public void setArchivoNombre(String archivoNombre) {
		this.archivoNombre = archivoNombre;
	}
	public int getFileType() {
		return fileType;
	}
	public void setFileType(int image) {
		this.fileType = image;
	}
	public Integer getRating() {
		return rating;
	}
	public void setRating(Integer rating) {
		this.rating = rating;
	}
	public SearchVo getSearch() {
		return search;
	}
	public void setSearch(SearchVo search) {
		this.search = search;
	}
}
