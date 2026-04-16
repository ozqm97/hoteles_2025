package com.contravel.database.logic;

import java.io.InputStream;
import java.io.Serializable;
import java.sql.Blob;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;

import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

import com.contravel.database.logic.HtsNovedadesDao.TipoNovedadEnum;
import com.contravel.utils.BasicFunctions;

public class HtsNovedadesVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int idNovedad;
	private String cveNovedad;
	private int orden;
	private String descripcion;
	private Blob imgData;
	private InputStream inputStream;
	private TipoNovedadEnum tipoDato;
	private String estatus;
	private Date fchPublicacion;
	private Date fchRegistro;
	private Date vigencia;
	
	public int getIdNovedad() {
		return idNovedad;
	}
	public void setIdNovedad(int idNovedad) {
		this.idNovedad = idNovedad;
	}
	public String getCveNovedad() {
		return cveNovedad;
	}
	public void setCveNovedad(String cveNovedad) {
		this.cveNovedad = cveNovedad;
	}
	public int getOrden() {
		return orden;
	}
	public void setOrden(int orden) {
		this.orden = orden;
	}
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
	public TipoNovedadEnum getTipoDato() {
		return tipoDato;
	}
	public void setTipoDato(TipoNovedadEnum tipoDato) {
		this.tipoDato = tipoDato;
	}
	public Date getFchPublicacion() {
		return fchPublicacion;
	}
	public void setFchPublicacion(Date fchPublicacion) {
		this.fchPublicacion = fchPublicacion;
	}
	
	private String fchPublicacionStr;
	
	public String getFchPublicacionStr(){
		if(fchPublicacion!=null && fchPublicacionStr==null){
			try {
				fchPublicacionStr = BasicFunctions.dateToString(fchPublicacion, "dd 'de' MMMM 'de' yyyy");
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return fchPublicacionStr;
	}
	public Date getFchRegistro() {
		return fchRegistro;
	}
	public void setFchRegistro(Date fchRegistro) {
		this.fchRegistro = fchRegistro;
	}
	public Date getVigencia() {
		return vigencia;
	}
	public void setVigencia(Date vigencia) {
		this.vigencia = vigencia;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public InputStream getInputStream() {
		return inputStream;
	}
	public void setInputStream(InputStream inputStream) {
		this.inputStream = inputStream;
	}
	
	private StreamedContent imageStreamed;
	
	public StreamedContent getImage(){
		
		//InputStream is = new ByteArrayInputStream(imgData.getBinaryStream());
		
		//InputStream binaryStream;
		try {
			
			if(imageStreamed != null){
			
				return imageStreamed;
				
			}else if(imgData != null){
				//binaryStream = imgData.getBinaryStream(0, imgData.length());
				
				byte[] imageByte = imgData.getBytes(1l, (int)imgData.length());
				
				imageStreamed = new DefaultStreamedContent(imgData.getBinaryStream(),"image/png");
				
				imgData.free();
				
				return imageStreamed;
			
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
		
	}
	@Override
	public String toString() {
		return "HtsNovedadesVo [idNovedad=" + idNovedad + ", cveNovedad=" + cveNovedad + ", orden=" + orden
				+ ", descripcion=" + descripcion + ", imgData=" + imgData + ", inputStream=" + inputStream
				+ ", tipoDato=" + tipoDato + ", estatus=" + estatus + ", fchPublicacion=" + fchPublicacion
				+ ", fchRegistro=" + fchRegistro + ", vigencia=" + vigencia + ", fchPublicacionStr=" + fchPublicacionStr
				+ ", imageStreamed=" + imageStreamed + "]";
	}
	
	
}
