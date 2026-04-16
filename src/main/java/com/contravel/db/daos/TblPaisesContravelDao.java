package com.contravel.db.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class TblPaisesContravelDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( TblPaisesContravelDao.class );

	private static TblPaisesContravelDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_PAIS = "TBL_CAT_PAIS";
	private static final String FIELD_CAT_PAIS_ID = "CAT_PAIS_ID";
	private static final String FIELD_DESCRIPTION = "DESCRIP";
	private static final String FIELD_CVE = "CVE";
	private static final String FIELD_FCH_CARGA = "FECHA_CARGA";

	private JdbcDaoSupportExt m_dao;
	
	private TblPaisesContravelDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static TblPaisesContravelDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (TblPaisesContravelDao)SpringApplicationContext.getBean("instancePaisesContravelDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<TblPaisesContravelVo> searchAll() throws DBDataAccessException {
		TblPaisesContravelDao dao = getInstance();
		String query = String.format("SELECT * FROM %s",TABLE_PAIS);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<TblPaisesContravelVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static boolean insertRecord(final String cvePais, final String descripcion, final Date fechaCarga){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s) VALUES (?, ?, ?) ", 
				TABLE_PAIS, FIELD_CVE, FIELD_DESCRIPTION ,FIELD_FCH_CARGA);
		logger.debug("INSERT INTO "+TABLE_PAIS+" for "  + updateCommand);
		TblPaisesContravelDao dao = getInstance();
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, cvePais);
					statement.setString(i++, BasicFunctions.removeTildes(descripcion));
					statement.setTimestamp(i++, new Timestamp(fechaCarga.getTime()));
					statement.setString(i++, cvePais);
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en paises: "+exception,exception);
			return false;
		}
	}
	
//	public static boolean deleteAll() {
//		String deleteCommand = " DELETE FROM " + NAME_TABLE;
//		int response = 0;
//		logger.debug(deleteCommand);
//		HTSPaisesDao dao = getInstance();
//		synchronized(dao){
//			try {
//				response = dao.getJdbcDao().doUpdate(deleteCommand, false);
//				logger.info("Deleted " + response + " rows from "+NAME_TABLE+" by cleaning thread");
//			} catch (Throwable e) {
//				logger.error(e);
//				throw new RuntimeException(" Intentando borrar Paises", e);
//			}
//			return response > 0;
//		}
//	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		TblPaisesContravelVo paises = new TblPaisesContravelVo();
		Integer id = BasicFunctions.getInt(result, FIELD_CAT_PAIS_ID, null);
		String description = BasicFunctions.getString(result, FIELD_DESCRIPTION, null);
		
		paises.setPaisId(id);
		paises.setDescripcion(description);
		
		paises.setCve( BasicFunctions.getString(result, FIELD_CVE, null));
		paises.setFechaCarga( BasicFunctions.getTimestamp(result, FIELD_FCH_CARGA, null));	
		
		return paises;
	}
}
