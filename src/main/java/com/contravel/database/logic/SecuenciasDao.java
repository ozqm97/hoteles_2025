package com.contravel.database.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.PreparedStatementCreator;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class SecuenciasDao {

	public static final Logger logger = Logger.getLogger(SecuenciasDao.class);
	private static SecuenciasDao SINGLETON_INSTANCE = null;
	private final static String NAME_TABLE = "cata_sequences";
	
	private final static String FIELD_NAME = "NAME";
	private final static String FIELD_VALUE = "VALUE";

	private JdbcDaoSupportExt m_dao;

	private SecuenciasDao(JdbcDaoSupportExt dao) {
		m_dao = dao;
	}

	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}
	
	public synchronized static long getNextValueSequence(final String secuence) throws DBDataAccessException {
		String query = "SELECT "+ FIELD_VALUE +" FROM "+NAME_TABLE+" WHERE "+FIELD_NAME +" = '"+secuence+"'";
		logger.debug("SolicitudesCambioTPDao.getNewTicket > " + query);
		try {
			JdbcDaoSupportExt dao = getInstance().getJdbcDao();
			Long ticket = (Long)dao.doQuery(query,
					new ResultSetExtractor() {
						public Object extractData(ResultSet set) throws SQLException, DataAccessException {
							if (set == null || !set.next()) {
								throw new SQLException("SEQUENCE " + secuence+" not found");
							}
							return new Long(set.getLong(1));
						}
					}, false);
			
			final String updateCommand = String.format("UPDATE %s SET %s = %d WHERE %s = '%s'", 
					NAME_TABLE, FIELD_VALUE ,ticket+1,  FIELD_NAME, secuence );
			
			int rowsAffected = dao.doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug(updateCommand);
					m_dbStatement = conn.prepareStatement(updateCommand); 
					return m_dbStatement;
				}
			}, true);
			if (rowsAffected > 0)
				return ticket.longValue();
			else
				return -1;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public synchronized static boolean addValueSequence(final String secuence, final int plusValue) throws DBDataAccessException {
		//String query = "SELECT "+ FIELD_VALUE +" FROM "+NAME_TABLE+" WHERE "+FIELD_NAME +" = '"+secuence+"'";
		logger.debug("SolicitudesCambioTPDao.addValueSequence > " + plusValue);
		try {
			JdbcDaoSupportExt dao = getInstance().getJdbcDao();
			
			final String updateCommand = String.format("UPDATE %s SET %s = %s + %d WHERE %s = '%s'", 
					NAME_TABLE, FIELD_VALUE, FIELD_VALUE , plusValue,  FIELD_NAME, secuence );
			
			int rowsAffected = dao.doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug(updateCommand);
					m_dbStatement = conn.prepareStatement(updateCommand); 
					return m_dbStatement;
				}
			}, true);
			if (rowsAffected > 0)
				return true;
			else
				return false;
		}
		catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public static SecuenciasDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (SecuenciasDao) SpringApplicationContext.getBean("secuenciasDao");
		}
		return SINGLETON_INSTANCE;
	}

}
