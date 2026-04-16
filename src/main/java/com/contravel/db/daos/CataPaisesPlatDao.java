package com.contravel.db.daos;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
import com.contravel.utils.BasicFunctions;
	
public class CataPaisesPlatDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( CataPaisesPlatDao.class );

	private static CataPaisesPlatDao SINGLETON_INSTANCE = null;
	
	private static final String NAME_TABLE = "TBL_CAT_PAIS_PLAT";
	private static final String FIELD_ID_PAIS= "CAT_PAIS_PLAT_ID";
	private static final String FIELD_CVE = "CVE";
	private static final String FIELD_DESCRIPTION = "DESCRIP";
	private static final String FIELD_CAT_PLATAFORMA_ID = "CAT_PLATAFORMA_ID";

	private JdbcDaoSupportExt m_dao;
	
	private CataPaisesPlatDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static CataPaisesPlatDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (CataPaisesPlatDao)SpringApplicationContext.getBean("instanceCataPaisPlatDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<CataPaisesPlatVo> searchAllByPlataforma(int plat) throws DBDataAccessException {
		CataPaisesPlatDao dao = getInstance();
		String query = String.format("SELECT %s, %s, %s, %s FROM %s WHERE %s = %d",
				FIELD_ID_PAIS, FIELD_CVE, FIELD_DESCRIPTION,FIELD_CAT_PLATAFORMA_ID, NAME_TABLE, FIELD_CAT_PLATAFORMA_ID,plat);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<CataPaisesPlatVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
//	public static boolean insertRecord(final String cvePais, final String descripcion){
//		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s) VALUES (?, ?) ", 
//				NAME_TABLE, FIELD_CVE_PAIS, FIELD_DESCRIPTION);
//		logger.debug("INSERT INTO "+NAME_TABLE+" for "  + updateCommand);
//		CataPaisesPlatDao dao = getInstance();
//		try {
//			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
//			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
//				PreparedStatement statement = conn.prepareStatement(updateCommand);
//				int i=1;
//				statement.setString(i++, cvePais);
//				statement.setString(i++, BasicFunctions.removeTildes(descripcion));
//				return statement;
//				}
//			}, true);
//			return (rowsAffected > 0);
//		}catch (Throwable exception) {
//			logger.error("Exception al escribir en paises: "+exception,exception);
//			return false;
//		}
//	}
	
	public static boolean deleteAll() {
		String deleteCommand = " DELETE FROM " + NAME_TABLE;
		int response = 0;
		logger.debug(deleteCommand);
		CataPaisesPlatDao dao = getInstance();
		synchronized(dao){
			try {
				response = dao.getJdbcDao().doUpdate(deleteCommand, false);
				logger.info("Deleted " + response + " rows from "+NAME_TABLE+" by cleaning thread");
			} catch (Throwable e) {
				logger.error(e);
				throw new RuntimeException(" Intentando borrar Paises", e);
			}
			return response > 0;
		}
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		CataPaisesPlatVo paises = new CataPaisesPlatVo();
		
		paises.setId(BasicFunctions.getInt(result, FIELD_ID_PAIS, null));
		paises.setCve(BasicFunctions.getString(result, FIELD_CVE, null));
		paises.setDescripcion(BasicFunctions.getString(result, FIELD_DESCRIPTION, null));
		paises.setIdPlataforma(BasicFunctions.getInt(result, FIELD_CAT_PLATAFORMA_ID, null));
		
		return paises;
	}
}
