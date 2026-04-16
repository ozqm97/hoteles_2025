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
	
public class HConHuespedDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( HConHuespedDao.class );

	private static HConHuespedDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_huesped";
	private static final String FIELD_CVE_HUESPED = "CVE_HUESPED";
	public static final String FIELD_CVE_RESERVACION = "CVE_RESERVACION";
	public static final String FIELD_CVE_PLATAFORMA = "CVE_PLATAFORMA";
	public static final String FIELD_CVE_AGENCIA = "CVE_AGENCIA";
	private static final String FIELD_TIPO_HUESPED = "TIPO_HUESPED";
	public static final String FIELD_TITULO = "TITULO";
	public static final String FIELD_NOMBRE = "NOMBRE";
	public static final String FIELD_APELLIDOS = "APELLIDOS";
	private static final String FIELD_EDAD = "EDAD";
	public static final String FIELD_EMAIL = "EMAIL";
	public static final String FIELD_TELEFONO = "TELEFONO";
	private static final String FIELD_CVE_HABITACION = "CVE_HABITACION";
	
	private static final String[] ALL_FIELDS = {FIELD_CVE_HUESPED, FIELD_CVE_RESERVACION,FIELD_CVE_PLATAFORMA,FIELD_CVE_AGENCIA,FIELD_TIPO_HUESPED,
		FIELD_TITULO,FIELD_NOMBRE, FIELD_APELLIDOS,FIELD_EDAD,FIELD_EMAIL,FIELD_TELEFONO,FIELD_CVE_HABITACION};

	private static final String[] FIELDS_INSERT = {FIELD_CVE_RESERVACION,FIELD_CVE_PLATAFORMA,FIELD_CVE_AGENCIA,FIELD_TIPO_HUESPED,
		FIELD_TITULO,FIELD_NOMBRE, FIELD_APELLIDOS,FIELD_EDAD,FIELD_EMAIL,FIELD_TELEFONO,FIELD_CVE_HABITACION};

	
	private JdbcDaoSupportExt m_dao;
	
	private HConHuespedDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HConHuespedDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HConHuespedDao)SpringApplicationContext.getBean("instanceHconHuespedDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<HConHuespedVo> searchAll() throws DBDataAccessException {
		HConHuespedDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s",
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
	public static List<HConHuespedVo> searchByHuesped(final String cveReserva, final String nombre, final int cvePlataforma) throws DBDataAccessException {
		HConHuespedDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s where %s='%s' and %s='%s'",
				TABLE_NAME, FIELD_CVE_RESERVACION, cveReserva, FIELD_NOMBRE, nombre);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConHuespedVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<HConHuespedVo> searchHuespedByField(final String field, final String cadena, final int cvePlataforma) throws DBDataAccessException {
		HConHuespedDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String cadenaBusqueda = "%"+cadena+"%";
		String query = String.format("SELECT "+fields+" FROM %s where %s = %d and upper(%s) like upper('%s') ",
				TABLE_NAME, field, FIELD_CVE_PLATAFORMA, cvePlataforma, cadenaBusqueda);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConHuespedVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<HConHuespedVo> searchHuespedByNameApp(final String name, final String cveAgencia, final boolean searchAll) throws DBDataAccessException {
		HConHuespedDao dao = getInstance();
		StringBuffer buf = new StringBuffer();
		buf.append("select * from "+TABLE_NAME+" where ");
		if(!searchAll){
			buf.append(FIELD_CVE_AGENCIA+" = '"+cveAgencia+"' and ");
		}
		
		buf.append("CONCAT(CONCAT("+FIELD_NOMBRE+", ' '),"+FIELD_APELLIDOS+")  like '%"+name+"%' group by "+FIELD_CVE_RESERVACION+" order by 1 desc;");

		try {
			List<?> vResult = dao.getJdbcDao().doQuery(buf.toString(), dao, false);
			return (List<HConHuespedVo>)vResult;
		}
		catch (Exception exception) {
			logger.debug(buf.toString(),exception);
		}
		return null;
	}
	
	
	@SuppressWarnings("unchecked")
	public static List<HConHuespedVo> searchByReserva(final String cveReserva, final int cvePlataforma) throws DBDataAccessException {
		HConHuespedDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s where %s='%s' and %s = %d",
				TABLE_NAME, FIELD_CVE_RESERVACION, cveReserva, FIELD_CVE_PLATAFORMA,cvePlataforma);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConHuespedVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static HConHuespedVo searchTitularByReserva(final String cveReserva, final int cvePlataforma) throws DBDataAccessException {
		HConHuespedDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s where %s='%s' and %s = %d and %s = %s" ,
				TABLE_NAME, FIELD_CVE_RESERVACION, cveReserva, FIELD_CVE_PLATAFORMA, cvePlataforma, FIELD_TIPO_HUESPED, TipoHuespedEnum.TIPO_CLIENTE.toInt());
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return (HConHuespedVo)vResult.get(0);
			}
			return null;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static boolean insertRecord(final String cveReservacion, final int cvePlataforma, final String cveAgencia, final TipoHuespedEnum tipoHuesped, 
			final String titulo, final String nombre, final String apellidos, final String edad,
			final String email,final String telefono, final String cveHabitacion){
		String fields = BasicFunctions.concat(FIELDS_INSERT, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", 
				TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + updateCommand);

		try {			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, cveReservacion);
				statement.setInt(i++, cvePlataforma);
				statement.setString(i++, cveAgencia);
				statement.setInt(i++, tipoHuesped.toInt());
				statement.setString(i++, titulo);
				statement.setString(i++, nombre!=null?nombre.trim():"");
				statement.setString(i++, apellidos!=null?apellidos.trim():"");
				statement.setString(i++, edad);
				statement.setString(i++, email);
				statement.setString(i++, telefono);
				statement.setString(i++, cveHabitacion);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir huesped: "+exception,exception);
			return false;
		}
		
	}
	
	public static boolean updateField(final int cveHuesped, final String field, final String value) throws DBDataAccessException {
		HConHuespedDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = %s", 
					TABLE_NAME, field , value, FIELD_CVE_HUESPED, cveHuesped ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("HConHuespedDao.update > Huesped:"+cveHuesped+" " +field+"="+ value);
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

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HConHuespedVo huesped = new HConHuespedVo();
		
		huesped.setCveHuesped(BasicFunctions.getInt(result, FIELD_CVE_HUESPED, null));
		huesped.setCveReservacion(BasicFunctions.getString(result, FIELD_CVE_RESERVACION, null));
		huesped.setCvePlataforma(BasicFunctions.getInt(result, FIELD_CVE_PLATAFORMA, null));
		
		
		huesped.setCveAgencia(BasicFunctions.getString(result, FIELD_CVE_AGENCIA, null));
		huesped.setTipoHuesped(TipoHuespedEnum.toRequestType(BasicFunctions.getInt(result, FIELD_TIPO_HUESPED, null)));
		
		huesped.setTitulo(BasicFunctions.getString(result, FIELD_TITULO, null));
		huesped.setNombre(BasicFunctions.getString(result, FIELD_NOMBRE, null));
		huesped.setApellidos(BasicFunctions.getString(result, FIELD_APELLIDOS, null));
		huesped.setEdad(BasicFunctions.getString(result, FIELD_EDAD, null));
		huesped.setEmail(BasicFunctions.getString(result, FIELD_EMAIL, null));
		huesped.setTelefono(BasicFunctions.getString(result, FIELD_TELEFONO, null));
		huesped.setCveHabitacion(BasicFunctions.getString(result, FIELD_CVE_HABITACION, null));
		
		return huesped;
	}
}
