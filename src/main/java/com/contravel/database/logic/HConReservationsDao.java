package com.contravel.database.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class HConReservationsDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( HConReservationsDao.class );

	private static HConReservationsDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_reservaciones";
	private static final String FIELD_CVE_RESERVACION = "CVE_RESERVACION";
	private static final String FIELD_CVE_PLATAFORMA = "CVE_PLATAFORMA";
	private static final String FIELD_CVE_EXTERNA = "CVE_EXTERNA";
	private static final String FIELD_CVE_USUARIO = "CVE_USUARIO";
	private static final String FIELD_CVE_AGENCIA = "CVE_AGENCIA";
	private static final String FIELD_NOM_AGENCIA = "NOM_AGENCIA";
	public static final String FIELD_REF_AGENCIA = "REF_AGENCIA";
	private static final String FIELD_STATUS_RESERVA = "STATUS_RESERVA";
	private static final String FIELD_FCH_RESERVACION = "FCH_RESERVACION";
	private static final String FIELD_FCH_CHECKIN = "FCH_CHECKIN";
	private static final String FIELD_FCH_CHECKOUT = "FCH_CHECKOUT";
	private static final String FIELD_CVE_HOTEL = "CVE_HOTEL";
	private static final String FIELD_NOMBRE_HOTEL = "NOMBRE_HOTEL";
	public static final String FIELD_NOCHES_TOTALES = "NOCHES_TOTALES";
	public static final String FIELD_PRECIO_TOTAL = "PRECIO_TOTAL";
	public static final String FIELD_PRECIO_NETO = "PRECIO_NETO";
	public static final String FIELD_PRECIO_CALCULO = "PRECIO_CALCULO";
	public static final String FIELD_PRECIO_RESPONSE = "PRECIO_RESPONSE";
	private static final String FIELD_AVAIL_STATUS = "AVAIL_STATUS";
	public static final String FIELD_COMISION = "COMISION";
	public static final String FIELD_COMISION_CLIENTE = "COMISION_CLIENTE";
	public static final String FIELD_FORMA_PAGO = "FORMA_PAGO";
	
	public static final String FIELD_PARAMS = "PARAMS";
	private static final String FIELD_DESTINO = "DESTINO";
	private static final String FIELD_PAIS = "PAIS";
	
	public static final String FIELD_CURRENCY = "CURRENCY";
	
	private static final String[] ALL_FIELDS = {FIELD_CVE_RESERVACION,FIELD_CVE_USUARIO,FIELD_CVE_AGENCIA, FIELD_REF_AGENCIA, FIELD_NOM_AGENCIA,
		FIELD_STATUS_RESERVA,FIELD_FCH_RESERVACION, FIELD_FCH_CHECKIN,FIELD_FCH_CHECKOUT,FIELD_CVE_HOTEL,
		FIELD_NOMBRE_HOTEL,FIELD_NOCHES_TOTALES, FIELD_PRECIO_TOTAL,FIELD_AVAIL_STATUS,FIELD_CURRENCY,FIELD_CVE_PLATAFORMA,
		FIELD_PRECIO_NETO, FIELD_PRECIO_CALCULO, FIELD_PRECIO_RESPONSE,FIELD_COMISION,FIELD_COMISION_CLIENTE,FIELD_FORMA_PAGO,FIELD_DESTINO,FIELD_PAIS,FIELD_CVE_EXTERNA};

	private JdbcDaoSupportExt m_dao;
	
	private HConReservationsDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HConReservationsDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HConReservationsDao)SpringApplicationContext.getBean("instanceReservationsDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<HConReservationsVo> searchAll() throws DBDataAccessException {
		HConReservationsDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT * FROM %s",
				TABLE_NAME);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConReservationsVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<HConReservationsVo> searchByReservation(final String cveReserva) throws DBDataAccessException {
		HConReservationsDao dao = getInstance();
		String query = String.format("SELECT * FROM %s where %s='%s'",
				TABLE_NAME,FIELD_CVE_RESERVACION,cveReserva);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConReservationsVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static List<HConReservationsVo> searchByReservation(	String cveReserva, String referencia, boolean accesos) {
		HConReservationsDao dao = getInstance();
		
		StringBuffer buf = new StringBuffer();
		
		buf.append("SELECT * FROM "+TABLE_NAME+" where "+FIELD_CVE_RESERVACION+"='"+cveReserva+"' ");
		if(!accesos){
			buf.append("AND "+FIELD_CVE_AGENCIA+"='"+referencia+"' ");
		}
		
		logger.debug(buf.toString());
		
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(buf.toString(), dao, false);
			return (List<HConReservationsVo>)vResult;
		}
		catch (Exception exception) {
			logger.debug("Error al consultar reservacion", exception);
			return null;
		}
	}
	
	public static List<HConReservationsVo> searchByRefAgencia(	String cveReserva, String referencia, boolean accesos) {
		HConReservationsDao dao = getInstance();
		
		StringBuffer buf = new StringBuffer();
		
		buf.append("SELECT * FROM "+TABLE_NAME+" where "+FIELD_CVE_RESERVACION+"='"+cveReserva+"' ");
		if(!accesos){
			buf.append("AND "+FIELD_REF_AGENCIA+"='"+referencia+"' ");
		}
		
		logger.debug(buf.toString());
		
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(buf.toString(), dao, false);
			return (List<HConReservationsVo>)vResult;
		}
		catch (Exception exception) {
			logger.debug("Error al consultar reservacion", exception);
			return null;
		}
	}
	
	public static List<HConReservationsVo> searchByDates(Date fchInicio, Date fchFin, String referencia, boolean accesos) {
		HConReservationsDao dao = getInstance();
		
		StringBuffer buf = new StringBuffer();
		
		try {
			buf.append("SELECT * FROM "+TABLE_NAME+" where FCH_CHECKIN between '"+BasicFunctions.dateToString(fchInicio, "yyyy-MM-dd")+"' and '"+BasicFunctions.dateToString(fchFin, "yyyy-MM-dd")+"' ");
			
			if(!accesos){
				buf.append(" AND "+FIELD_CVE_AGENCIA+"='"+referencia+"' ");
			}
			
			logger.debug(buf.toString());
		
			List<?> vResult = dao.getJdbcDao().doQuery(buf.toString(), dao, false);
			return (List<HConReservationsVo>)vResult;
		}
		catch (Exception exception) {
			logger.debug("Error al consultar reservacion", exception);
			return null;
		}
	}
	
	public static List<HConReservationsVo> searchByDatesReserva(Date fchInicio, Date fchFin, String referencia, boolean accesos) {
		HConReservationsDao dao = getInstance();
		
		StringBuffer buf = new StringBuffer();
		
		try {
			buf.append("SELECT * FROM "+TABLE_NAME+" where "+FIELD_FCH_RESERVACION+" between '"+BasicFunctions.dateToString(fchInicio, "yyyy-MM-dd")+"' and '"+BasicFunctions.dateToString(fchFin, "yyyy-MM-dd")+"' ");
			
			if(!accesos){
				buf.append(" AND "+FIELD_CVE_AGENCIA+"='"+referencia+"' ");
			}
			
			logger.debug(buf.toString());
		
			List<?> vResult = dao.getJdbcDao().doQuery(buf.toString(), dao, false);
			return (List<HConReservationsVo>)vResult;
		}
		catch (Exception exception) {
			logger.debug("Error al consultar reservacion", exception);
			return null;
		}
	}
	
	//@SuppressWarnings("unchecked")
	public static HConReservationsVo searchByReservation(final String cveReserva, final int cvePlataforma) {
		HConReservationsDao dao = getInstance();
		//String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT * FROM %s where %s='%s' and %s=%d",
				TABLE_NAME,FIELD_CVE_RESERVACION,cveReserva,FIELD_CVE_PLATAFORMA, cvePlataforma);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null && !vResult.isEmpty()){
				return (HConReservationsVo)(vResult.get(0));
			}
		}
		catch (Exception e) {
			
			logger.debug(e.getCause(),e);
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static List<HConReservationsVo> searchByReservation(final String cveReserva,final StatusReservaEnum statusReserva) throws DBDataAccessException {
		HConReservationsDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT * FROM %s where %s='%s'" ,
				TABLE_NAME,FIELD_CVE_RESERVACION,cveReserva);
		if(statusReserva == StatusReservaEnum.STATUS_CONFIM){
			query = query + " AND "+FIELD_STATUS_RESERVA+"='"+statusReserva+"' AND "+FIELD_FCH_CHECKIN+" >= CURRENT_TIMESTAMP()";
		}else if(statusReserva != null){
			query = query + " AND "+FIELD_STATUS_RESERVA+"='"+statusReserva+"'";
		}
		
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConReservationsVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<HConReservationsVo> searchReservationByName(final String field, final String cadena) throws DBDataAccessException {
		HConReservationsDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String cadenaBusqueda = "%"+cadena+"%";
		String query = String.format("SELECT * FROM %s where %s='%s'",
				TABLE_NAME,field,cadenaBusqueda);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConReservationsVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static boolean updateStatus(final String cveReserva, final int cvePlataforma, final StatusReservaEnum cveStatus) throws DBDataAccessException {
		HConReservationsDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = '%s' and %s = %d", 
					TABLE_NAME, FIELD_STATUS_RESERVA , cveStatus.toString(), FIELD_CVE_RESERVACION, cveReserva, FIELD_CVE_PLATAFORMA, cvePlataforma ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("HConReservationsDao.update > Reserva:"+cveReserva+" " + cveStatus.toString());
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
	

	public static boolean updateDates(final String cveReserva, final long checkIn, final long checkOut) throws DBDataAccessException {
		HConReservationsDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = ?, %s = ? WHERE %s = '%s'", 
					TABLE_NAME, FIELD_FCH_CHECKIN , FIELD_FCH_CHECKOUT, FIELD_CVE_RESERVACION, cveReserva ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("HConReservationsDao.update Date > Reserva:"+cveReserva);
					m_dbStatement = conn.prepareStatement(updateCommand);
					m_dbStatement.setTimestamp(1, new Timestamp(checkIn));
					m_dbStatement.setTimestamp(2, new Timestamp(checkOut));
					return m_dbStatement;
				}
			}, true);
			return (rowsAffected > 0);
		}
		catch (Throwable exception) {
			throw new DBDataAccessException(exception, updateCommand);
		}
	}
	
	public static boolean updateConcatData(final String cveReserva, final int plat, final String field, final String value){
		
		HConReservationsDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = CONCAT(%s, '%s' ) WHERE %s = %d and %s = '%s'", 
					TABLE_NAME, field , field, value,FIELD_CVE_PLATAFORMA, plat, FIELD_CVE_RESERVACION, cveReserva ) ;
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
		catch (Exception exception) {
			exception.printStackTrace();
			logger.debug("Error en actualizar dato:"+field+" = "+value,exception);
			return false;
		}
		
	}
	
	public static boolean updateField(final String cveReserva, final int plat, final String field, final String value) throws DBDataAccessException {
		HConReservationsDao dao = getInstance();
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
	
	public static boolean insertRecord(final String cveReservacion, final int cvePlataforma, final String cveUsuario, 
			final String cveAgencia, final String refAgencia, final String nomAgencia, final StatusReservaEnum cveStatus,
			final Date fchCheckin, final Date fchCheckout, final String cveHotel,
			final String nomHotel, final Integer numNoches, final double precioTotal, final String availStatus, 
			final String currency, final double precioNeto, final double precioAgencia, final String precioResponse, 
			final double comision, final double comisionCliente,final String formaPago, final String destino, final String pais){
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", 
				TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for cveReservacion="  +cveReservacion+" plataforma="+cvePlataforma+" cveUsuario="+cveUsuario+" cveAgencia="+cveAgencia+
				" cveStatus="+cveStatus+" fchCheckin="+fchCheckin+" fchCheckout="+fchCheckout+" cveHotel="+cveHotel+" nomHotel="+nomHotel+
				" numNoches="+numNoches+" precioTotal="+precioTotal+" availStatus="+availStatus+" currency="+currency);

		try {
			DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd",new Locale("ES"));
//			final Date checkin = (Date)formatter.parse(fchCheckin);
//			final Date checkout = (Date)formatter.parse(fchCheckout);
			
			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				DecimalFormat df = new DecimalFormat("#.##");
				int i=1;
				statement.setString(i++, cveReservacion);
				statement.setString(i++, cveUsuario);
				statement.setString(i++, cveAgencia);
				statement.setString(i++, refAgencia);
				statement.setString(i++, nomAgencia);
				statement.setString(i++, cveStatus.toString());
				statement.setTimestamp(i++, new Timestamp(System.currentTimeMillis()));
				statement.setTimestamp(i++, new Timestamp(fchCheckin.getTime()));
				statement.setTimestamp(i++, new Timestamp(fchCheckout.getTime()));
				statement.setString(i++, cveHotel);
				statement.setString(i++, nomHotel);
				statement.setInt(i++, numNoches);
				statement.setString(i++, df.format(precioTotal));
				statement.setString(i++, availStatus);
				statement.setString(i++, currency);
				statement.setInt(i++, cvePlataforma);
				statement.setString(i++, df.format(precioNeto));
				statement.setString(i++, df.format(precioAgencia));
				statement.setString(i++, precioResponse);
				statement.setDouble(i++, comision);
				statement.setDouble(i++, comisionCliente);
				statement.setString(i++, formaPago);
				statement.setString(i++, destino);
				statement.setString(i++, pais);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en reservaciones: "+exception,exception);
			return false;
		}
		
	}
	
	
	public static boolean insertRecord(final HConReservationsVo reserva){
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String values = BasicFunctions.concatRepeat("?", ",", ALL_FIELDS.length);
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES ("+values+") ", 
				TABLE_NAME);
