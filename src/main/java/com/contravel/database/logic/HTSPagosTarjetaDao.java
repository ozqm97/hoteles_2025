package com.contravel.database.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class HTSPagosTarjetaDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( HTSPagosTarjetaDao.class );

	private static HTSPagosTarjetaDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_pagos_tarjeta";
	private static final String FIELD_PAGOS_ID = "PAGOS_ID";
	private static final String FIELD_ORDEN_ID = "ORDEN_ID";
	private static final String FIELD_CVE_RESERVACION = "CVE_RESERVACION";
	private static final String FIELD_CVE_PLATAFORMA = "CVE_PLATAFORMA";
	private static final String FIELD_PLATAFORMA_PAGO = "PLATAFORMA_PAGO";
	private static final String FIELD_CODIGO_RESPUESTA = "CODIGO_RESPUESTA";
	private static final String FIELD_REFERENCIA = "REFERENCIA";
	private static final String FIELD_RESPUESTA = "RESPUESTA";
	private static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	
	private static final String[] ALL_FIELDS = {FIELD_ORDEN_ID, FIELD_CVE_RESERVACION,FIELD_CVE_PLATAFORMA, FIELD_PLATAFORMA_PAGO, 
			FIELD_CODIGO_RESPUESTA, FIELD_REFERENCIA,FIELD_RESPUESTA};

	private JdbcDaoSupportExt m_dao;
	
	private HTSPagosTarjetaDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HTSPagosTarjetaDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HTSPagosTarjetaDao)SpringApplicationContext.getBean("instancePagosTarjetaDao");
		}
		return SINGLETON_INSTANCE;
	}

//	@SuppressWarnings("unchecked")
//	public static List<HTSPagosVo> searchAll() throws DBDataAccessException {
//		HTSPagosTarjetaDao dao = getInstance();
//		String query = String.format("SELECT * FROM %s", TABLE_NAME);
//		try {
//			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
//			return (List<HTSPagosVo>)vResult;
//		}
//		catch (DataAccessException exception) {
//			throw new DBDataAccessException(exception, query);
//		}
//	}
//	
//	@SuppressWarnings("unchecked")
//	public static List<HTSPagosVo> searchByReservation(final String cveReserva) throws DBDataAccessException {
//		HTSPagosTarjetaDao dao = getInstance();
//		String query = String.format("SELECT * FROM %s where %s='%s'",
//				TABLE_NAME,FIELD_CVE_RESERVACION,cveReserva);
//		try {
//			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
//			return (List<HTSPagosVo>)vResult;
//		}
//		catch (DataAccessException exception) {
//			throw new DBDataAccessException(exception, query);
//		}
//	}
	
//	public static List<HTSPagosVo> searchByReservation(	String cveReserva, String referencia, boolean accesos) {
//		HTSPagosDao dao = getInstance();
//		
//		StringBuffer buf = new StringBuffer();
//		
//		buf.append("SELECT * FROM "+TABLE_NAME+" where "+FIELD_CVE_RESERVACION+"='"+cveReserva+"' ");
//		if(!accesos){
//			buf.append("AND "+FIELD_CVE_AGENCIA+"='"+referencia+"' ");
//		}
//		
//		logger.debug(buf.toString());
//		
//		try {
//			List<?> vResult = dao.getJdbcDao().doQuery(buf.toString(), dao, false);
//			return (List<HTSPagosVo>)vResult;
//		}
//		catch (Exception exception) {
//			logger.debug("Error al consultar reservacion", exception);
//			return null;
//		}
//	}
	
//	public static List<HTSPagosVo> searchByDates(Date fchInicio, Date fchFin, String referencia, boolean accesos) {
//		HTSPagosDao dao = getInstance();
//		
//		StringBuffer buf = new StringBuffer();
//		
//		try {
//			buf.append("SELECT * FROM "+TABLE_NAME+" where FCH_CHECKIN between '"+BasicFunctions.dateToString(fchInicio, "yyyy-MM-dd")+"' and '"+BasicFunctions.dateToString(fchFin, "yyyy-MM-dd")+"' ");
//			
//			if(!accesos){
//				buf.append(" AND "+FIELD_CVE_AGENCIA+"='"+referencia+"' ");
//			}
//			
//			logger.debug(buf.toString());
//		
//			List<?> vResult = dao.getJdbcDao().doQuery(buf.toString(), dao, false);
//			return (List<HTSPagosVo>)vResult;
//		}
//		catch (Exception exception) {
//			logger.debug("Error al consultar reservacion", exception);
//			return null;
//		}
//	}
	
