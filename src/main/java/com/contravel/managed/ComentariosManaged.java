package com.contravel.managed;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.RateEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;
import org.primefaces.model.UploadedFile;

import com.contravel.utils.FileHelperXML;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.logic.config.HtsComentariosDao;
import com.contravel.database.logic.config.HtsComentariosVo;
import com.contravel.database.logic.config.HtsComentariosDao.TypeCommentEnum;
import com.contravel.database.logic.HtsRatingDao;
import com.contravel.database.logic.HtsRatingVo;
import com.contravel.email.EmailUtils;
import com.contravel.email.EmailsDaoJdbc;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

public class ComentariosManaged implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private static final Logger logger = Logger.getLogger( ComentariosManaged.class);
	
	
	private String PATH_CARGA;
	
	private HtsComentariosVo comentarioNuevo;
	
	private String tipoDatoNew;
	
	private UsuarioSesion userBean;
	
	private boolean showFile;
	
	private double starsAverage;
	
	private double starsAverageAdjust;
	
	private List<HtsComentariosVo> comentarios;
	
	private Integer rating;
	
	private boolean isRated;
	
	private FileHelperXML fileXml;
	
	private EmailsDaoJdbc email;
	
	private String fileName;
	
	private StreamedContent fileStream;
	
	private int imageIdComment;
	
	public ComentariosManaged(){
		
		FacesContext fc = FacesContext.getCurrentInstance();
		javax.servlet.ServletContext servletContext = (javax.servlet.ServletContext)fc.getExternalContext().getContext();
		PATH_CARGA = (String) servletContext.getRealPath("/");
		
		comentarioNuevo = new HtsComentariosVo();
		
		HttpSession session = FacesContextUtils.getSession();
		userBean = (UsuarioSesion)session.getAttribute("usuarioSesionForm");
		
		fileXml = new FileHelperXML(VariablesApp.RUTA_PLANTILLAS);
		email = new EmailsDaoJdbc();
		
		tipoDatoNew = TypeCommentEnum.TYPE_COMENTARIO.getName();
		comentarioNuevo.setTipoDato(TypeCommentEnum.TYPE_COMENTARIO);
		
		//reloadData();
		
	}
	
	
	
	public void addNewItemFile(FileUploadEvent event) {
		
		try{
			InputStream inputStream = event.getFile().getInputstream();
			UploadedFile file = event.getFile();
			
			String time = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "ddmmss_");
			
			String extension = "";
			int i = file.getFileName().lastIndexOf('.');
			if (i > 0) {
				 extension = file.getFileName().substring(i+1);
				 if(!(extension.equalsIgnoreCase("doc") || extension.equalsIgnoreCase("docx") || extension.equalsIgnoreCase("pdf"))){
					comentarioNuevo.setFileType(1);
				 }else{
					 comentarioNuevo.setFileType(2);
				 }
			}
			
			fileName = "Archivo: "+file.getFileName();
			
			comentarioNuevo.setArchivoNombre(time+"fileComment."+extension);
			
			String path = PATH_CARGA+"files/";
			
			OutputStream out = new FileOutputStream(new File(path, comentarioNuevo.getArchivoNombre()));
			int read = 0;
			byte[] bytes = new byte[1024];
			
			inputStream.close();
			inputStream = event.getFile().getInputstream();
			
			while ((read = inputStream.read(bytes)) != -1) {
			    out.write(bytes, 0, read);
			}
			
			out.flush();
			out.close();
			
			
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Imagen Agregada","");
			FacesContext.getCurrentInstance().addMessage("msgMenu",message);

			
		}catch (Exception e){
			e.printStackTrace();
		}
    }
	
	public void saveComment(){
		
		if(comentarioNuevo.getTitulo() == null || comentarioNuevo.getTitulo().isEmpty()){
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Ingrese un titulo","");
			FacesContext.getCurrentInstance().addMessage("msgMenu",message);
			return;
		}
		if(comentarioNuevo.getDescripcion() == null || comentarioNuevo.getDescripcion().length() < 5){
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Ingrese una descripción","");
			FacesContext.getCurrentInstance().addMessage("msgMenu",message);
			return;
		}
		
		try{
			comentarioNuevo.setCveAgencia(userBean.getAgencia().getReferencia());
			comentarioNuevo.setUsuario(userBean.getUsuario());
			comentarioNuevo.setEstatus("NUEVO");
			comentarioNuevo.setTipoDato(TypeCommentEnum.toEnum(tipoDatoNew));
			//item.setFchPublicacion(fechaPublicacion);
			
			if(comentarioNuevo.getArchivoNombre() != null && !comentarioNuevo.getArchivoNombre().isEmpty() && comentarioNuevo.getTipoDato() == TypeCommentEnum.TYPE_ERROR ){
				
				String path = PATH_CARGA+"files/"+comentarioNuevo.getArchivoNombre();
				File archivo = new File(path);
				if(archivo.exists()){
				FileInputStream input = new FileInputStream(archivo);
					
					comentarioNuevo.setInputStream(input);
				}
			}
			
			if(rating != null && rating > 0){
				HtsRatingVo ratingVo = new HtsRatingVo();
				ratingVo.setCveAgencia(userBean.getAgencia().getReferencia());
				ratingVo.setUsuario(userBean.getUsuario());
				ratingVo.setPuntos(this.rating);
				ratingVo.setEstatus("ACTIVO");
				
				HtsRatingDao.insertRecord(ratingVo);
				
				//isRated = true;
				comentarioNuevo.setRating(rating);
				rating = null;
			}
			
			boolean enviado = HtsComentariosDao.insertRecord(comentarioNuevo);
			
			if(enviado){
				enviarEmail(comentarioNuevo);
			}
			
			comentarioNuevo = new HtsComentariosVo();
			fileName = "";
			
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Comentario Enviado","");
			FacesContext.getCurrentInstance().addMessage("msgMenu",message);
				
		}catch (Exception e){
			e.printStackTrace();
		}
	}
	
	private void enviarEmail(HtsComentariosVo comentario) {
		
		if(comentario.getRating() <= 5 || comentario.getTipoDato() == TypeCommentEnum.TYPE_ERROR){
			
			String textHtml = generaHtmlCancelacion(comentario);
			
			String emails = VariablesApp.getParameterInmediate("EMAIL_NOTIFY_COMMENTS");
			
			List<String> imgs = null;
			String pathFile = null;
			if(comentario.getArchivoNombre()!=null && comentario.getFileType() == 1){
				String path = PATH_CARGA+"files/"+comentario.getArchivoNombre();
				
				imgs = new ArrayList<String>();
				imgs.add(path+"-imgComment@contravel");
			}else if(comentario.getArchivoNombre()!=null && comentario.getFileType() == 2){
				pathFile = PATH_CARGA+"files/"+comentario.getArchivoNombre();
			}
			
			boolean enviado = email.sendHtmlMail(emails, "", "",  VariablesApp.getEmailContravel(), "Nuevo comentario hoteles", textHtml, imgs, pathFile, comentario.getArchivoNombre());
			
		}
		
	}

	public String generaHtmlCancelacion(HtsComentariosVo comentario){
		
		//ReporteAgente reporte = new ReporteAgente();
		
		try{
			List<String> lineas = fileXml.readFileLines("plantillaComentario.html");
			StringBuffer sb = new StringBuffer();
			
			//cancelaciones
			String linea = "<td style=\"font-size:12px;	line-height:12px;\">%s</td>";
			
			//Proximas Cancelaciones
			sb = new StringBuffer();
			linea = "<td style=\"font-size:12px;	line-height:12px;\">%s</td>";
			
			sb.append("<tr>"+String.format(linea, comentario.getTipoDato().getName()));
			sb.append(String.format(linea, comentario.getCveAgencia()));
			sb.append(String.format(linea, comentario.getNombre()!= null? comentario.getNombre():""));
			sb.append(String.format(linea, comentario.getRating()!= null? comentario.getRating():""));
			sb.append("</tr>");
				
			
			Map<String,String> parametros = new HashMap<String, String>();
			parametros.put("DATOS_MSG", sb.toString());
			parametros.put("TITULO", comentario.getTitulo());
			if(comentario.getSearch() != null){
				parametros.put("MENSAJE", comentario.getDescripcion()+" <br/> "+comentario.getSearch().getDestinoName()+" <br/> " +
						""+comentario.getSearch().getFechaEntrada()+" <br/> "+comentario.getSearch().getFechaSalida());
			}else{
				parametros.put("MENSAJE", comentario.getDescripcion());
			}
			
			for(int i = 0; i < lineas.size(); i++){
				String newLine = EmailUtils.replaceWordLine(lineas.get(i), parametros);
				lineas.set(i, newLine);
			}
			
			StringBuffer lineasTxt = new StringBuffer();
			for(String lin :lineas){
				lineasTxt.append(lin);
			}
			
			return lineasTxt.toString();
			
		}catch(Exception e){
			logger.debug("No se pudo crear el html",e);
		}
		
		return null;
	}
	
	public void preparaArchivo(Integer idFile) {
		try{
			HtsComentariosVo fileComentario = HtsComentariosDao.getFileById(idFile);
			InputStream inputStream = fileComentario.getImgData().getBinaryStream();
			
			
			fileStream = new DefaultStreamedContent(inputStream, "application/octet-stream", fileComentario.getArchivoNombre());
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public StreamedContent getFileStream() {
		return fileStream;
	}

	public String reloadData(){
		starsAverage = HtsRatingDao.getRating();
		starsAverageAdjust = HtsRatingDao.getRatingAdjust();
		comentarios = HtsComentariosDao.searchAll();
		return "";
	}
	
	public HtsComentariosVo getComentarioNuevo() {
		return comentarioNuevo;
	}

	public void setComentarioNuevo(HtsComentariosVo comentarioNuevo) {
		this.comentarioNuevo = comentarioNuevo;
	}
	
	public String getTipoDatoNew() {
		return tipoDatoNew;
	}
	
	public void setTipoDatoNew(String tipoDatoNew) {
		this.tipoDatoNew = tipoDatoNew;
	}
	
	public void selectRadioItem(){
		if(TypeCommentEnum.TYPE_ERROR.getName().equals(tipoDatoNew) ){
			showFile = true;
		}else{
			showFile = false;
		}
	}

	public boolean isShowFile() {
		return showFile;
	}

	public void setShowFile(boolean showFile) {
		this.showFile = showFile;
	}
	
	public double getStarsAverage() {
		return starsAverage;
	}

	public void setStarsAverage(double starsAverage) {
		this.starsAverage = starsAverage;
	}
	
	public double getStarsAverageAdjust() {
		return starsAverageAdjust;
	}

	public void setStarsAverageAdjust(double starsAverageAdjust) {
		this.starsAverageAdjust = starsAverageAdjust;
	}
	public List<HtsComentariosVo> getComentarios() {
		return comentarios;
	}

	public void setComentarios(List<HtsComentariosVo> comentarios) {
		this.comentarios = comentarios;
	}
	
	public void onrate(RateEvent rateEvent) {
		
//		HtsRatingVo rating = new HtsRatingVo();
//		rating.setCveAgencia(userBean.getAgencia().getReferencia());
//		rating.setUsuario(userBean.getUsua());
//		rating.setPuntos(((Integer) rateEvent.getRating()).intValue());
//		rating.setEstatus("ACTIVO");
//		
//		HtsRatingDao.insertRecord(rating);
//		
//		FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Enviado","");
//		FacesContext.getCurrentInstance().addMessage(null,message);
		
//		isRated = true;
	}
	
	public Integer getRating() {
		return rating;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}

	public boolean isRated() {
		return isRated;
	}

	public void setRated(boolean isRated) {
		this.isRated = isRated;
	}
	
	public String getFileName() {
		return fileName;
	}
	
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}



	public int getImageIdComment() {
		return imageIdComment;
	}



	public void setImageIdComment(int imageIdComment) {
		this.imageIdComment = imageIdComment;
	}
}
