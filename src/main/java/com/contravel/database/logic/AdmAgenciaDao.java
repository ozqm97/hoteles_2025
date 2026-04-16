package com.contravel.database.logic;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class AdmAgenciaDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( AdmAgenciaDao.class );

	private static AdmAgenciaDao SINGLETON_INSTANCE = null;

	private static final String NAME_TABLE = "adm_agencia_roles";
	private static final String FIELD_ID = "ROLE_ID";
	private static final String FIELD_NUM_AGENCIA = "NUM_AGENCIA";
	private static final String FIELD_CVE_ROLE = "CVE_ROLE";
	
	private JdbcDaoSupportExt m_dao;
	
	private AdmAgenciaDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static AdmAgenciaDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (AdmAgenciaDao)SpringApplicationContext.getBean("instanceAdmAgenciaDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static List<AdmAgenciaVo> searchByCve(final String cve) throws DBDataAccessException {
		AdmAgenciaDao dao = getInstance();
		String query = String.format("SELECT * FROM %s where %s='%s'",
				NAME_TABLE,FIELD_NUM_AGENCIA,cve);
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return (List<AdmAgenciaVo>)vResult;
			}
			
		}
		catch (Exception exception) {
			logger.error("Error Login",exception);
		}
		return null;
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		AdmAgenciaVo usuarios = new AdmAgenciaVo();
		usuarios.setAgenciaId(BasicFunctions.getInt(result, FIELD_ID, 0));
		usuarios.setCveAgencia(BasicFunctions.getString(result, FIELD_NUM_AGENCIA, null));
		usuarios.setCveRole(BasicFunctions.getString(result, FIELD_CVE_ROLE, null));
		
		return usuarios;
	}
}
