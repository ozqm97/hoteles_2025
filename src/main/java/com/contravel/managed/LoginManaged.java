package com.contravel.managed;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedProperty;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.axis.encoding.Base64;
import org.apache.log4j.Logger;
import org.primefaces.model.menu.DefaultMenuItem;
import org.primefaces.model.menu.DefaultMenuModel;
import org.primefaces.model.menu.DefaultSubMenu;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.contravel.common.scheduletask.TimeCounter;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.app.CataConfirma;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.logic.config.HtsNotificacionesDao;
import com.contravel.database.logic.config.HtsNotificacionesVo;
import com.contravel.database.logic.config.HtsNotificacionesDao.NotifiyStatusEnum;
import com.contravel.database.params.ParamAgenciaDao;
import com.contravel.database.params.ParamAgenciaVo;
import com.contravel.database.params.ParametersDao;
import com.contravel.iris.LoginDao;
import com.contravel.lang.Chronometer;
import com.contravel.lang.VariablesApp;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.service.LoginService;

@Component("loginManaged")
@Scope("session")
public class LoginManaged implements Serializable {

	private static final long serialVersionUID = 1L;

	public static final Logger logger = Logger.getLogger(LoginManaged.class);

	private String user;
	private String password;
	private String message;
	private String pagar;
	private String globalizer;
	private boolean redirect;
	private UsuarioSesion usuario;

	private static LoginDao loginDao;

	@Autowired
	@Qualifier("datosManaged")
	private DatosGeneralesManaged datosGenerales;

	public static final String SUCCESS = "success-login";
	public static final String INICIO = "inicio";
	public static final String PAGO = "pago-reserva";
	public static final String PAGO_RS = "pago-reserva_rs";
	public static final String PAGO_MAIL = "pago-reserva_mail";

	public LoginManaged() {
		HttpSession session = FacesContextUtils.getSession();

		if (session != null) {
			Object usu = session.getAttribute("usuarioSesionForm");
			if (usu != null) {
				usuario = (UsuarioSesion) usu;
			}
		}

	}

	@PostConstruct
	public void postConstruccion() {
		HttpServletRequest request = FacesContextUtils.getRequest();

		logger.debug("Inciando Login postconstructor");

		String usr = request.getParameter("conu");
		String pwd = request.getParameter("conp");

		if (usr != null && pwd != null && !usr.isEmpty() && !pwd.isEmpty()) {
			logger.debug(usr);
			logger.debug(pwd);

			try {
				byte[] decodedBytes = Base64.decode(usr);
				String usrDec = new String(decodedBytes, StandardCharsets.UTF_8);

				decodedBytes = Base64.decode(pwd);
				String pwdDec = new String(decodedBytes, StandardCharsets.UTF_8);

				user = usrDec.substring(10);
				password = pwdDec.substring(10);

				String resp = login();

				if (SUCCESS.equals(resp)) {
					redirect = true;
				}
			} catch (Exception e) {
				addFacesError("Error: " + e.getMessage());
				e.printStackTrace();
			}
		}
	}

	public void redirect() throws IOException {
		if (redirect) {
			HttpServletRequest request = FacesContextUtils.getRequest();
			String contextPath = request.getContextPath();

			ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
			context.redirect(contextPath + "/busqueda.jsf");
		}
	}

