package com.contravel.database.logic.config;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class HtsNotificacionesDao implements RowMapper{
	
	public static final Logger logger = Logger.getLogger(HtsNotificacionesDao.class);
	
	private static HtsNotificacionesDao SINGLETON_INSTANCE = null;
	
	public static final String TYPE_EMAIL = "EMAIL";
	public static final String TYPE_NOTIFY = "NOTIFY";
	public static final String TYPE_RESPONSE = "RESPONSE";
	
	private static final String TABLE_NAME = "hts_notificaciones";
	private static final String FIELD_ID_NOTIFICACION = "ID_NOTIFICACION";
	public static final String FIELD_CVE_MSG = "CVE_MSG";
	public static final String FIELD_DESTINOS = "DESTINOS";
	public static final String FIELD_AGENCIA = "NUM_AGENCIA";
	public static final String FIELD_TIPO_MSG = "TIPO_MSG";
	private static final String FIELD_MENSAJE_1 = "MENSAJE_1";
	public static final String FIELD_MENSAJE_2 = "MENSAJE_2";
	public static final String FIELD_PARAMETROS = "PARAMETROS";
	public static final String FIELD_ESTATUS = "ESTATUS";
	private static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	private static final String FIELD_VIGENCIA = "VIGENCIA";
	public static final String FIELD_FCH_MODIFICACION = "FCH_MODIFICACION";
	
	private static final String[] FIELDS_INSERT = {
		FIELD_CVE_MSG, FIELD_DESTINOS, FIELD_AGENCIA, FIELD_TIPO_MSG, FIELD_MENSAJE_1, FIELD_MENSAJE_2, FIELD_PARAMETROS, FIELD_ESTATUS,FIELD_FCH_REGISTRO,FIELD_VIGENCIA
	};

	private JdbcDaoSupportExt m_dao;
	
	private HtsNotificacionesDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HtsNotificacionesDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HtsNotificacionesDao)SpringApplicationContext.getBean("htsNotificacionesDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static List<HtsNotificacionesVo> searchAll() {
		HtsNotificacionesDao dao = getInstance();
		//String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT * FROM %s", TABLE_NAME);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsNotificacionesVo>)vResult;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static List<HtsNotificacionesVo> searchAllByAgenciaEstatus(String typeMsg, String agencia) {
		HtsNotificacionesDao dao = getInstance();
		//String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT * FROM %s where %s='%s' and %s = '%s' and %s in (%d,%d)", TABLE_NAME,
				FIELD_TIPO_MSG, typeMsg,FIELD_AGENCIA, agencia, FIELD_ESTATUS, NotifiyStatusEnum.TYPE_NUEVO.toInt(), NotifiyStatusEnum.TYPE_VISTO.toInt());
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsNotificacionesVo>)vResult;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static List<HtsNotificacionesVo> searchAllByAgencyUser(String typeMsg, String agencia, String usuario) {
		HtsNotificacionesDao dao = getInstance();
		//String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT * FROM %s where %s='%s' and %s = '%s' and %s = '%s' and %s in (%d,%d)", TABLE_NAME,
				FIELD_TIPO_MSG, typeMsg,FIELD_AGENCIA, agencia, FIELD_DESTINOS, usuario, FIELD_ESTATUS, NotifiyStatusEnum.TYPE_NUEVO.toInt(), NotifiyStatusEnum.TYPE_VISTO.toInt());
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsNotificacionesVo>)vResult;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static List<HtsNotificacionesVo> searchAllMailMessages(String typeMsg) {
		HtsNotificacionesDao dao = getInstance();
		//String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT * FROM %s where %s = '%s' and %s = '%d'", TABLE_NAME,
				FIELD_TIPO_MSG, typeMsg, FIELD_ESTATUS, NotifiyStatusEnum.TYPE_NUEVO.toInt());
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsNotificacionesVo>)vResult;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	public static HtsNotificacionesVo searchAll(String cveMsg, String typeMsg, Integer... estatus) {
		HtsNotificacionesDao dao = getInstance();
		String estatusVal = BasicFunctions.concat(estatus, ",");
		String query = String.format("SELECT * FROM %s where %s = '%s' and %s = '%s' and %s in (%s) order by 1 desc", TABLE_NAME,
				FIELD_CVE_MSG, cveMsg, FIELD_TIPO_MSG, typeMsg, FIELD_ESTATUS, estatusVal);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null && !vResult.isEmpty()){
				return (HtsNotificacionesVo)vResult.get(0);
			}else{
				return null;
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static List<HtsNotificacionesVo> searchAllByAgencia(String typeMsg, String agencia, int estatus) {
		HtsNotificacionesDao dao = getInstance();
		//String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT * FROM %s where %s = '%s' and %s = %d", TABLE_NAME,
				FIELD_AGENCIA, agencia, FIELD_ESTATUS, estatus);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsNotificacionesVo>)vResult;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	public static boolean updateStatus(final String idNotificacion, final int cveStatus) {
		HtsNotificacionesDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = %d WHERE %s = %s", 
					TABLE_NAME, FIELD_ESTATUS , cveStatus, FIELD_ID_NOTIFICACION, idNotificacion ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("Update > Notificacion:"+idNotificacion+" " + cveStatus);
					m_dbStatement = conn.prepareStatement(updateCommand); 
					return m_dbStatement;
				}
			}, true);
			return (rowsAffected > 0);
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		return false;
	}
	
	public static boolean updateExpira(final String idNotificacion, final Date fecha) {
		HtsNotificacionesDao dao = getInstance();
		
		try {
			final String updateCommand = 
					String.format("UPDATE %s SET %s = '%s' WHERE %s = %s", 
							TABLE_NAME, FIELD_VIGENCIA , BasicFunctions.dateToString(fecha, "yyyy-MM-dd"), FIELD_ID_NOTIFICACION, idNotificacion ) ;
			
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					//logger.debug("Update > Notificacion:"+idNotificacion+" ");
					m_dbStatement = conn.prepareStatement(updateCommand); 
					return m_dbStatement;
				}
			}, true);
			return (rowsAffected > 0);
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		return false;
	}
	
	public static boolean insertRecord(final HtsNotificacionesVo notificacionVo){
		String fields = BasicFunctions.concat(FIELDS_INSERT, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", 
				TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + notificacionVo);

		try {			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, notificacionVo.getCveMsg());
				statement.setString(i++, notificacionVo.getDestinos());
				statement.setString(i++, notificacionVo.getAgencia());
				statement.setString(i++, notificacionVo.getTipoMsg());
				statement.setString(i++, notificacionVo.getMensaje1());
				statement.setString(i++, notificacionVo.getMensaje2());
				statement.setString(i++, notificacionVo.getParametros());
				statement.setInt(i++, notificacionVo.getEstatus());
				statement.setTimestamp(i++,new Timestamp(notificacionVo.getFechaRegistro().getTime()));
				statement.setTimestamp(i++, notificacionVo.getVigencia() != null ? new Timestamp(notificacionVo.getVigencia().getTime()):null);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir huesped: "+exception,exception);
			return false;
		}
		
	}
	
	
	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HtsNotificacionesVo dato = new HtsNotificacionesVo();
		
		dato.setIdNotificacion(BasicFunctions.getInt(result, FIELD_ID_NOTIFICACION, null));
		dato.setCveMsg(BasicFunctions.getString(result, FIELD_CVE_MSG, null));
		dato.setDestinos(BasicFunctions.getString(result, FIELD_DESTINOS, null));
		dato.setAgencia(BasicFunctions.getString(result, FIELD_AGENCIA, null));
		
		dato.setTipoMsg(BasicFunctions.getString(result, FIELD_TIPO_MSG, null));
		dato.setMensaje1(BasicFunctions.getString(result, FIELD_MENSAJE_1, null));
		
		dato.setMensaje2(BasicFunctions.getString(result, FIELD_MENSAJE_2, null));
		dato.setParametros(BasicFunctions.getString(result, FIELD_PARAMETROS, null));
		dato.setEstatus(BasicFunctions.getInt(result, FIELD_ESTATUS, 0));
		dato.setFechaRegistro(BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null));
		dato.setVigencia(BasicFunctions.getTimestamp(result, FIELD_VIGENCIA, null));
		dato.setFechaModificacion(BasicFunctions.getTimestamp(result, FIELD_FCH_MODIFICACION, null));
		
		return dato;
	}
	
	public enum NotifiyStatusEnum {
		TYPE_NUEVO, TYPE_ENVIADO, TYPE_VISTO, TYPE_COMPLETO;
		
		public static NotifiyStatusEnum toEnum(String tipo){
			if(tipo!= null){
				if(tipo.equals("1")){
					return TYPE_NUEVO;
				}else if(tipo.equals("20")){
					return TYPE_ENVIADO;
				}else if(tipo.equals("5")){
					return TYPE_VISTO;
				}else if(tipo.equals("10")){
					return TYPE_COMPLETO;
				}
			}
			return null;
		}
		
		public static NotifiyStatusEnum toEnum(Integer tipo){
			if(tipo!= null){
				if(tipo == 1){
					return TYPE_NUEVO;
				}else if(tipo == 20){
					return TYPE_ENVIADO;
				}else if(tipo == 5){
					return TYPE_VISTO;
				}else if(tipo.equals(10)){
					return TYPE_COMPLETO;
				}
			}
			return null;
		}
		
		public String toString(){
			switch(this){
				case TYPE_NUEVO : return "1";
				case TYPE_ENVIADO : return "20";
				case TYPE_VISTO : return "5";
				case TYPE_COMPLETO : return "10";
				default : return "";
			}
		}
		
		public int toInt(){
			switch(this){
				case TYPE_NUEVO : return 1;
				case TYPE_ENVIADO : return 20;
				case TYPE_VISTO : return 5;
				case TYPE_COMPLETO : return 10;
				default : return 0;
			}
		}
		
		public String getName(){
			switch(this){
				case TYPE_NUEVO : return "NUEVO";
				case TYPE_ENVIADO : return "ENVIADO";
				case TYPE_VISTO : return "VISTO";
				case TYPE_COMPLETO : return "COMPLETO";
				default : return "";
			}
		}

	}
	
}


