package com.contravel.database.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class HConPosterioresDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( HConPosterioresDao.class );

	private static HConPosterioresDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_posteriores";
	private static final String FIELD_CVE_POSTERIORES = "CVE_POSTERIORES";
	public static final String FIELD_CVE_RESERVACION = "CVE_RESERVACION";
	public static final String FIELD_CVE_PLATAFORMA = "CVE_PLATAFORMA";
	public static final String FIELD_RUTA_BONO = "RUTA_BONO";
	//public static final String FIELD_FECHA_IMPRIMIR = "FECHA_IMPRIMIR";
	public static final String FIELD_FECHA_LIMITE = "FECHA_LIMITE";
	public static final String FIELD_MENSAJE_CANCELAR = "MENSAJE_CAN";
	public static final String FIELD_OBSERVACIONES = "OBSERVACIONES";
	public static final String FIELD_PORCENTAJE_CANCELACION = "PORCENTAJE_CANCELACION";
	public static final String FIELD_TIME_BEFORE = "TIME_BEFORE";
	public static final String FIELD_CORREO_AGENCIA = "CORREO_AGENCIA";
	
	private static final String[] ALL_FIELDS = {FIELD_CVE_POSTERIORES,FIELD_CVE_RESERVACION,FIELD_CVE_PLATAFORMA,FIELD_RUTA_BONO, FIELD_FECHA_LIMITE,
		FIELD_MENSAJE_CANCELAR,FIELD_OBSERVACIONES, FIELD_PORCENTAJE_CANCELACION, FIELD_TIME_BEFORE, FIELD_CORREO_AGENCIA};
	
	private static final String[] ALL_FIELDS_INSERT = {FIELD_CVE_RESERVACION,FIELD_CVE_PLATAFORMA,FIELD_RUTA_BONO,FIELD_FECHA_LIMITE,
		FIELD_MENSAJE_CANCELAR,FIELD_OBSERVACIONES,FIELD_PORCENTAJE_CANCELACION, FIELD_TIME_BEFORE, FIELD_CORREO_AGENCIA};

	private JdbcDaoSupportExt m_dao;
	
	private HConPosterioresDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HConPosterioresDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HConPosterioresDao)SpringApplicationContext.getBean("instanceHconPosterioresDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<HConPosterioresVo> searchAll() throws DBDataAccessException {
		HConPosterioresDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s",
				TABLE_NAME);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConPosterioresVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static HConPosterioresVo searchIdPosteriores(final int cvePosteriores) throws DBDataAccessException {
		HConPosterioresVo result = null;
		HConPosterioresDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s where %s=%s",
				TABLE_NAME,FIELD_CVE_POSTERIORES,cvePosteriores);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null && vResult.size() > 0){
				result = (HConPosterioresVo)vResult.get(0);
			}
			return result;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<HConPosterioresVo> searchByReservation(final String cveReserva, final int cvePlataforma) throws DBDataAccessException {
		HConPosterioresDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT * FROM %s where %s='%s' and %s=%d",
				TABLE_NAME,FIELD_CVE_RESERVACION,cveReserva,FIELD_CVE_PLATAFORMA, cvePlataforma);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConPosterioresVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static HConPosterioresVo searchMaxByReservation(final String cveReserva,final int cvePlataforma) throws DBDataAccessException {
		HConPosterioresDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT * FROM %s where %s='%s' and %s = %d order by %s DESC",
				TABLE_NAME,FIELD_CVE_RESERVACION,cveReserva,FIELD_CVE_PLATAFORMA, cvePlataforma, FIELD_CVE_POSTERIORES);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && vResult.size()>0){
				return ((List<HConPosterioresVo>)vResult).get(0);
			}
			return null;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}

	@SuppressWarnings("unchecked")
	public static int searchIdMaxByReservation(final String cveReserva,final int cvePlataforma) throws DBDataAccessException {
		HConPosterioresDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT * FROM %s where %s='%s' and %s = %d order by %s DESC",
				TABLE_NAME,FIELD_CVE_RESERVACION,cveReserva,FIELD_CVE_PLATAFORMA, cvePlataforma, FIELD_CVE_POSTERIORES);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && vResult.size()>0){
				return ((List<HConPosterioresVo>)vResult).get(0).getCvePosteriores();
			}
			return 0;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static boolean updateField(final String cveReservacion,final int cvePlataforma, final String field, final String value) throws DBDataAccessException {
		HConPosterioresDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = '%s' AND %s = %d AND %s = " +
					" (( SELECT MAX(%s) FROM (SELECT * FROM %s WHERE %s = '%s' and %s = %d) AS POS)) " , 
					TABLE_NAME, field , value, 
					FIELD_CVE_RESERVACION, cveReservacion, 
					FIELD_CVE_PLATAFORMA, cvePlataforma,
					FIELD_CVE_POSTERIORES,
					FIELD_CVE_POSTERIORES, TABLE_NAME,FIELD_CVE_RESERVACION, cveReservacion, FIELD_CVE_PLATAFORMA, cvePlataforma ) ;
		
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("HConReservationsDao.update > Reserva:"+cveReservacion+" UPDATE :" +updateCommand);
					m_dbStatement = conn.prepareStatement(updateCommand); 
					return m_dbStatement;
				}
			}, true);
			return (rowsAffected > 0);
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, updateCommand);
		}
	}
	

	public static boolean updateFieldFecha(final String cveReservacion, final Integer cvePlataforma, final String field, final Date value) {
		HConPosterioresDao dao = getInstance();
		
		
		try {
			final String updateCommand = 
					String.format("UPDATE %s SET %s = '%s' WHERE %s = " +
							" (( SELECT MAX(%s) FROM (SELECT * FROM %s WHERE %s = '%s' and %s = %d ) AS POS)) " , 
							TABLE_NAME, field , BasicFunctions.dateToString(value, "yyyy-MM-dd"),
							FIELD_CVE_POSTERIORES,
							FIELD_CVE_POSTERIORES, TABLE_NAME,FIELD_CVE_RESERVACION, cveReservacion, FIELD_CVE_PLATAFORMA, cvePlataforma ) ;
			
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("HConReservationsDao.update > Reserva:"+cveReservacion+" UPDATE :" +updateCommand);
					m_dbStatement = conn.prepareStatement(updateCommand); 
					return m_dbStatement;
				}
			}, true);
			return (rowsAffected > 0);
		} catch (Exception exception) {
			logger.error(exception.getMessage(),exception);
			return false;
		}
		
	}
	

	public static boolean insertRecord(final String cveReservacion, final int cvePlataforma, final String rutaBono, final Date fechaLimite,
			final String msgCancelar, final String observaciones, final String porcentajeCancelar, final String timeBefore, final String corregoAgencia){
		String fields = BasicFunctions.concat(ALL_FIELDS_INSERT, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) ", 
				TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for " +"cveReservacion=" + cveReservacion +" rutaBono=" + rutaBono 
				+" fechaLimite=" + fechaLimite + " msgCancelar=" +msgCancelar	+ " porcentajeCancelar=" + porcentajeCancelar 
				+ " timeBefore=" + timeBefore + " corregoAgencia=" +corregoAgencia);
		
		try {
			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, cveReservacion);
				statement.setInt(i++, cvePlataforma);
				statement.setString(i++, rutaBono);
				statement.setTimestamp(i++, fechaLimite!=null? new Timestamp(fechaLimite.getTime()):null);
				statement.setString(i++, msgCancelar);
				statement.setString(i++, observaciones);
				statement.setString(i++, porcentajeCancelar);
				statement.setString(i++, timeBefore);
				statement.setString(i++, corregoAgencia);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en posteriores: "+exception,exception);
			return false;
		}
		
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HConPosterioresVo posteriores = new HConPosterioresVo();
		
		posteriores.setCvePosteriores(BasicFunctions.getInt(result, FIELD_CVE_POSTERIORES, null));
		posteriores.setCveReservacion(BasicFunctions.getString(result, FIELD_CVE_RESERVACION, null));
		posteriores.setCvePlataforma(BasicFunctions.getInt(result, FIELD_CVE_PLATAFORMA, null));
		posteriores.setRutaBono(BasicFunctions.getString(result, FIELD_RUTA_BONO, null));
		//posteriores.setFechaImprimir(BasicFunctions.getString(result, FIELD_FECHA_IMPRIMIR, null));
		posteriores.setFechaLimite(BasicFunctions.getTimestamp(result, FIELD_FECHA_LIMITE, null));
		posteriores.setMensajeCancel(BasicFunctions.getString(result, FIELD_MENSAJE_CANCELAR, null));
		posteriores.setObservaciones(BasicFunctions.getString(result, FIELD_OBSERVACIONES, null));
		posteriores.setPorcentajeCancel(BasicFunctions.getString(result, FIELD_PORCENTAJE_CANCELACION, null));
		posteriores.setTimeBefore(BasicFunctions.getString(result, FIELD_TIME_BEFORE, null));
		posteriores.setCorreoAgencia(BasicFunctions.getString(result, FIELD_CORREO_AGENCIA, null));
		
		return posteriores;
	}

}
