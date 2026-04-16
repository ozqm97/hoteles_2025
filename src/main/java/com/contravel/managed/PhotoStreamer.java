package com.contravel.managed;

import java.io.InputStream;
import java.sql.SQLException;

import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

import org.apache.log4j.Logger;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

import com.contravel.database.logic.HtsNovedadesDao;
import com.contravel.database.logic.HtsNovedadesVo;
import com.contravel.database.logic.config.HconLogoDao;
import com.contravel.database.logic.config.HconLogoVo;
import com.contravel.database.logic.config.HtsComentariosDao;
import com.contravel.database.logic.config.HtsComentariosVo;

public class PhotoStreamer {

	private StreamedContent fileContent;
	private static StreamedContent defaultFileContent;
	
	private static final Logger logger = Logger.getLogger( PhotoStreamer.class);
	
	 static
	 {
	  ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
	  InputStream inputStream = contextClassLoader.getResourceAsStream("images/mapa.png");
	  defaultFileContent = new DefaultStreamedContent(inputStream, "image/png");
	 }
	
	public StreamedContent getFileContent(){
		ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
		String photoId = externalContext.getRequestParameterMap().get("photo_id");
		if(photoId  == null || photoId.equals("")){
			fileContent = defaultFileContent;
		}else{
			int parsedId = Integer.parseInt(photoId);
			if(parsedId <= 0 ){
				fileContent = defaultFileContent;
			}else{
				try {
					//ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
					
					//InputStream inputStream = contextClassLoader.getResourceAsStream("resources/images/Photo - " + parsedId + ".png");
					
					HtsNovedadesVo novedad = HtsNovedadesDao.getFileById(parsedId);
					
					InputStream inputStream = novedad.getImgData().getBinaryStream();
					
					
					fileContent = new DefaultStreamedContent(inputStream, "image/png");
					//logger.info("Retrieved file content for image {}."+ parsedId);
					//System.out.println("Retrieved file content for image {}."+ parsedId);
				} catch (SQLException e) {
					//Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		}
		
	
		return fileContent;
	}
	
	public StreamedContent getFileContentComment(){
		ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
		String photoId = externalContext.getRequestParameterMap().get("photo_id_coment");
		if(photoId  == null || photoId.equals("")){
			fileContent = defaultFileContent;
		}else{
			int parsedId = Integer.parseInt(photoId);
			if(parsedId <= 0 ){
				fileContent = defaultFileContent;
			}else{
				try {
					//ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
					
					//InputStream inputStream = contextClassLoader.getResourceAsStream("resources/images/Photo - " + parsedId + ".png");
					
					HtsComentariosVo dato = HtsComentariosDao.getFileById(parsedId);
					
					InputStream inputStream = dato.getImgData().getBinaryStream();
					
					
					fileContent = new DefaultStreamedContent(inputStream, "image/png");
					//logger.info("Retrieved file content for image {}."+ parsedId);
					//System.out.println("Retrieved file content for image {}."+ parsedId);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		}
		
	
		return fileContent;
	}
	
	
	public StreamedContent getFileLogo(){
		ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
		String agenciaCve = externalContext.getRequestParameterMap().get("photo_id_logo");
		if(agenciaCve  == null || agenciaCve.equals("")){
			fileContent = defaultFileContent;
		}else{
				try {
					//ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
					
					//InputStream inputStream = contextClassLoader.getResourceAsStream("resources/images/Photo - " + parsedId + ".png");
					
					HconLogoVo dato = HconLogoDao.getFileById(agenciaCve);
					
					InputStream inputStream = dato.getImgData().getBinaryStream();
					
					
					fileContent = new DefaultStreamedContent(inputStream, "image/png");
					//logger.info("Retrieved file content for image {}."+ parsedId);
					//System.out.println("Retrieved file content for image {}."+ parsedId);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
		}
		
	
		return fileContent;
	}
	
	public void setFileContent(StreamedContent fileContent){
		this.fileContent = fileContent;
	}
	
}
