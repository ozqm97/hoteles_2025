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
	
public class AdmPermisosDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( AdmPermisosDao.class );

	private static AdmPermisosDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "adm_roles_permisos";
	private static final String FIELD_PERMISO_ID = "PERMISO_ID";
	public static final String FIELD_CVE_PERMISO = "CVE_PERMISO";
	public static final String FIELD_CVE_ROLE = "CVE_ROLE";
	
	private static final String TABLE_NAME_PERMISOS = "adm_permisos";
	
	private JdbcDaoSupportExt m_dao;
	
	private AdmPermisosDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static AdmPermisosDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (AdmPermisosDao)SpringApplicationContext.getBean("permisosDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static List<AdmPermisosVo> searchByCve(String clave) {
		AdmPermisosDao dao = getInstance();
		String query = String.format("SELECT * FROM %s WHERE %s='%s'",TABLE_NAME, FIELD_CVE_PERMISO, clave);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return (List<AdmPermisosVo>)vResult;
			}else{
				return null;
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();
			return null;
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<AdmPermisosVo> searchAllPermisos() {
		AdmPermisosDao dao = getInstance();
		String query = String.format("SELECT * FROM %s",TABLE_NAME);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return (List<AdmPermisosVo>)vResult;
			}else{
				return null;
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();
			return null;
		}
	}
	
	public static boolean insertRecord(final AdmPermisosVo agencia){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s) VALUES (?, ?) ", 
				TABLE_NAME, FIELD_CVE_PERMISO, FIELD_CVE_ROLE);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + updateCommand);
		AdmPermisosDao dao = getInstance();
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, agencia.getCvePermiso());
					statement.setString(i++, agencia.getCveRole());
					
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en DconAgenciaDao: "+exception,exception);
			return false;
		}
	}
	
	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		AdmPermisosVo firmas = new AdmPermisosVo();
		
		firmas.setPermisoId( BasicFunctions.getInt(result, FIELD_PERMISO_ID, null));
		firmas.setCvePermiso( BasicFunctions.getString(result, FIELD_CVE_PERMISO, null));
		firmas.setCveRole( BasicFunctions.getString(result, FIELD_CVE_ROLE, null));
		
		return firmas;
	}
}
