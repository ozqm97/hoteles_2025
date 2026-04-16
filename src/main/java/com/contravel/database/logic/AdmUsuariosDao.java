package com.contravel.database.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class AdmUsuariosDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( AdmUsuariosDao.class );

	private static AdmUsuariosDao SINGLETON_INSTANCE = null;
	
	private static final String NAME_TABLE = "adm_users";
	private static final String FIELD_CVE_USUARIO = "CVE_USUARIO";
	private static final String FIELD_NUM_CLIENTE = "NUM_CLIENTE";
	private static final String FIELD_NOM_AGENCIA = "NOM_AGENCIA";
	private static final String FIELD_NOM_USUARIO = "NOM_USUARIO";
	private static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	
	private static final String FIELD_CVE_ROLE = "CVE_ROLE";
	
	private static final String NAME_TABLE_ROLES = "adm_roles";
	private static final String NAME_TABLE_USER_ROLES = "adm_user_roles";
	
	private static final String FIELD_CVE_PERMISO = "CVE_PERMISO";
	
	private static final String FIELD_VISTO_INF_IMPORTANTE = "VISTO_INF_IMPORTANTE";
	
	private JdbcDaoSupportExt m_dao;
	
	private AdmUsuariosDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static AdmUsuariosDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (AdmUsuariosDao)SpringApplicationContext.getBean("instanceAdmUsuariosDao");
		}
		return SINGLETON_INSTANCE;
	}

//	@SuppressWarnings("unchecked")
//	public static List<HConUsuariosVo> searchAll() throws DBDataAccessException {
//		HConUsuariosDao dao = getInstance();
//		String query = String.format("SELECT %s,%s,%s,%s,%s FROM %s",
//				FIELD_CVE_USUARIO,FIELD_NUM_CLIENTE, FIELD_CODIGO_AGENCIA, FIELD_NOM_USUARIO,
//				FIELD_PASSWORD, NAME_TABLE);
//		try {
//			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
//			return (List<HConUsuariosVo>)vResult;
//		}
//		catch (DataAccessException exception) {
//			throw new DBDataAccessException(exception, query);
//		}
//	}
	
	@SuppressWarnings("unchecked")
	public static List<AdmUsuariosVo> searchByUserName(final String userName) throws DBDataAccessException {
		AdmUsuariosDao dao = getInstance();
		String query = String.format("SELECT u.*, r.%s FROM %s u" +
				" INNER JOIN " +NAME_TABLE_USER_ROLES+" r ON u."+FIELD_CVE_USUARIO+" = r."+FIELD_CVE_USUARIO+
				" where r.%s='%s'",
				FIELD_CVE_ROLE, NAME_TABLE,FIELD_CVE_USUARIO,userName);
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return (List<AdmUsuariosVo>)vResult;
			}
			
		}
		catch (Exception exception) {
			logger.error("Error Login",exception);
		}
		return null;
	}
	
	public static boolean insertUserRole(final AdmUsuariosVo usuario){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s) VALUES (?, ?) ", 
				NAME_TABLE, FIELD_CVE_USUARIO,FIELD_CVE_ROLE);
		logger.debug("INSERT INTO "+NAME_TABLE+" for "  + updateCommand);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, usuario.getCveUsuario());
				statement.setString(i++, usuario.getCveRole());
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en roles: "+exception,exception);
			return false;
		}
	}
	
	public static boolean insertUser(final AdmUsuariosVo usuario){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s) VALUES (?, ?, ?, ?) ", 
				NAME_TABLE, FIELD_CVE_USUARIO,FIELD_NUM_CLIENTE, FIELD_NOM_AGENCIA, FIELD_NOM_USUARIO);
		logger.debug("INSERT INTO "+NAME_TABLE+" for "  + updateCommand);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, usuario.getCveUsuario());
				statement.setString(i++, usuario.getCveAgencia());
				statement.setString(i++, usuario.getNomAgencia());
				statement.setString(i++, usuario.getNomUsuario());
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en usuarios: "+exception,exception);
			return false;
		}
	}
	
	public static boolean insertRoleUser(final AdmUsuariosVo usuario){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s) VALUES (?, ?) ", 
				NAME_TABLE_USER_ROLES, FIELD_CVE_USUARIO,FIELD_CVE_ROLE);
		logger.debug("INSERT INTO "+NAME_TABLE+" for "  + updateCommand);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, usuario.getCveUsuario());
				statement.setString(i++, usuario.getCveRole());
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en usuarios_roles: "+exception,exception);
			return false;
		}
	}
	
//	public static boolean updateInfImportante(final String cveUsuario, final int value) {
//		HConUsuariosDao dao = getInstance();
//		final String updateCommand = 
//			String.format("UPDATE %s SET %s = %d WHERE %s = %d", 
//					NAME_TABLE, FIELD_VISTO_INF_IMPORTANTE , value, FIELD_CVE_USUARIO, cveUsuario ) ;
//		try {
//			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
//				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
//					PreparedStatement m_dbStatement = null;
//					m_dbStatement = conn.prepareStatement(updateCommand); 
//					return m_dbStatement;
//				}
//			}, true);
//			return (rowsAffected > 0);
//		}
//		catch (Exception exception) {
//			exception.printStackTrace();
//		}
//		return false;
//	}
	
	public static boolean updatePlusInfImportante(final String cveUsuario, final int value) {
		
		final String updateCommand = 
			String.format("UPDATE %s SET %s = %s+%d WHERE %s = '%s'", 
					NAME_TABLE, FIELD_VISTO_INF_IMPORTANTE, FIELD_VISTO_INF_IMPORTANTE, value, FIELD_CVE_USUARIO, cveUsuario ) ;
		try {
			int rowsAffected = getInstance().getJdbcDao().doUpdate(new PreparedStatementCreator(){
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
		AdmUsuariosVo usuarios = new AdmUsuariosVo();
		usuarios.setCveUsuario(BasicFunctions.getString(result, FIELD_CVE_USUARIO, null));
		usuarios.setCveAgencia(BasicFunctions.getString(result, FIELD_NUM_CLIENTE, null));
		usuarios.setNomUsuario(BasicFunctions.getString(result, FIELD_NOM_USUARIO, null));
		usuarios.setCveRole(BasicFunctions.getString(result, FIELD_CVE_ROLE, null));
		usuarios.setVistoInfImportante(BasicFunctions.getInt(result, FIELD_VISTO_INF_IMPORTANTE, 0));
		
		return usuarios;
	}
}