//	@SuppressWarnings("unchecked")
//	public static List<HTSPagosVo> searchByReservation(final String cveReserva, final int cvePlataforma) {
//		HTSPagosTarjetaDao dao = getInstance();
//		String query = String.format("SELECT * FROM %s where %s='%s' and %s=%d order by 1 desc",
//				TABLE_NAME,FIELD_CVE_RESERVACION,cveReserva,FIELD_CVE_PLATAFORMA, cvePlataforma);
//		try {
//			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
//			if(vResult != null && !vResult.isEmpty()){
//				return (List<HTSPagosVo>)vResult;
//			}else{
//				return null;
//			}
//		}catch (Exception exception) {
//			logger.debug(query, exception);
//			return null;
//		}
//	}
//	
//	public static boolean updateStatus(final String cveReserva, final int cvePlataforma, final StatusReservaEnum cveStatus) throws DBDataAccessException {
//		HTSPagosTarjetaDao dao = getInstance();
//		final String updateCommand = 
//			String.format("UPDATE %s SET %s = '%s' WHERE %s = '%s' and %s = %d", 
//					TABLE_NAME, FIELD_STATUS_PAGO , cveStatus.toString(), FIELD_CVE_RESERVACION, cveReserva, FIELD_CVE_PLATAFORMA, cvePlataforma ) ;
//		try {
//			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
//				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
//					PreparedStatement m_dbStatement = null;
//					logger.debug("HtsPagosDao.update > Reserva:"+cveReserva+" " + cveStatus.toString());
//					m_dbStatement = conn.prepareStatement(updateCommand); 
//					return m_dbStatement;
//				}
//			}, true);
//			return (rowsAffected > 0);
//		}
//		catch (DataAccessException exception) {
//			throw new DBDataAccessException(exception, updateCommand);
//		}
//	}
	
//	public static boolean updateField(final String cveReserva, final int plat, final String field, final String value) throws DBDataAccessException {
//		HTSPagosTarjetaDao dao = getInstance();
//		final String updateCommand = 
//			String.format("UPDATE %s SET %s = '%s' WHERE %s = %d and %s = '%s'", 
//					TABLE_NAME, field , value,FIELD_CVE_PLATAFORMA, plat, FIELD_CVE_RESERVACION, cveReserva ) ;
//		try {
//			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
//				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
//					PreparedStatement m_dbStatement = null;
//					logger.debug("HConReservationsDao.update > Reserva:"+cveReserva+" " +field+"="+ value);
//					m_dbStatement = conn.prepareStatement(updateCommand); 
//					return m_dbStatement;
//				}
//			}, true);
//			return (rowsAffected > 0);
//		}
//		catch (DataAccessException exception) {
//			throw new DBDataAccessException(exception, updateCommand);
//		}
//	}
	
	public static boolean insertRecord(final HTSPagosTarjetaVo pago ){
		
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?, ?, ?, ?) ", 
				TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" = " +pago);

		try {
//			DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd",new Locale("ES"));
//			final Date checkin = (Date)formatter.parse(fchCheckin);
//			final Date checkout = (Date)formatter.parse(fchCheckout);
			
			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				//DecimalFormat df = new DecimalFormat("#.###");
				int i=1;
				statement.setString(i++, pago.getOrdenId());
				statement.setString(i++, pago.getCveReservacion());
				statement.setInt(i++, pago.getCvePlataforma());
				statement.setString(i++, pago.getPlataformaPago());
				statement.setString(i++, pago.getCodigoRespuesta());
				statement.setString(i++, pago.getReferencia());
				statement.setString(i++, pago.getRespuesta());
				return statement;
				}
			
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en reservaciones: "+exception,exception);
			return false;
		}
		
	}
	
//	public static boolean deleteReservasByStatus(StatusReservaEnum statusReserva) {
//		String deleteCommand = " DELETE FROM " + TABLE_NAME+" WHERE "+FIELD_STATUS_RESERVA +"= '"+statusReserva.toString()+"'";
//		int response = 0;
//		logger.debug(deleteCommand);
//		HTSPagosDao dao = getInstance();
//		synchronized(dao){
//			try {
//				response = dao.getJdbcDao().doUpdate(deleteCommand, false);
//				logger.info("Deleted " + response + " rows from "+TABLE_NAME+" by cleaning thread");
//			} catch (Throwable e) {
//				logger.error(e);
//				throw new RuntimeException(" Intentando borrar Reservaciones", e);
//			}
//			return response > 0;
//		}
//	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HTSPagosTarjetaVo data = new HTSPagosTarjetaVo();
		
		data.setPagosId(BasicFunctions.getInt(result, FIELD_PAGOS_ID, null));
		data.setOrdenId(BasicFunctions.getString(result, FIELD_ORDEN_ID, null));
		data.setCveReservacion(BasicFunctions.getString(result, FIELD_CVE_RESERVACION, null));
		data.setCvePlataforma(BasicFunctions.getInt(result, FIELD_CVE_PLATAFORMA, null));
		data.setPlataformaPago(BasicFunctions.getString(result, FIELD_REFERENCIA, null));
		data.setCodigoRespuesta(BasicFunctions.getString(result, FIELD_CODIGO_RESPUESTA, null));
		data.setReferencia(BasicFunctions.getString(result, FIELD_REFERENCIA, ""));
		data.setRespuesta(BasicFunctions.getString(result, FIELD_RESPUESTA, ""));
		data.setFchRegistro(BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null));
		
		return data;
	}
}
