package com.contravel.database.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class HtsHabitacionDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( HtsHabitacionDao.class );

	private static HtsHabitacionDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_habitaciones";
	private static final String FIELD_CVE_HABITACIONES = "CVE_HABITACIONES";
	public static final String FIELD_CVE_RESERVACION = "CVE_RESERVACION";
	public static final String FIELD_CVE_PLATAFORMA = "CVE_PLATAFORMA";
	public static final String FIELD_NOMBRE_HABITACION = "NOMBRE_HABITACION";
	private static final String FIELD_CANTIDAD = "CANTIDAD";
	public static final String FIELD_REGIMEN = "REGIMEN";
	public static final String FIELD_ADULTOS = "ADULTOS";
	public static final String FIELD_CHILDREN = "CHILDREN";
	private static final String FIELD_OBSERVACIONES = "OBSERVACIONES";
	

	private static final String[] FIELDS_INSERT = {FIELD_CVE_RESERVACION,FIELD_CVE_PLATAFORMA,FIELD_NOMBRE_HABITACION,FIELD_CANTIDAD,
		FIELD_REGIMEN,FIELD_ADULTOS, FIELD_CHILDREN,FIELD_OBSERVACIONES};

	
	private JdbcDaoSupportExt m_dao;
	
	private HtsHabitacionDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HtsHabitacionDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HtsHabitacionDao)SpringApplicationContext.getBean("instanceHtsHabitaciondDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<HConHuespedVo> searchAll() throws DBDataAccessException {
		HtsHabitacionDao dao = getInstance();
		//String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT * FROM %s",
				TABLE_NAME);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConHuespedVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public static List<HtsHabitacionVo> searchByReserva(final String cveReserva, final int cvePlataforma) throws DBDataAccessException {
		HtsHabitacionDao dao = getInstance();
		String query = String.format("SELECT * FROM %s where %s='%s' and %s = %d",
				TABLE_NAME, FIELD_CVE_RESERVACION, cveReserva, FIELD_CVE_PLATAFORMA,cvePlataforma);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return (List<HtsHabitacionVo>)vResult;
			}
		}
		catch (DataAccessException exception) {
			exception.printStackTrace();
		}
		return null;
	}
	
	public static boolean insertRecord(final HtsHabitacionVo dato){
		String fields = BasicFunctions.concat(FIELDS_INSERT, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?, ?, ?, ?, ?) ", 
				TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + updateCommand);

		try {			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, dato.getCveReservacion());
				statement.setInt(i++, dato.getCvePlataforma());
				statement.setString(i++, dato.getNomHabitacion());
				statement.setInt(i++, dato.getCantidad());
				statement.setString(i++, dato.getRegimen());
				statement.setInt(i++, dato.getAdultos());
				statement.setInt(i++, dato.getChidren());
				statement.setString(i++, dato.getObservaciones());
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir habitaciones: "+exception,exception);
			return false;
		}
		
	}
	
//	public static boolean updateField(final int cveHuesped, final String field, final String value) throws DBDataAccessException {
//		HtsHabitacionDao dao = getInstance();
//		final String updateCommand = 
//			String.format("UPDATE %s SET %s = '%s' WHERE %s = %s", 
//					TABLE_NAME, field , value, FIELD_CVE_HUESPED, cveHuesped ) ;
//		try {
//			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
//				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
//					PreparedStatement m_dbStatement = null;
//					logger.debug("HConHuespedDao.update > Huesped:"+cveHuesped+" " +field+"="+ value);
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

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HtsHabitacionVo dato = new HtsHabitacionVo();
		
		dato.setCveHabitacion(BasicFunctions.getInt(result, FIELD_CVE_HABITACIONES, null));
		dato.setCveReservacion(BasicFunctions.getString(result, FIELD_CVE_RESERVACION, null));
		dato.setCvePlataforma(BasicFunctions.getInt(result, FIELD_CVE_PLATAFORMA, null));
		
		
		dato.setNomHabitacion(BasicFunctions.getString(result, FIELD_NOMBRE_HABITACION, null));
		dato.setCantidad(BasicFunctions.getInt(result, FIELD_CANTIDAD, 0));
		
		dato.setRegimen(BasicFunctions.getString(result, FIELD_REGIMEN, null));
		dato.setAdultos(BasicFunctions.getInt(result, FIELD_ADULTOS, 0));
		dato.setChidren(BasicFunctions.getInt(result, FIELD_CHILDREN, 0));
		dato.setObservaciones(BasicFunctions.getString(result, FIELD_OBSERVACIONES, null));
		
		return dato;
	}
}
