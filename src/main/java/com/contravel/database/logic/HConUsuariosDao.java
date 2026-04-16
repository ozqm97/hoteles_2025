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
	
public class HConUsuariosDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( HConUsuariosDao.class );

	private static HConUsuariosDao SINGLETON_INSTANCE = null;
	
	private static final String NAME_TABLE = "hcon_usuarios_iris";
	private static final String FIELD_CVE_USUARIO = "CVE_USUARIO";
	private static final String FIELD_CVE_AGENCIA = "CVE_AGENCIA";
	private static final String FIELD_CODIGO_AGENCIA = "CODIGO_AGENCIA";
	private static final String FIELD_NOM_USUARIO = "NOM_USUARIO";
	private static final String FIELD_PASSWORD = "PASSWORD";
	private static final String FIELD_CVE_ROLE = "CVE_ROLE";
	private static final String FIELD_PERMISOS = "PERMISOS";
	private static final String FIELD_VISTO_INF_IMPORTANTE = "VISTO_INF_IMPORTANTE";

	private static final String NAME_TABLE_ROLES = "CATA_USER_ROLE";
	
	private JdbcDaoSupportExt m_dao;
	
	private HConUsuariosDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HConUsuariosDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HConUsuariosDao)SpringApplicationContext.getBean("instanceHconUsuariosDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<HConUsuariosVo> searchAll() throws DBDataAccessException {
		HConUsuariosDao dao = getInstance();
		String query = String.format("SELECT %s,%s,%s,%s,%s FROM %s",
				FIELD_CVE_USUARIO,FIELD_CVE_AGENCIA, FIELD_CODIGO_AGENCIA, FIELD_NOM_USUARIO,
				FIELD_PASSWORD, NAME_TABLE);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConUsuariosVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static HConUsuariosVo searchByUserName(final String userName) throws DBDataAccessException {
		HConUsuariosDao dao = getInstance();
		String query = String.format("SELECT * FROM %s USU" +
				" INNER JOIN " +NAME_TABLE_ROLES+" ROL ON USU."+FIELD_CVE_ROLE+" = ROL."+FIELD_CVE_ROLE+
				" where %s='%s'",
				NAME_TABLE,FIELD_CVE_USUARIO,userName);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return (HConUsuariosVo)(vResult.get(0));
			}
		}
		catch (Exception exception) {
			logger.error("Error Login",exception);
		}
		return null;
	}
	
	public static boolean insertRecord(final String cveUsuario, final String cveAgencia, final String codigoAgencia, final String nomUsuario, final String password, final String cveRole){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s,  %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?) ", 
				NAME_TABLE, FIELD_CVE_USUARIO,FIELD_CVE_AGENCIA, FIELD_CODIGO_AGENCIA, FIELD_NOM_USUARIO, FIELD_PASSWORD, FIELD_CVE_ROLE);
		logger.debug("INSERT INTO "+NAME_TABLE+" for "  + updateCommand);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, cveUsuario);
				statement.setString(i++, cveAgencia);
				statement.setString(i++, codigoAgencia);
				statement.setString(i++, nomUsuario);
				statement.setString(i++, password);
				statement.setString(i++, cveRole);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en usuarios: "+exception,exception);
			return false;
		}
	}
	
	public static boolean updateInfImportante(final String cveUsuario, final int value) {
		HConUsuariosDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = %d WHERE %s = %d", 
					NAME_TABLE, FIELD_VISTO_INF_IMPORTANTE , value, FIELD_CVE_USUARIO, cveUsuario ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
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
	
	public static boolean updatePlusInfImportante(final String cveUsuario, final int value) {
		HConUsuariosDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = %s+%d WHERE %s = '%s'", 
					NAME_TABLE, FIELD_VISTO_INF_IMPORTANTE, FIELD_VISTO_INF_IMPORTANTE, value, FIELD_CVE_USUARIO, cveUsuario ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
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

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HConUsuariosVo usuarios = new HConUsuariosVo();
		usuarios.setCveUsuario(BasicFunctions.getString(result, FIELD_CVE_USUARIO, null));
		usuarios.setCveAgencia(BasicFunctions.getString(result, FIELD_CVE_AGENCIA, null));
		usuarios.setCodigoAgencia(BasicFunctions.getString(result, FIELD_CODIGO_AGENCIA, null));
		usuarios.setNomUsuario(BasicFunctions.getString(result, FIELD_NOM_USUARIO, null));
		usuarios.setPassword(BasicFunctions.getString(result, FIELD_PASSWORD, null));
		usuarios.setCveRole(BasicFunctions.getString(result, FIELD_CVE_ROLE, null));
		usuarios.setPermisos(BasicFunctions.getInt(result, FIELD_PERMISOS, null));
		usuarios.setVistoInfImportante(BasicFunctions.getInt(result, FIELD_VISTO_INF_IMPORTANTE, 0));
		
		return usuarios;
	}
}