//		logger.debug("INSERT INTO "+TABLE_NAME+" for cveReservacion="  +reserva.getCveReservacion()+" plataforma="+cvePlataforma+" cveUsuario="+cveUsuario+" cveAgencia="+cveAgencia+
//				" cveStatus="+cveStatus+" fchCheckin="+fchCheckin+" fchCheckout="+fchCheckout+" cveHotel="+cveHotel+" nomHotel="+nomHotel+
//				" numNoches="+numNoches+" precioTotal="+precioTotal+" availStatus="+availStatus+" currency="+currency);

		try {
			DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd",new Locale("ES"));
//			final Date checkin = (Date)formatter.parse(fchCheckin);
//			final Date checkout = (Date)formatter.parse(fchCheckout);
			
			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, reserva.getCveReservacion());
				statement.setString(i++, reserva.getCveUsuario());
				statement.setString(i++, reserva.getCveAgencia());
				statement.setString(i++, reserva.getRefAgencia());
				statement.setString(i++, reserva.getNomAgencia());
				statement.setString(i++, reserva.getStatusReservaStr());
				statement.setTimestamp(i++, new Timestamp(System.currentTimeMillis()));
				statement.setTimestamp(i++, new Timestamp(reserva.getFchCheckin().getTime()));
				statement.setTimestamp(i++, new Timestamp(reserva.getFchCheckout().getTime()));
				statement.setString(i++, reserva.getCveHotel());
				statement.setString(i++, reserva.getNomHotel());
				statement.setInt(i++, reserva.getNochesTotales());
				statement.setString(i++, reserva.getPrecioTotal());
				statement.setString(i++, reserva.getAvailStatus());
				statement.setString(i++, reserva.getCurrency());
				statement.setInt(i++, reserva.getCvePlataforma());
				statement.setString(i++, reserva.getPrecioNeto());
				statement.setString(i++, reserva.getPagoAgencia());
				statement.setString(i++, reserva.getPrecioResponse());
				statement.setDouble(i++, reserva.getComision());
				statement.setDouble(i++, reserva.getComisionCliente());
				statement.setString(i++, reserva.getFormaPago());
				statement.setString(i++, reserva.getDestino());
				statement.setString(i++, reserva.getPais());
				statement.setString(i++, reserva.getCveExterna());
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en reservaciones:  "+exception,exception);
			return false;
		}
		
	}
	
	public static boolean deleteReservasByStatus(StatusReservaEnum statusReserva) {
		String deleteCommand = " DELETE FROM " + TABLE_NAME+" WHERE "+FIELD_STATUS_RESERVA +"= '"+statusReserva.toString()+"'";
		int response = 0;
		logger.debug(deleteCommand);
		HConReservationsDao dao = getInstance();
		synchronized(dao){
			try {
				response = dao.getJdbcDao().doUpdate(deleteCommand, false);
				logger.info("Deleted " + response + " rows from "+TABLE_NAME+" by cleaning thread");
			} catch (Throwable e) {
				logger.error(e);
				throw new RuntimeException(" Intentando borrar Reservaciones", e);
			}
			return response > 0;
		}
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HConReservationsVo reservations = new HConReservationsVo();
		
		reservations.setCveReservacion(BasicFunctions.getString(result, FIELD_CVE_RESERVACION, null));
		reservations.setCvePlataforma(BasicFunctions.getInt(result, FIELD_CVE_PLATAFORMA, null));
		reservations.setCveUsuario(BasicFunctions.getString(result, FIELD_CVE_USUARIO, null));
		reservations.setCveExterna(BasicFunctions.getString(result, FIELD_CVE_EXTERNA, null));
		reservations.setCveAgencia(BasicFunctions.getString(result, FIELD_CVE_AGENCIA, ""));
		reservations.setRefAgencia(BasicFunctions.getString(result, FIELD_REF_AGENCIA, ""));
		reservations.setNomAgencia(BasicFunctions.getString(result, FIELD_NOM_AGENCIA, ""));
		reservations.setStatusReserva(StatusReservaEnum.toStatusType(BasicFunctions.getString(result, FIELD_STATUS_RESERVA, null)));
		reservations.setFchReservacion(BasicFunctions.getTimestamp(result, FIELD_FCH_RESERVACION, null));
		reservations.setFchReservacionStr(BasicFunctions.timeToString(reservations.getFchReservacion().getTime(),"dd-MMMM-yyyy HH:mm:ss"));
		reservations.setFchCheckin(BasicFunctions.getTimestamp(result, FIELD_FCH_CHECKIN, null));
		reservations.setFchCheckout(BasicFunctions.getTimestamp(result, FIELD_FCH_CHECKOUT, null));
		reservations.setFchCheckinString(BasicFunctions.timeToString(reservations.getFchCheckin().getTime(),"dd-MMM-yyyy"));
		reservations.setFchCheckoutString(BasicFunctions.timeToString(reservations.getFchCheckout().getTime(),"dd-MMM-yyyy"));
		reservations.setCveHotel(BasicFunctions.getString(result, FIELD_CVE_HOTEL, null));
		reservations.setNomHotel(BasicFunctions.getString(result, FIELD_NOMBRE_HOTEL, null));
		reservations.setNochesTotales(BasicFunctions.getInt(result, FIELD_NOCHES_TOTALES, null));
		reservations.setPrecioTotal(BasicFunctions.getString(result, FIELD_PRECIO_TOTAL, null));
		
		reservations.setPagoAgencia(BasicFunctions.getString(result, FIELD_PRECIO_CALCULO, null));
		
		reservations.setPrecioResponse(BasicFunctions.getString(result, FIELD_PRECIO_RESPONSE, null));
		
		if(reservations.getPrecioResponse()!=null && !reservations.getPrecioResponse().isEmpty()){
			double precioNetoResponse = Double.parseDouble(reservations.getPrecioResponse());
			reservations.setPrecioNeto(String.format("%.2f", precioNetoResponse));
		}else{
			reservations.setPrecioNeto(BasicFunctions.getString(result, FIELD_PRECIO_NETO, null));
		}
		
		reservations.setAvailStatus(BasicFunctions.getString(result, FIELD_AVAIL_STATUS, null));
		reservations.setCurrency(BasicFunctions.getString(result, FIELD_CURRENCY, null));
		reservations.setComision(BasicFunctions.getDouble(result, FIELD_COMISION, null));
		reservations.setComisionCliente(BasicFunctions.getDouble(result, FIELD_COMISION_CLIENTE, null));
		reservations.setFormaPago(BasicFunctions.getString(result, FIELD_FORMA_PAGO, null));
		
		reservations.setDestino(BasicFunctions.getString(result, FIELD_DESTINO, null));
		reservations.setPais(BasicFunctions.getString(result, FIELD_PAIS, null));
		
		String params = BasicFunctions.getString(result, FIELD_PARAMS, null);
		
		Map<String, String> paramsMap = BasicFunctions.stringToMapPams(params, "\\|", "=");
		
		reservations.setParams(paramsMap);
		
		return reservations;
	}
}
