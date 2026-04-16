package com.contravel.db.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class NationalityDao implements RowMapper {
	
	private static NationalityDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_nacionalidad_pais";
	
	
	private JdbcDaoSupportExt m_dao;
	
	private NationalityDao(JdbcDaoSupportExt dao) throws DBDataAccessException{
		m_dao = dao;
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static NationalityDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (NationalityDao)SpringApplicationContext.getBean("instanceNationalityDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static List<NationalityVo> getNationalities() throws DBDataAccessException{
		NationalityDao dao = getInstance();
		String query = "SELECT * FROM "+TABLE_NAME;
		try {
			List<?> result = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<NationalityVo>)result;
		} catch (DataAccessException e) {
			throw new DBDataAccessException(e, query);
		}
	}
	
	public static NationalityVo searchByCode(String code){
		NationalityDao dao = getInstance();
		String query = "SELECT * FROM "+TABLE_NAME+" WHERE CVE='"+code+"'";
		try {
			List<?> result = dao.getJdbcDao().doQuery(query, dao, false);
			if(result!=null){
				return (NationalityVo)result.get(0);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static boolean updateCount(final String cve, final int count) throws DBDataAccessException {
		NationalityDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = %s WHERE %s = '%s'", 
					TABLE_NAME, "count" , count, "cve",cve) ;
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
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, updateCommand);
		}
	}
	
	@Override
	public Object mapRow(ResultSet result, int arg1) throws SQLException {
		// TODO Auto-generated method stub
		
		NationalityVo paises = new NationalityVo();
		paises.setCVE(BasicFunctions.getString(result, "CVE", null));
		paises.setDESCRIPCION(BasicFunctions.getString(result, "DESCRIPCION", null));
		paises.setCVE_RS(BasicFunctions.getString(result, "CVE_RS", null));
		paises.setCVE_HB(BasicFunctions.getString(result, "CVE_HB", null));
		paises.setCVE_TT(BasicFunctions.getString(result, "CVE_TT", null));
		paises.setCVE_HD(BasicFunctions.getString(result, "CVE_HD", null));
		paises.setCount(BasicFunctions.getInt(result, "count", null));
		
		return paises;
	}

	
}
