package com.contravel.database.firmas;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class FirmasEstadoDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( FirmasEstadoDao.class );

	private static FirmasEstadoDao SINGLETON_INSTANCE = null;
	
	private static final String NAME_TABLE = "dcon_cat_estado";
	private static final String FIELD_ID_ESTADO= "ESTADO_ID";
	private static final String FIELD_CVE_PAIS = "CVE_PAIS";
	private static final String FIELD_CVE_ESTADO = "CVE_ESTADO";
	private static final String FIELD_NOMBRE = "NOMBRE";

	private JdbcDaoSupportExt m_dao;
	
	private FirmasEstadoDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static FirmasEstadoDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (FirmasEstadoDao)SpringApplicationContext.getBean("firmasEstadoDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static List<FirmasEstadoVo> searchAll() throws DBDataAccessException {
		FirmasEstadoDao dao = getInstance();
		String query = "SELECT * FROM "+NAME_TABLE+" e "
				+ " INNER JOIN  dcon_cat_pais p ON e."+FIELD_CVE_PAIS+"="+"p."+FIELD_CVE_PAIS;
		
		try {
			
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<FirmasEstadoVo>)vResult;
			
		}catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}

	@SuppressWarnings("unchecked")
	public static List<FirmasEstadoVo> searchAll(String pais) throws DBDataAccessException {
		FirmasEstadoDao dao = getInstance();
		String query = "SELECT * FROM "+NAME_TABLE+" WHERE "+FIELD_CVE_PAIS+"='"+pais+"'";
		try {
			
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<FirmasEstadoVo>)vResult;
		
		}catch (DataAccessException exception) {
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
		FirmasEstadoDao dao = getInstance();
		synchronized(dao){
			try {
				response = dao.getJdbcDao().doUpdate(deleteCommand, false);
				logger.info("Deleted " + response + " rows from "+NAME_TABLE+" by cleaning thread");
			} catch (Throwable e) {
				logger.error(e);
				throw new RuntimeException(" Intentando borrar Estado", e);
			}
			return response > 0;
		}
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		FirmasEstadoVo paises = new FirmasEstadoVo();
		
		paises.setIdEstado(BasicFunctions.getInt(result, FIELD_ID_ESTADO, null));
		paises.setCvePais(BasicFunctions.getString(result, FIELD_CVE_PAIS, null));
		paises.setCveEstado(BasicFunctions.getString(result, FIELD_CVE_ESTADO, null));
		paises.setNombre(BasicFunctions.getString(result, FIELD_NOMBRE, null));
		
		return paises;
	}
}
