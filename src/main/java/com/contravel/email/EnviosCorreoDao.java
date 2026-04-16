package com.contravel.email;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.util.List;


import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class EnviosCorreoDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger(EnviosCorreoDao.class);
	private static EnviosCorreoDao SINGLETON_INSTANCE = null;

	public final static String NAME_TABLE = "ENVIOS_CORREO";
	public final static String FIELD_CVE_ENVIO = "CVE_ENVIO";
	public final static String FIELD_TIPO_ENVIO = "TIPO_ENVIO";
	public final static String FIELD_DESTINO = "DESTINO";
	public final static String FIELD_CVE_RESERVACION = "CVE_RESERVACION";
	public final static String FIELD_PARAMETROS_ENVIO = "PARAMETROS_ENVIO";
	public final static String FIELD_ENVIADO = "ENVIADO";
	public final static String FIELD_FCH_ENVIO_MAIL = "FCH_ENVIO_MAIL";
	public final static String FIELD_FCH_SOLICITUD_ENVIO = "FCH_SOLICITUD_ENVIO";
	public final static String FIELD_REINTENTOS = "REINTENTOS";
	public final static String ALL_FIELDS[] = {FIELD_CVE_ENVIO, FIELD_TIPO_ENVIO, FIELD_DESTINO, FIELD_CVE_RESERVACION, FIELD_PARAMETROS_ENVIO, FIELD_ENVIADO, FIELD_FCH_ENVIO_MAIL, FIELD_FCH_SOLICITUD_ENVIO, FIELD_REINTENTOS};
	
	private JdbcDaoSupportExt m_dao;
	
	private EnviosCorreoDao(JdbcDaoSupportExt dao) {
		m_dao = dao;
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static EnviosCorreoDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (EnviosCorreoDao)SpringApplicationContext.getBean("instanceEnviosCorreoDao");
		}
		return SINGLETON_INSTANCE;
	}

	public static EnviosCorreoVo findByKey(String key) throws DBDataAccessException {
		EnviosCorreoDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = "SELECT " + fields + " FROM ENVIOS_CORREO WHERE CVE_ENVIO = " + key + "";
		try {
			List<?> result = dao.getJdbcDao().doQuery(query, dao, false);
			return (EnviosCorreoVo) (result.size()==0 ? null : result.get(0));
		}catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<EnviosCorreoVo > findAll() throws DBDataAccessException {
		EnviosCorreoDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = "SELECT " + fields + " FROM ENVIOS_CORREO WHERE ENVIADO = 0 AND REINTENTOS < 5"; //AND FCH_SOLICITUD_ENVIO < timestamp(CURRENT_TIMESTAMP - 0.0083) LIMIT 50"; 
		
		try {
			List<?> result = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<EnviosCorreoVo>)result;
		}catch (DataAccessException exception) {
			logger.debug("Error al recuperar correos",exception); 
			throw new DBDataAccessException(exception, query);
		}
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		EnviosCorreoVo ndipVo = new EnviosCorreoVo();
		ndipVo.setCveEnvio(BasicFunctions.getLong(result, FIELD_CVE_ENVIO, null));
		ndipVo.setTipoEnvio(BasicFunctions.getInt(result, FIELD_TIPO_ENVIO, null));
		ndipVo.setCorreoDestino(BasicFunctions.getString(result, FIELD_DESTINO, null));
		ndipVo.setCveReservacion(BasicFunctions.getString(result, FIELD_CVE_RESERVACION, null));
		ndipVo.setParametrosEnvio(BasicFunctions.getString(result, FIELD_PARAMETROS_ENVIO, null));
		ndipVo.setEnviado(BasicFunctions.getInt(result, FIELD_ENVIADO, null) == 1);
		ndipVo.setFchEnvioMail(BasicFunctions.getTimestamp(result, FIELD_FCH_ENVIO_MAIL, null));
		ndipVo.setFchSolicitudEnvio(BasicFunctions.getTimestamp(result, FIELD_FCH_SOLICITUD_ENVIO, null));
		ndipVo.setReintentos(BasicFunctions.getInt(result, FIELD_REINTENTOS, null));
		return ndipVo;
	}

	public static boolean insertRecord(final int tipoEnvio,  final String correoDestino, final String cveReservacion, final String parametrosEnvio){
		final String updateCommand = "INSERT INTO ENVIOS_CORREO (TIPO_ENVIO, DESTINO, CVE_RESERVACION, PARAMETROS_ENVIO, " + 
				"   ENVIADO, FCH_ENVIO_MAIL, FCH_SOLICITUD_ENVIO, REINTENTOS)  VALUES (?, ?, ?, ?, 0, null, current_timestamp, 0)";
		logger.debug("INSERT INTO ENVIOS_CORREO for "+FIELD_CVE_RESERVACION+ ":"  + cveReservacion+" tipo reservacion "+tipoEnvio);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i = 1;
				statement.setLong(i++, tipoEnvio);
				statement.setString(i++, correoDestino);
				statement.setString(i++, cveReservacion);
				statement.setString(i++, parametrosEnvio);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception: "+exception,exception);
			return false;
		}
	}

	public static boolean updateStatus(final long cveEnvio, final int status) throws DBDataAccessException {
		final String updateCommand =  
			"UPDATE ENVIOS_CORREO SET ENVIADO = " + status + ", REINTENTOS = REINTENTOS + 1, FCH_ENVIO_MAIL = current_timestamp WHERE CVE_ENVIO = " + cveEnvio;
		try {
			int rowsAffected = getInstance().getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("Updated status ENVIOS_CORREO id "+cveEnvio+" to status "+status );
					m_dbStatement = conn.prepareStatement(updateCommand); 
					return m_dbStatement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			throw new DBDataAccessException(exception, updateCommand);
		}
	}
	


}