	private void addFacesError(String message) {
		FacesContext.getCurrentInstance().addMessage(null,
				new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error: ", message));
	}

	private void cargarNotificaciones(UsuarioSesion formBeanUser) {
		try {
			List<HtsNotificacionesVo> notificaciones = HtsNotificacionesDao.searchAllByAgenciaEstatus(
					HtsNotificacionesDao.TYPE_NOTIFY, formBeanUser.getAgencia().getReferencia());
			List<HtsNotificacionesVo> responses = HtsNotificacionesDao.searchAllByAgencyUser(
					HtsNotificacionesDao.TYPE_RESPONSE, formBeanUser.getAgencia().getReferencia(),
					formBeanUser.getUsuario());

			if (responses != null) {
				notificaciones.addAll(responses);
			}

			if (notificaciones == null || notificaciones.isEmpty()) {
				return;
			}

			DefaultMenuModel model = new DefaultMenuModel();
			DefaultSubMenu firstSubmenu = new DefaultSubMenu("Reservaciones por cancelar");
			List<HtsNotificacionesVo> finalNotifica = new ArrayList<>();

			for (HtsNotificacionesVo notifica : notificaciones) {

				if (notifica.getVigencia().getTime() + (1000 * 60 * 60 * 24) < System.currentTimeMillis()) {
					HtsNotificacionesDao.updateStatus("" + notifica.getIdNotificacion(),
							HtsNotificacionesDao.NotifiyStatusEnum.TYPE_COMPLETO.toInt());
					continue;
				}

				DefaultMenuItem item = new DefaultMenuItem();

				String[] detalles = notifica.getMensaje1().split(";");
			    String contenidoHtml = ""
			            + "<span class='codigo'><i class='fa fa-hashtag'></i> " + detalles[0] + "</span><br>"
			            + "<span class='fecha'><i class='fa fa-clock'></i> " + detalles[1] + "</span><br>"
			            + "<span class='ubicacion'><i class='fa fa-hotel'></i> " + detalles[2] + "</span>";
			    item.setValue(contenidoHtml);
			    item.setEscape(false);
				item.setParam("reserva", notifica.getCveMsg());
				item.setParam("reserva", notifica.getIdNotificacion());
				if (HtsNotificacionesDao.TYPE_NOTIFY.equals(notifica.getTipoMsg())) {
					item.setCommand("#{datosManaged.reservaAlert}");
				} else if (HtsNotificacionesDao.TYPE_RESPONSE.equals(notifica.getTipoMsg())) {
					item.setCommand("#{datosManaged.comentarioVisto}");
				}

				if (notifica.getEstatus() == NotifiyStatusEnum.TYPE_NUEVO.toInt()) {
					item.setContainerStyleClass("itemContainerNoView");
				} else if (notifica.getEstatus() == NotifiyStatusEnum.TYPE_VISTO.toInt()) {
					item.setContainerStyleClass("itemContainerView");
				}

				firstSubmenu.addElement(item);
				finalNotifica.add(notifica);
			}

			model.addElement(firstSubmenu);
			datosGenerales.setModel(model);
			formBeanUser.setNotificaciones(finalNotifica);

		} catch (Exception e) {
			logger.error("Error cargando notificaciones: ", e);
		}
	}

	public String login() {
		UsuarioSesion formBeanUser = new UsuarioSesion();
		if (loginDao == null) {
			loginDao = new LoginDao();
		}
		try {

			if (user == null || user.isEmpty()) {
				addFacesError("Ingrese un usuario");
				return "";
			}
			if (password == null || password.isEmpty()) {
				addFacesError("Ingrese su contraseña");
				return "";
			}

			Chronometer chronoLog = new Chronometer();

			com.contravel.api.royal.LoginService userRoyal = new com.contravel.api.royal.LoginService();
			com.contravel.api.royal.LoginResponse data = userRoyal.login(user, password);

			logger.debug(user + "::Login:" + (chronoLog.getTimeInMillis() / 1000) + " seg.");

			if (!data.getStatus()) {
				addFacesError(data.getMessage());
				return "";
			}

			formBeanUser.setUsuario(user);
			formBeanUser.setUuid(data.getToken());
			formBeanUser.getAgencia().setNombre(data.getAgencyName());
			formBeanUser.getAgencia().setReferencia(data.getDkNumber());
			formBeanUser.setName(data.getAgentFullName());
			formBeanUser.setNombre(data.getAgentFullName());
			formBeanUser.setPasa(true);

			datosGenerales.cleanSesionSearch();

			HttpServletRequest request = FacesContextUtils.getRequest();

			LoginService.addUserDB(formBeanUser);

			logger.debug("Iniciando Session:" + formBeanUser.getUsuario() + " " + request.getRemoteHost());
			logger.debug("Agencia:" + formBeanUser.getAgencia().getNombre());
			logger.debug("Vendedor:" + formBeanUser.getName());

			Map<String, String> params = ParametersDao.searchAll();

			ParamAgenciaVo paramAgencia = ParamAgenciaDao.getRecord(formBeanUser.getAgencia().getReferencia());

			if (paramAgencia != null) {
				Double comision = Double.parseDouble(paramAgencia.getComision());
				datosGenerales.setComisionHoteldo(comision);
				datosGenerales.setComisionRestel(comision);
				datosGenerales.setComisionHotelbeds(comision);
				datosGenerales
						.setDescComisionBancaria(paramAgencia.getCargoBancarioDecComisiones() == 1 ? true : false);

			} else {
				datosGenerales
						.setComisionHotelbeds(Double.parseDouble(VariablesApp.getParameterInmediate("COMISION_HB")));
				datosGenerales.setComisionRestel(Double.parseDouble(VariablesApp.getParameterInmediate("COMISION_RS")));
				datosGenerales
						.setComisionHoteldo(Double.parseDouble(VariablesApp.getParameterInmediate("COMISION_HD")));
			}

			datosGenerales.setComisionContravel(params.getOrDefault("COMISION_CONTRAVEL", "5").isEmpty() ? 5
					: Double.parseDouble(params.get("COMISION_CONTRAVEL")));

			VariablesApp.setTarifasNetasHd(Boolean.parseBoolean(params.getOrDefault("HDO_TARIFAS_NETAS", "false")));
			VariablesApp.setComisionAgenciaDefault(Double.parseDouble(params.getOrDefault("COMISION_RS", "12")));
			VariablesApp.setComsionContravel(datosGenerales.getComisionContravel());

			// IP handling simplificado
			formBeanUser.setIpLocal(request.getLocalAddr());
			formBeanUser.setIpRemote(request.getRemoteAddr());

			// Guardar datos en sesión
			FacesContextUtils.getSession().setAttribute("usuarioSesionForm", formBeanUser);
			FacesContextUtils.getSession().setAttribute("datosGenerales", datosGenerales);

			datosGenerales.setFormBeanUser(formBeanUser);
			datosGenerales.setTipoCambioStr(params);

			// Control y registro de sesiones activas
			List<TimeCounter> sessionList = datosGenerales.getSessionList();
			TimeCounter time = new TimeCounter(FacesContextUtils.getSession(), formBeanUser.getUsuario(), sessionList);
			time.setAgency(formBeanUser.getAgencia().getReferencia());
			time.execute();
			datosGenerales.setCurrentSession(time);

			// Buscar notificaciones
			cargarNotificaciones(formBeanUser);

			// Si hay parámetro 'pagar' preparar confirmación
			if (pagar == null || pagar.isEmpty()) {
				return SUCCESS;
			} else {
				CataConfirma conf = new CataConfirma();
				conf.setIdentificador(pagar);

				if (HotelPlataformEnum.toEnum(globalizer) != null) {
					conf.setGlobalizer(HotelPlataformEnum.toEnum(globalizer));
					FacesContextUtils.getSession().setAttribute("CataConfirmaInit", conf);
					return PAGO_MAIL;
				} else {
					return SUCCESS;
				}
			}

		} catch (Exception e) {
			logger.error("Error al iniciar sesion: " + e.getMessage(), e);
			return INICIO;
		}
	}

	public String getPagar() {
		return pagar;
	}

	public void setPagar(String pagar) {
		this.pagar = pagar;
	}

	public String getGlobalizer() {
		return globalizer;
	}

	public void setGlobalizer(String globalizer) {
		this.globalizer = globalizer;
	}

	public UsuarioSesion getUsuario() {
		return usuario;
	}

	public void setUsuario(UsuarioSesion usuario) {
		this.usuario = usuario;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public DatosGeneralesManaged getDatosManaged() {
		return datosGenerales;
	}

}
