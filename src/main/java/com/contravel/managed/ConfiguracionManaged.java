package com.contravel.managed;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;
import org.primefaces.model.UploadedFile;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.database.logic.config.HconLogoDao;
import com.contravel.database.logic.config.HconLogoVo;
import com.contravel.database.params.ParamAgenciaDao;
import com.contravel.database.params.ParamAgenciaVo;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.service.bono.BonoFunctions;
import com.contravel.service.bono.ServicioBono;
import com.contravel.utils.BasicFunctions;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfWriter;

public class ConfiguracionManaged implements Serializable {

	
	public static final Logger logger = Logger.getLogger( ConfiguracionManaged.class ); 
	
	private static final long serialVersionUID = 1L;
	
	private Double comisionAgencia;
	
	private DatosGeneralesManaged datosGenerales;
	
	private String cveAgencia;
	
	private boolean logo;
	
	private boolean showOperator;
	
	private boolean descComision;
	
	private HconLogoVo currentLogo;
	
	private int size = 110;
	
	private String RUTA_BONO_EJEMPLO= "/softw/app/contravel/hotelesPlus/archivos/bonoEjemplo/";
	
	private boolean firstShow = true;

	public ConfiguracionManaged(){
		HttpSession session = FacesContextUtils.getSession();
		datosGenerales = (DatosGeneralesManaged)session.getAttribute("datosGenerales");
		
		comisionAgencia = datosGenerales.getComisionRestel();
		
		descComision = datosGenerales.isDescComisionBancaria();
		
		logoNuevo = new HconLogoVo();
		
		cveAgencia = datosGenerales.getFormBeanUser().getAgencia().getReferencia();
		
		currentLogo = HconLogoDao.getFileById(cveAgencia);
		
		if(currentLogo!=null){
			logo = true;
			showOperator = currentLogo.isShowOperator();
			size = currentLogo.getWidth();
		}
		FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "La utilidad esta configurada en:", "   "+comisionAgencia+" % " );
		FacesContext.getCurrentInstance().addMessage(null,message);
	}

	public Double getComision() {
		return comisionAgencia;
	}

	public void setComision(Double comision) {
		this.comisionAgencia = comision;
	}
	
	public boolean getContainCharge() {
		if(firstShow) {
			return true;
		}else {	
			return false;
		}
	}
	
	public void showMU() {
		if(firstShow) {
			firstShow = false;
			
		}else {	
			FacesContext.getCurrentInstance().addMessage("avisoUtilidad",new FacesMessage(FacesMessage.SEVERITY_INFO, "La utilidad configurada es:", "   "+datosGenerales.getComisionRestel()+" % " ));
		}
	}
	
	public String guardarComision(){
		
		Double comision = ParamAgenciaDao.getComisionAgencia(cveAgencia);
		
		String comisionRsStr = VariablesApp.getParameterInmediate("COMISION_RS");
		Double comisionRs = Double.parseDouble(comisionRsStr);
		
//		if(comisionRs.equals(comisionAgencia)){
//			ParamAgenciaDao.deleteAgencia(datosGenerales.getFormBeanUser().getAgencia().getReferencia());
//		}else 
			if(comision != null){
				ParamAgenciaDao.updateParam(datosGenerales.getFormBeanUser().getAgencia().getReferencia(), comisionAgencia);
		}else{
			ParamAgenciaVo paramsVo = new ParamAgenciaVo(datosGenerales.getFormBeanUser().getAgencia().getReferencia(), comisionAgencia+"");
			ParamAgenciaDao.insertRecord(paramsVo);
		}
		
		
		comision = ParamAgenciaDao.getComisionAgencia(datosGenerales.getFormBeanUser().getAgencia().getReferencia());
		
		logger.debug("Modifica comison:"+datosGenerales.getFormBeanUser().getAgencia().getReferencia()+" "+datosGenerales.getFormBeanUser().getUsuario());
		
		if(comision!=null){
			datosGenerales.setComisionHoteldo(comision);
			datosGenerales.setComisionRestel(comision);
			datosGenerales.setComisionHotelbeds(comision);
			datosGenerales.setModificaComisionAgenciaSesion(comision);
		}else{
			String comisionHbStr = VariablesApp.getParameterInmediate("COMISION_RS");
			Double comisionHb = Double.parseDouble(comisionHbStr);
			datosGenerales.setComisionHotelbeds(comisionHb);
			datosGenerales.setComisionHoteldo(comisionHb);
			datosGenerales.setComisionRestel(comisionRs);
		}
		
//		HttpSession session = FacesContextUtils.getSession();
//		DatosGeneralesReservaForm form = (DatosGeneralesReservaForm)session.getAttribute("datosGenerales");
//		List<TimeCounter> sessionList = form.getSessionList();
//		
//		sessionList.get(0).isAvailable()
		
		return datosGenerales.cleanSesionSearch();
	}
	
	
	
	
	private HconLogoVo logoNuevo;
	
	private StreamedContent fileStreamLogo;
	
	public void addNewItemFile(FileUploadEvent event) {
		
		try{
			//InputStream inputStream = event.getFile().getInputstream();
			UploadedFile file = event.getFile();
			
			String time = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "ddmmss");
			
			String extension = "";
			int i = file.getFileName().lastIndexOf('.');
			if (i > 0) {
				 extension = file.getFileName().substring(i+1);
			}
			
			logoNuevo.setNombre("logo_"+cveAgencia+"_"+time+"."+extension);
			
			
			logoNuevo.setInputStream(file.getInputstream());
			logoNuevo.setCveAgencia(cveAgencia);
			logoNuevo.setUsuario(datosGenerales.getFormBeanUser().getUsuario());
			
			if(HconLogoDao.insertRecord(logoNuevo)){
				showOperator = true;
				FacesMessage message = new FacesMessage("Succesful", file.getFileName() + " cargada.");
				FacesContext.getCurrentInstance().addMessage("messages",message);
			}else{
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "No se guardo la imagen", file.getFileName());
				FacesContext.getCurrentInstance().addMessage("messages",message);
			}
			
		}catch (Exception e){
			e.printStackTrace();
		}
    }
	
	
	public void addNewItemFile2(FileUploadEvent event) {
		
		try{
			//InputStream inputStream = event.getFile().getInputstream();
			UploadedFile file = event.getFile();
			
			String time = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "ddmmss");
			
			String extension = "";
			int i = file.getFileName().lastIndexOf('.');
			if (i > 0) {
				 extension = file.getFileName().substring(i+1);
			}
			
			logoNuevo.setNombreOriginal(file.getFileName());
			logoNuevo.setNombre("logo_"+cveAgencia+"_"+time+"."+extension);
			
			StreamedContent fileStream2 = new DefaultStreamedContent(new ByteArrayInputStream(file.getContents()), file.getContentType());
			
			logoNuevo.setUpfile(fileStream2);
			
			logoNuevo.setCveAgencia(cveAgencia);
			logoNuevo.setUsuario(datosGenerales.getFormBeanUser().getUsuario());
			
		}catch (Exception e){
			e.printStackTrace();
		}
    }
	
	
	public void saveFileUpload() {
		
		try{
		
			//File targetFolder = new File("/tmp");
			if(logoNuevo.getUpfile()!=null){
				InputStream inputStream = logoNuevo.getUpfile().getStream();
				logoNuevo.setInputStream(inputStream);
				logoNuevo.setCveAgencia(cveAgencia);
				logoNuevo.setUsuario(datosGenerales.getFormBeanUser().getUsuario());
				
				if(HconLogoDao.insertRecord(logoNuevo)){
					logo = true;
					showOperator = true;
				}
				
//				FacesMessage message = new FacesMessage("Imagen Actualizada", logoNuevo.getNombreOriginal() + " ");
//		        FacesContext.getCurrentInstance().addMessage("messages", message);
		        
		        FacesMessage message2 = new FacesMessage("Imagen Actualizada:", " A partir de este momento las reservas nuevas que realice contendrán el logo de su agencia");
		        FacesContext.getCurrentInstance().addMessage("logosMsg", message2);
		        
		        logoNuevo = new HconLogoVo();
			}else{
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Seleccione una imagen","");
				FacesContext.getCurrentInstance().addMessage("messages", message);
			}
	        
		}catch (Exception e){
			e.printStackTrace();
		}
    }
	
	public StreamedContent getFileLogo(){
//		ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
//		String agenciaCve = externalContext.getRequestParameterMap().get("photo_id_logo");
//		if(agenciaCve  == null || agenciaCve.equals("")){
//			fileContent = defaultFileContent;
//		}else{
				try {
					FacesContext context = FacesContext.getCurrentInstance();
					 if (context.getCurrentPhaseId() == PhaseId.RENDER_RESPONSE) {
						 
						 return new DefaultStreamedContent();
					 }else{
					//ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
					
					//InputStream inputStream = contextClassLoader.getResourceAsStream("resources/images/Photo - " + parsedId + ".png");
					
						HconLogoVo dato = HconLogoDao.getFileById(cveAgencia);
						if(dato!=null){
							InputStream inputStream = dato.getImgData().getBinaryStream();
							fileStreamLogo = new DefaultStreamedContent(inputStream, "image/png");
							logo = true;
							//RequestContext.getCurrentInstance().update("formHoteles:panelLogoPreview");
						}else{
							return null;
						}
					}
					//logger.info("Retrieved file content for image {}."+ parsedId);
					//System.out.println("Retrieved file content for image {}."+ parsedId);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	
		return fileStreamLogo;
	}
	
	public void deleteFileLogo(){
		try {
			
			if(HconLogoDao.deleteForAgencia(cveAgencia)){
				logo = false;
				showOperator = true;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void changeOperator(){
		
		try {
			
			if(HconLogoDao.updateOperator(cveAgencia, showOperator)){
				FacesMessage message = new FacesMessage("Actualizado", showOperator?"Si":"No");
				FacesContext.getCurrentInstance().addMessage("messages",message);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void cofigComisionTarjeta(){
		
		try {
			
			ParamAgenciaVo param = ParamAgenciaDao.getRecord(cveAgencia);
			
			Double comision = Double.parseDouble(VariablesApp.getParameterInmediate("COMISION_RS"));
			
//			if(comisionRs.equals(comisionAgencia)){
//				ParamAgenciaDao.deleteAgencia(datosGenerales.getFormBeanUser().getAgencia().getReferencia());
//			}else 
			
			if(param != null){
					ParamAgenciaDao.updateParamBancario(datosGenerales.getFormBeanUser().getAgencia().getReferencia(), descComision?1:0);
			}else{
				ParamAgenciaVo paramsVo = new ParamAgenciaVo(datosGenerales.getFormBeanUser().getAgencia().getReferencia(), comision+"");
				paramsVo.setCargoBancarioDecComisiones(descComision?1:0);
				ParamAgenciaDao.insertRecord(paramsVo);
			}
			
			datosGenerales.setDescComisionBancaria(descComision);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void changeSizeWidth(){
		
		try {
			
			if(HconLogoDao.updateSizeWidth(cveAgencia, size)){
				FacesMessage message = new FacesMessage("Actualizado", "");
				FacesContext.getCurrentInstance().addMessage("messages",message);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void vistaPreviaPdf() throws IOException, DocumentException {
		try{
			Document document = new Document(PageSize.LETTER, -25, -25, 5, 10);
			//document.setMargins(2, 2, 40, 30);
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(RUTA_BONO_EJEMPLO+"bonoEjemplo"+cveAgencia+".pdf"));
			document.open();
			BonoFunctions functions = new BonoFunctions();
			
			HconLogoVo datoLogo = HconLogoDao.getFileById(cveAgencia);
			
			HttpServletRequest request = FacesContextUtils.getRequest();
			String context = request.getRequestURL()!=null?request.getRequestURL().toString().substring(0, request.getRequestURL().toString().indexOf(request.getContextPath())+request.getContextPath().length()+1):"";
			
			byte[] bytes = datoLogo.getImgData().getBytes(1, (int)datoLogo.getImgData().length());
			functions.addImgesHeader(document, writer,bytes,datoLogo.getWidth(),functions.globalizerImg(HotelPlataformEnum.TYPE_HB, context), datoLogo.isShowOperator());
			
			functions.setHeader(document, writer, "12345678");
			functions.setReference(document, writer, cveAgencia);
			//functions.setDatosReserva(document, writer);
			
			List<ServicioBono> datos = new ArrayList<ServicioBono>();
			
			ServicioBono dato = new ServicioBono();
			dato.setNumHabitaciones("2 Habitaciones");
			dato.setTipoHabitacion("Estándar 2 Camas Parcial al Mar (02)");
			dato.setRegimen("Solo habitación");
			dato.setHuespedes("2 Adultos 1 Niño (7 Años)");
			//dato.setTituloNotas("08-feb-2018 a \n 09-feb-2018 : ");
			dato.setNotas("Important notice: En caso de modificación, por favor contacten con nosotros para verificar las tarifas y condiciones de la reserva ya que podrán ser diferentes.");
			
			datos.add(dato);
			
					
			functions.setServicios(document, writer, datos,null, null);
			
	//		HotelBean bean = new HotelBean() {
	//			@Override
	//			public boolean updateInfo() {
	//				// TODO Auto-generated method stub
	//				return false;
	//			}
	//			@Override
	//			public double getPrecioAgenciaMx() {
	//				// TODO Auto-generated method stub
	//				return 0;
	//			}
	//			
	//			@Override
	//			public MakeReservation getMakeReservation() {
	//				// TODO Auto-generated method stub
	//				return null;
	//			}
	//			
	//			@Override
	//			public GlobalizerTypeEnum getGlobalizerType() {
	//				// TODO Auto-generated method stub
	//				return null;
	//			}
	//			
	//			@Override
	//			public double getComisionCliente() {
	//				// TODO Auto-generated method stub
	//				return 0;
	//			}
	//			
	//			@Override
	//			public double getComision() {
	//				// TODO Auto-generated method stub
	//				return 0;
	//			}
	//		};
			
	//		bean.setName("Grand Hotel Acapulco & Convention Center");
	//		bean.setCityName("Playa del carmen cancun mexico");
	//		bean.setAddress("Av. Costera Miguel Aleman,1 a Miguel Aleman,1");
	//		bean.setImageURL("http://www.hotelresb2b.com/images/hoteles/650686_foto_1.jpg");
	//		bean.setCategoriaDesc("4 estrellas");
	//		bean.setCategoriNum(3d);
	//		HotelDetailBean detail = new HotelDetailBean();
	//		detail.setTelephone("+523323434234");
	//		bean.setHotelDetail(detail);
	//		bean.getHotelDetail().setCheckinTime("14:00");
	//		bean.getHotelDetail().setCheckoutTime("12:00");
	//		
	//		
	//		String mapa = "http://maps.googleapis.com/maps/api/staticmap?center=19.706050872802734,-101.19092559814453&zoom=14&size=285x235&markers=color:red|19.706050872802734,-101.19092559814453&sensor=false";
	//		
	//		setDatosHotel(document, writer, bean, mapa);
	//		
	//		setAsistencia(document, writer, "Asistencia cliente 24H: (+34) 91 310 85 07");
			
			//PdfContentByte cb = writer.getDirectContent();
			//cb.moveTo(228, 810);
			//cb.lineTo(338, 810);
			//cb.stroke();
			document.close();
		}catch(Exception e){
			e.printStackTrace();
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "", "No se pudo obtener la vista previa");
			FacesContext.getCurrentInstance().addMessage("messages",message);
		}
	}
	
	private StreamedContent file; 
	
	public StreamedContent getFile() {
		
		try{
			
			vistaPreviaPdf();
			
			File input = new File(RUTA_BONO_EJEMPLO+"bonoEjemplo"+cveAgencia+".pdf");
			
			
			String fileName = "bonoEjemplo.pdf";
			
			InputStream stream =  new FileInputStream(input);
			file = new DefaultStreamedContent(stream, "pdf", fileName);
			
			return file;
		}catch(Exception e){
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "No se pudo obtener el bono",  "");
			FacesContext.getCurrentInstance().addMessage("messages",message);
			e.printStackTrace();
		}
		return null;
	}

	public HconLogoVo getLogoNuevo() {
		return logoNuevo;
	}

	public void setLogoNuevo(HconLogoVo logoNuevo) {
		this.logoNuevo = logoNuevo;
	}

	public StreamedContent getFileStreamLogo() {
		return fileStreamLogo;
	}

	public void setFileStreamLogo(StreamedContent fileStream) {
		this.fileStreamLogo = fileStream;
	}

	public String getCveAgencia() {
		return cveAgencia;
	}

	public void setCveAgencia(String cveAgencia) {
		this.cveAgencia = cveAgencia;
	}

	public boolean isLogo() {
		return logo;
	}

	public void setLogo(boolean logo) {
		this.logo = logo;
	}

	public boolean isShowOperator() {
		return showOperator;
	}

	public void setShowOperator(boolean showOperator) {
		this.showOperator = showOperator;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}
	
	public int getSizeAjust(){
		if(size>0){
			
				return (int)(size*1.4);
		}else{
			return 210;
		}
	}

	public boolean isDescComision() {
		return descComision;
	}

	public void setDescComision(boolean descComision) {
		this.descComision = descComision;
	}
	
}
