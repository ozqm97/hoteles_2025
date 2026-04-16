package com.contravel.managed;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.event.AjaxBehaviorEvent;

import org.apache.log4j.Logger;
import org.primefaces.PrimeFaces;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.UploadedFile;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.ValueBean;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.app.IndexPages;
import com.contravel.data.app.InputRoom;
import com.contravel.database.logic.AdmUsuariosDao;
import com.contravel.database.logic.HtsNovedadesDao;
import com.contravel.database.logic.HtsNovedadesDao.TipoNovedadEnum;
import com.contravel.database.logic.HtsNovedadesVo;
import com.contravel.utils.BasicFunctions;


public class NovedadesManaged implements Serializable {
	private static final long serialVersionUID = 1L;

	private static final Logger logger = Logger.getLogger(NovedadesManaged.class);

	private List<HtsNovedadesVo> novedades;

	private List<HtsNovedadesVo> novedadesComplete;

	private List<HtsNovedadesVo> newItems;

	private List<IndexPages> indice;

	private List<IndexPages> indiceComplete;

	private HtsNovedadesVo itemDelete;

	private String cveNovedad;

	private Date fechaPublicacion;

	private Date fechaVigencia;

	private List<String> tiposItem;

	private String descripcion;

	private String tipoItem;

	private Date newItemDate;

	private String PATH_CARGA;

	private int numMejoras;

	private UsuarioSesion formBeanUser;
	
	public NovedadesManaged() {
	    formBeanUser = (UsuarioSesion) FacesContextUtils.getSession().getAttribute("usuarioSesionForm");
	    tiposItem = new ArrayList<>();
	    tiposItem.add("TITULO");
	    tiposItem.add("DESCRIPCION");

	    FacesContext fc = FacesContext.getCurrentInstance();
	    javax.servlet.ServletContext servletContext = (javax.servlet.ServletContext) fc.getExternalContext().getContext();
	    PATH_CARGA = servletContext.getRealPath("/");

	    fillInitRooms();
	}
	
	public void cargaNovedades(AjaxBehaviorEvent event) {
		if (novedades == null || novedades.isEmpty()) {
			cargaNovedades();

		}
		PrimeFaces.current().ajax().update("panelNovedadesId");
		// RequestContext.getCurrentInstance().update("formMenuTp:panelNovedadesId");
	}

	public void cargaTodasNovedades() {
		if (novedadesComplete == null || novedadesComplete.size() == 0) {
			novedadesComplete = HtsNovedadesDao.searchAllComplete();

			if (novedadesComplete != null && novedadesComplete.size() > 0) {
				indiceComplete = new ArrayList<IndexPages>();
				for (HtsNovedadesVo novedad : novedadesComplete) {
					if (novedad.getTipoDato() == TipoNovedadEnum.TYPE_TITULO) {
						IndexPages i = new IndexPages();
						i.setTitulo(novedad.getDescripcion());
						i.setRefPage(novedad.getCveNovedad());
						indiceComplete.add(i);
					}
				}
			}
		}
	}

	public void cargaNovedades() {
		novedades = HtsNovedadesDao.searchAll();
		numMejoras = HtsNovedadesDao.getNumRecords();
		if (novedades != null && novedades.size() > 0) {
			indice = new ArrayList<IndexPages>();
			for (HtsNovedadesVo novedad : novedades) {
				if (novedad.getTipoDato() == TipoNovedadEnum.TYPE_TITULO) {
					IndexPages i = new IndexPages();
					i.setTitulo(novedad.getDescripcion());
					i.setRefPage(novedad.getCveNovedad());
					indice.add(i);
				}
			}
		}
		// HConUsuariosDao.updatePlusInfImportante(formBeanUser.getUsuario(), 1);
		AdmUsuariosDao.updatePlusInfImportante(formBeanUser.getUsuario(), 1);
		if (formBeanUser.isInfoImportante()) {
			formBeanUser.setInfoImportante(false);
			PrimeFaces.current().ajax().update("formMenuTp:iconImpId");
			// RequestContext.getCurrentInstance().update("formMenuTp:iconImpId");
		}
		PrimeFaces.current().ajax().update("panelNovedadesId");
		// RequestContext.getCurrentInstance().update("formMenuTp:panelNovedadesId");
	}

	public int getNumNovedades() {
		if (novedades != null && novedades.size() > 0) {
			return novedades.size();
		}
		return 0;
	}

	public String addItemsDesc() {

		addNewItem(descripcion, tipoItem);

		return "";

	}

