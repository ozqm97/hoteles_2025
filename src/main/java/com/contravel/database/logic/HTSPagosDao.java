package com.contravel.database.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class HTSPagosDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( HTSPagosDao.class );

	private static HTSPagosDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_pagos";
	private static final String FIELD_CVE_PAGOS = "CVE_PAGOS";
	private static final String FIELD_CVE_RESERVACION = "CVE_RESERVACION";
	private static final String FIELD_CVE_PLATAFORMA = "CVE_PLATAFORMA";
	private static final String FIELD_REFERENCIA = "REFERENCIA";
	private static final String FIELD_TIPO_PAGO = "TIPO_PAGO";
	private static final String FIELD_STATUS_PAGO = "STATUS_PAGO";
	private static final String FIELD_PRECIO_TOTAL_FINAL = "PRECIO_TOTAL_FINAL";
	private static final String FIELD_PRECIO_AGENCIA_FINAL = "PRECIO_AGENCIA_FINAL";
	private static final String FIELD_PRECIO_COBRO = "PRECIO_COBRO";
	private static final String FIELD_CURRENCY = "CURRENCY";
	private static final String FIELD_CONFIRMO = "CONFIRMO";
	private static final String FIELD_FCH_OPERACION = "FCH_OPERACION";
	private static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	private static final String FIELD_PARAMS = "PARAMS";
	private static final String FIELD_URL_PAGO = "URL_PAGO";
	private static final String FIELD_TIPO_MONTO = "TIPO_MONTO";
	
	private static final String[] ALL_FIELDS = {FIELD_CVE_RESERVACION,FIELD_CVE_PLATAFORMA,FIELD_REFERENCIA,FIELD_TIPO_PAGO,FIELD_STATUS_PAGO,
		FIELD_PRECIO_TOTAL_FINAL, FIELD_PRECIO_AGENCIA_FINAL, FIELD_PRECIO_COBRO, FIELD_CURRENCY,FIELD_CONFIRMO,FIELD_FCH_OPERACION,FIELD_PARAMS,FIELD_TIPO_MONTO};

	private JdbcDaoSupportExt m_dao;
	
	private HTSPagosDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HTSPagosDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HTSPagosDao)SpringApplicationContext.getBean("instancePagosDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<HTSPagosVo> searchAll() throws DBDataAccessException {
		HTSPagosDao dao = getInstance();
		String query = String.format("SELECT * FROM %s", TABLE_NAME);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HTSPagosVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<HTSPagosVo> searchByReservation(final String cveReserva) throws DBDataAccessException {
		HTSPagosDao dao = getInstance();
		String query = String.format("SELECT * FROM %s where %s='%s'",
				TABLE_NAME,FIELD_CVE_RESERVACION,cveReserva);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HTSPagosVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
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
	
	@SuppressWarnings("unchecked")
	public static List<HTSPagosVo> searchByReservation(final String cveReserva, final int cvePlataforma) {
		HTSPagosDao dao = getInstance();
		String query = String.format("SELECT * FROM %s where %s='%s' and %s=%d order by 1 desc",
				TABLE_NAME,FIELD_CVE_RESERVACION,cveReserva,FIELD_CVE_PLATAFORMA, cvePlataforma);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return (List<HTSPagosVo>)vResult;
			}else{
				return null;
			}
		}catch (Exception exception) {
			logger.debug(query, exception);
			return null;
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<HTSPagosVo> searchByReference(final String reference) {
		HTSPagosDao dao = getInstance();
		String query = String.format("SELECT * FROM %s where %s='%s' order by 1 desc",
				TABLE_NAME,FIELD_REFERENCIA,reference);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return (List<HTSPagosVo>)vResult;
			}else{
				return null;
			}
		}catch (Exception exception) {
			logger.debug(query, exception);
			return null;
		}
	}
	
	public static boolean updateStatus(final String cveReserva, final int cvePlataforma, final StatusReservaEnum cveStatus) throws DBDataAccessException {
		HTSPagosDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = '%s' and %s = %d", 
					TABLE_NAME, FIELD_STATUS_PAGO , cveStatus.toString(), FIELD_CVE_RESERVACION, cveReserva, FIELD_CVE_PLATAFORMA, cvePlataforma ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("HtsPagosDao.update > Reserva:"+cveReserva+" " + cveStatus.toString());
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
	
	public static boolean updateField(final String cveReserva, final int plat, final String field, final String value) throws DBDataAccessException {
		HTSPagosDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = %d and %s = '%s'", 
					TABLE_NAME, field , value,FIELD_CVE_PLATAFORMA, plat, FIELD_CVE_RESERVACION, cveReserva ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("HConReservationsDao.update > Reserva:"+cveReserva+" " +field+"="+ value);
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
	
	public static boolean insertRecord(final HTSPagosVo pago ){
		
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", 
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
				statement.setString(i++, pago.getCveReservacion());
				statement.setInt(i++, pago.getCvePlataforma());
				statement.setString(i++, pago.getReferencia());
				statement.setString(i++, pago.getTipoPago());
				statement.setString(i++, pago.getStatusPago());
				statement.setString(i++, pago.getPrecioFinal());
				statement.setString(i++, pago.getPrecioAgencia());
				statement.setString(i++, pago.getPrecioCobro());
				statement.setString(i++, pago.getCurrency());
				statement.setString(i++, pago.getConfirmo());
				statement.setTimestamp(i++, pago.getFchOperacion() !=null ? new Timestamp(pago.getFchOperacion().getTime()):null);
				statement.setString(i++, pago.getParams());
				statement.setString(i++, pago.getTipoMonto());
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
		HTSPagosVo reservations = new HTSPagosVo();
		
		reservations.setCvePagos(BasicFunctions.getInt(result, FIELD_CVE_PAGOS, null));
		reservations.setCveReservacion(BasicFunctions.getString(result, FIELD_CVE_RESERVACION, null));
		reservations.setCvePlataforma(BasicFunctions.getInt(result, FIELD_CVE_PLATAFORMA, null));
		reservations.setReferencia(BasicFunctions.getString(result, FIELD_REFERENCIA, null));
		reservations.setTipoPago(BasicFunctions.getString(result, FIELD_TIPO_PAGO, null));
		reservations.setStatusPago(BasicFunctions.getString(result, FIELD_STATUS_PAGO, ""));
		reservations.setPrecioFinal(BasicFunctions.getString(result, FIELD_PRECIO_TOTAL_FINAL, ""));
		reservations.setPrecioAgencia(BasicFunctions.getString(result, FIELD_PRECIO_AGENCIA_FINAL, ""));
		reservations.setPrecioCobro(BasicFunctions.getString(result, FIELD_PRECIO_COBRO, null));
		reservations.setCurrency(BasicFunctions.getString(result, FIELD_CURRENCY, null));
		reservations.setConfirmo(BasicFunctions.getString(result, FIELD_CONFIRMO, null));
		reservations.setFchOperacion(BasicFunctions.getTimestamp(result, FIELD_FCH_OPERACION, null));
		reservations.setFchRegistro(BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null));
		reservations.setTipoMonto(BasicFunctions.getString(result, FIELD_TIPO_MONTO, null));
		reservations.setParams(BasicFunctions.getString(result, FIELD_PARAMS, null));
		
		return reservations;
	}
}
