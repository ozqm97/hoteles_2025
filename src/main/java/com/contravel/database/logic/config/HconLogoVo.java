package com.contravel.database.logic.config;

import java.io.InputStream;
import java.io.Serializable;
import java.sql.Blob;
import java.text.ParseException;
import java.util.Date;

import org.primefaces.model.StreamedContent;

import com.contravel.utils.BasicFunctions;

public class HconLogoVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int idLogo;
	private String cveAgencia;
	private String usuario;
	private String nombreOriginal;
	private String nombre;
	private Blob imgData;
	private int width;
	private boolean showOperator;
	private Date fchRegistro;
	private InputStream inputStream;
	private StreamedContent upfile;

	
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
	public int getIdLogo() {
		return idLogo;
	}
	public void setIdLogo(int idLogo) {
		this.idLogo = idLogo;
	}
	public String getCveAgencia() {
		return cveAgencia;
	}
	public void setCveAgencia(String cveAgencia) {
		this.cveAgencia = cveAgencia;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Blob getImgData() {
		return imgData;
	}
	public void setImgData(Blob imgData) {
		this.imgData = imgData;
	}
	public InputStream getInputStream() {
		return inputStream;
	}
	public void setInputStream(InputStream inputStream) {
		this.inputStream = inputStream;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public StreamedContent getUpfile() {
		return upfile;
	}
	public void setUpfile(StreamedContent upfile) {
		this.upfile = upfile;
	}
	public int getWidth() {
		return width;
	}
	public void setWidth(int width) {
		this.width = width;
	}
	public boolean isShowOperator() {
		return showOperator;
	}
	public void setShowOperator(boolean showOperator) {
		this.showOperator = showOperator;
	}
	public String getNombreOriginal() {
		return nombreOriginal;
	}
	public void setNombreOriginal(String nombreOriginal) {
		this.nombreOriginal = nombreOriginal;
	}	
}