	public void addNewItem(String desc, String type) {
		if (newItems == null) {
			newItems = new ArrayList<HtsNovedadesVo>();
		}
		HtsNovedadesVo novedad = new HtsNovedadesVo();
		if (HtsNovedadesDao.TipoNovedadEnum.TYPE_DESCRIPCION.getName().equals(type)) {
			novedad.setDescripcion(desc);
			novedad.setTipoDato(HtsNovedadesDao.TipoNovedadEnum.TYPE_DESCRIPCION);

		} else if (HtsNovedadesDao.TipoNovedadEnum.TYPE_IMAGEN.getName().equals(type)) {
			novedad.setTipoDato(HtsNovedadesDao.TipoNovedadEnum.TYPE_IMAGEN);

		} else if (HtsNovedadesDao.TipoNovedadEnum.TYPE_FECHA.getName().equals(type)) {
			novedad.setDescripcion(desc);
			novedad.setTipoDato(HtsNovedadesDao.TipoNovedadEnum.TYPE_FECHA);

		} else if (HtsNovedadesDao.TipoNovedadEnum.TYPE_TITULO.getName().equals(type)) {
			novedad.setDescripcion(desc);
			novedad.setTipoDato(HtsNovedadesDao.TipoNovedadEnum.TYPE_TITULO);
		}

		novedad.setOrden(newItems.size() + 1);
		novedad.setEstatus("ACTIVO");

		FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Agregada", type);
		FacesContext.getCurrentInstance().addMessage("avisos", message);

		newItems.add(novedad);

	}

	public String addNewItemDate() {
		if (newItems == null) {
			newItems = new ArrayList<HtsNovedadesVo>();
		}
		HtsNovedadesVo novedad = new HtsNovedadesVo();

		novedad.setFchPublicacion(newItemDate);
		novedad.setTipoDato(HtsNovedadesDao.TipoNovedadEnum.TYPE_FECHA);

		novedad.setOrden(0);
		novedad.setEstatus("ACTIVO");

		newItems.add(novedad);

		return "";
	}

