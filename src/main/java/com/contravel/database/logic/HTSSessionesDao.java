package com.contravel.database.logic;

import java.sql.Connection;
import java.sql.Date;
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
	
public class HTSSessionesDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( HTSSessionesDao.class );

	private static HTSSessionesDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_sessiones";
	private static final String FIELD_ID_SESSION = "ID_SESSION";
	public static final String FIELD_USUARIO = "USUARIO";
	public static final String FIELD_PARAM_USUARIO = "PARAM_USUARIO";
	public static final String FIELD_NUM_CUARTOS = "NUM_CUARTOS";
	public static final String FIELD_NUM_ADULTOS = "NUM_ADULTOS";
	public static final String FIELD_NUM_CHILD = "NUM_CHILD";
	public static final String FIELD_EDADES_CHILD = "EDADES_CHILD";
	public static final String FIELD_OPERACION = "OPERACION";
	public static final String FIELD_ESTATUS = "ESTATUS";
	public static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	public static final String FIELD_PARAMS_DATOS = "PARAMS_DATOS";
	
	private static final String[] ALL_FIELDS = {FIELD_ID_SESSION,FIELD_USUARIO,FIELD_PARAM_USUARIO,FIELD_NUM_CUARTOS,FIELD_NUM_ADULTOS,
		FIELD_NUM_CHILD,FIELD_EDADES_CHILD, FIELD_OPERACION, FIELD_ESTATUS,FIELD_FCH_REGISTRO,FIELD_PARAMS_DATOS};
	
	private static final String[] ALL_FIELDS_INSERT = {FIELD_USUARIO,FIELD_PARAM_USUARIO,FIELD_NUM_CUARTOS,FIELD_NUM_ADULTOS,
		FIELD_NUM_CHILD,FIELD_EDADES_CHILD, FIELD_OPERACION, FIELD_ESTATUS};

	private JdbcDaoSupportExt m_dao;
	
	private HTSSessionesDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HTSSessionesDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HTSSessionesDao)SpringApplicationContext.getBean("instanceHtsSessionesDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<HConPosterioresVo> searchAll() throws DBDataAccessException {
		HTSSessionesDao dao = getInstance();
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
	
	public static HConPosterioresVo searchIdSessiones(final int cveSessiones) throws DBDataAccessException {
		HConPosterioresVo result = null;
		HTSSessionesDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s where %s=%s",
				TABLE_NAME,FIELD_ID_SESSION,cveSessiones);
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
		HTSSessionesDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s where %s='%s' and %s=%d",
				TABLE_NAME,FIELD_USUARIO,cveReserva,FIELD_PARAM_USUARIO, cvePlataforma);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConPosterioresVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}

	@SuppressWarnings("unchecked")
	public static int searchIdMaxByReservation(final String cveReserva,final int cvePlataforma) throws DBDataAccessException {
		HTSSessionesDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s where %s='%s' and %s = %d order by %s DESC",
				TABLE_NAME,FIELD_USUARIO,cveReserva,FIELD_PARAM_USUARIO, cvePlataforma, FIELD_ID_SESSION);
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
	
	public static boolean updateField(final long idSession, final String field, final String value) throws DBDataAccessException {
		HTSSessionesDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = %d" , 
					TABLE_NAME, field , value, 
					FIELD_ID_SESSION, idSession ) ;
		
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("HTSSessioesDao.update > Session:"+idSession+" UPDATE :" +updateCommand);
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
	
	public static int expireRecords() throws DBDataAccessException {
		HTSSessionesDao dao = getInstance();
		//40 minutos
		final String updateCommand = String.format("UPDATE %s SET %s = '%s' WHERE %s = '%s' AND %s < CURRENT_TIMESTAMP - INTERVAL 40 MINUTE" , 
					TABLE_NAME, FIELD_ESTATUS , StatusSessionEnum.EXPIRED.toString(), 
					FIELD_ESTATUS , StatusSessionEnum.ACTIVE.toString() ,FIELD_FCH_REGISTRO ) ;
		
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("HTSSessioesDao.update Status > UPDATE :" +updateCommand);
					m_dbStatement = conn.prepareStatement(updateCommand);
					return m_dbStatement;
				}
			}, true);
			return rowsAffected;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, updateCommand);
		}
	}
	
	public static boolean insertRecord(final long idSession, final String usuario, final String paramUsuario, final int numCuartos,
			final String numAdultos,final String numChild, final String edadesChild, final String operacion, final String estatus, final String paramsDatos){
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP,?) ", 
				TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for " +"idSession=" + idSession +" paramUsuario=" + paramUsuario 
				+" numCuartos=" + numCuartos + " numAdultos=" +numAdultos	+ " numChild=" + numChild 
				+ " edadesChild=" + edadesChild + " operacion=" +operacion);
		
		try {
			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setLong(i++, idSession);
				statement.setString(i++, usuario);
				statement.setString(i++, paramUsuario);
				statement.setInt(i++, numCuartos);
				statement.setString(i++, numAdultos);
				statement.setString(i++, numChild);
				statement.setString(i++, edadesChild);
				statement.setString(i++, operacion);
				statement.setString(i++, estatus);
				statement.setString(i++, paramsDatos);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en Sessiones TH: "+exception,exception);
			return false;
		}
		
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HTSSessionesVo session = new HTSSessionesVo();
		
		session.setIdSession(BasicFunctions.getLong(result, FIELD_ID_SESSION, null));
		session.setUsuario(BasicFunctions.getString(result, FIELD_USUARIO, null));
		session.setParamUsuario(BasicFunctions.getString(result, FIELD_PARAM_USUARIO, null));
		session.setNumCuartos(BasicFunctions.getInt(result, FIELD_NUM_CUARTOS, null));
		session.setNumAdultos(BasicFunctions.getString(result, FIELD_NUM_ADULTOS, null));
		session.setNumChild(BasicFunctions.getString(result, FIELD_NUM_CHILD, null));
		session.setEdadesChild(BasicFunctions.getString(result, FIELD_EDADES_CHILD, null));
		session.setOperacion(BasicFunctions.getString(result, FIELD_OPERACION, null));
		session.setEstatus(StatusSessionEnum.toRequestType(BasicFunctions.getString(result, FIELD_ESTATUS, null)));
		Timestamp time = BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null);
		if(time != null)
		session.setFchRegistro(new Date(time.getTime()));
		session.setParamsDatos(BasicFunctions.getString(result, FIELD_PARAMS_DATOS, null));
		
		return session;
	}
}