	public void addNewItemFile(FileUploadEvent event) {

		try {

			// File targetFolder = new File("/tmp");
			InputStream inputStream = event.getFile().getInputstream();
			UploadedFile file = event.getFile();

			String time = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "mmss_");

			if (newItems == null) {
				newItems = new ArrayList<HtsNovedadesVo>();
			}
			HtsNovedadesVo novedad = new HtsNovedadesVo();

			novedad.setTipoDato(HtsNovedadesDao.TipoNovedadEnum.TYPE_IMAGEN);
			// novedad.setUploadFile(file);
			novedad.setDescripcion(time + file.getFileName());

			novedad.setOrden(newItems.size() + 1);
			novedad.setEstatus("ACTIVO");

			newItems.add(novedad);

//			
//			HtsNovedadesDao.insertRecord(new Date(System.currentTimeMillis()), event.getFile().getFileName(), inputStream,2);
//			
			// String path =
			// "G:\\Proyectos\\ContravelEclipse2013\\.metadata\\.me_tcat7\\webapps\\ContravelInter2\\pdf\\";
			String path = PATH_CARGA + "files/";

			// params.get("URL_DESCARGA") != null?params.get("URL_DESCARGA"):"";

			OutputStream out = new FileOutputStream(new File(path, time + file.getFileName()));
			int read = 0;
			byte[] bytes = new byte[1024];

			inputStream.close();
			inputStream = event.getFile().getInputstream();

			while ((read = inputStream.read(bytes)) != -1) {
				out.write(bytes, 0, read);
			}

			out.flush();
			out.close();

			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Imagen Agregada", "");
			FacesContext.getCurrentInstance().addMessage("avisos", message);
//			
//			
//			
//			File archivo = new File(path+event.getFile().getFileName());
//			FileOutputStream fos = new FileOutputStream(archivo);
//   		    byte[] buffer = new byte[1];
//   		    while (inputStream.read(buffer) > 0) {
//   		      fos.write(buffer);
//   		    }
//   		    fos.close();
//			
//			
//			inputStream.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void saveItems() {

		if (cveNovedad == null || cveNovedad.length() == 0) {
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falta CVE", "");
			FacesContext.getCurrentInstance().addMessage("avisos", message);
			return;
		}
		if (fechaVigencia == null) {
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falta Vigencia", "");
			FacesContext.getCurrentInstance().addMessage("avisos", message);
			return;
		}
		if (newItemDate == null) {
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falta Fecha publicacion", "");
			FacesContext.getCurrentInstance().addMessage("avisos", message);
			return;
		}

		if (newItems != null) {
			addNewItemDate();
			for (HtsNovedadesVo item : newItems) {

				item.setCveNovedad(cveNovedad);
				item.setFchPublicacion(newItemDate);
				// item.setFchPublicacion(fechaPublicacion);

				if (item.getTipoDato() == HtsNovedadesDao.TipoNovedadEnum.TYPE_IMAGEN) {
					try {
						String path = PATH_CARGA + "files/" + item.getDescripcion();
						File archivo = new File(path);
						if (archivo.exists()) {
							FileInputStream input = new FileInputStream(archivo);

							item.setInputStream(input);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}

				item.setVigencia(fechaVigencia);

				HtsNovedadesDao.insertRecord(item);

			}
		}

		newItems = null;

		novedades = HtsNovedadesDao.searchAll();
	}

	public String showNovedades() {

		cargaTodasNovedades();

		return "novedades1";
	}

	public void deleteItem() {
		newItems.remove(itemDelete);
	}

	public List<HtsNovedadesVo> getNovedades() {
		return novedades;
	}

	public void setNovedades(List<HtsNovedadesVo> novedades) {
		this.novedades = novedades;
	}

	public List<HtsNovedadesVo> getNewItems() {
		return newItems;
	}

	public void setNewItems(List<HtsNovedadesVo> newItems) {
		this.newItems = newItems;
	}

	public HtsNovedadesVo getItemDelete() {
		return itemDelete;
	}

	public void setItemDelete(HtsNovedadesVo itemDelete) {
		this.itemDelete = itemDelete;
	}

	public String getCveNovedad() {
		return cveNovedad;
	}

	public void setCveNovedad(String cveNovedad) {
		this.cveNovedad = cveNovedad;
	}

	public Date getFechaPublicacion() {
		return fechaPublicacion;
	}

	public void setFechaPublicacion(Date fechaPublicacion) {
		this.fechaPublicacion = fechaPublicacion;
	}

	public Date getFechaVigencia() {
		return fechaVigencia;
	}

	public void setFechaVigencia(Date fechaVigencia) {
		this.fechaVigencia = fechaVigencia;
	}

	public List<String> getTiposItem() {
		return tiposItem;
	}

	public void setTiposItem(List<String> tiposItem) {
		this.tiposItem = tiposItem;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getTipoItem() {
		return tipoItem;
	}

	public void setTipoItem(String tipoItem) {
		this.tipoItem = tipoItem;
	}

	public Date getNewItemDate() {
		return newItemDate;
	}

	public void setNewItemDate(Date newItemDate) {
		this.newItemDate = newItemDate;
	}

	public int getNumMejoras() {
		try {
			numMejoras = HtsNovedadesDao.getNumRecords();
		} catch (Exception e) {
			e.printStackTrace();
			numMejoras = 0;
		}
		return numMejoras;
	}

	// *** Prueba de generar habitaciones dinamicas*/

	private List<InputRoom> rooms;

	private Integer numHabitaciones = 1;

	private void fillInitRooms() {
		rooms = new ArrayList<InputRoom>();
		addRoom();
	}

	public void addRoom() {
		InputRoom room = new InputRoom();
		room.setAdults(2);
		room.setChildren(0);
		rooms.add(room);
	}

	public void actualizaPasajeros() {
		if (numHabitaciones < rooms.size()) {
			while (numHabitaciones < rooms.size()) {
				rooms.remove(rooms.size() - 1);
			}
		} else if (numHabitaciones > rooms.size()) {
			while (numHabitaciones > rooms.size()) {
				addRoom();
			}
		}
	}

	public void actualizaChild(InputRoom room) {
		if (room.getChildren() < room.getAges().size()) {
			while (room.getChildren() < room.getAges().size()) {
				room.getAges().remove(room.getAges().size() - 1);
			}
		} else if (room.getChildren() > room.getAges().size()) {
			while (room.getChildren() > room.getAges().size()) {
				room.getAges().add(new ValueBean());
			}
		}

	}

	public Integer getNumHabitaciones() {
		return numHabitaciones;
	}

	public void setNumHabitaciones(Integer numHabitaciones) {
		this.numHabitaciones = numHabitaciones;
	}

	public List<InputRoom> getRooms() {
		return rooms;
	}

	public void setRooms(List<InputRoom> rooms) {
		this.rooms = rooms;
	}

	public List<HtsNovedadesVo> getNovedadesComplete() {
		return novedadesComplete;
	}

	public void setNovedadesComplete(List<HtsNovedadesVo> novedadesComplete) {
		this.novedadesComplete = novedadesComplete;
	}

	public List<IndexPages> getIndice() {
		return indice;
	}

	public void setIndice(List<IndexPages> indice) {
		this.indice = indice;
	}

	public List<IndexPages> getIndiceComplete() {
		return indiceComplete;
	}

	public void setIndiceComplete(List<IndexPages> indiceComplete) {
		this.indiceComplete = indiceComplete;
	}

}
