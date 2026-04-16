package com.contravel.db.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class HConCiudadesDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( HConCiudadesDao.class );

	private static HConCiudadesDao SINGLETON_INSTANCE = null;
	
	private static final String NAME_TABLE = "HCON_CIUDADES";
	private static final String FIELD_CVE_PAIS = "CVE_PAIS";
	private static final String FIELD_CVE_CIUDAD = "CVE_CIUDAD";
	private static final String FIELD_DESCRIPTION = "DESC_CIUDAD";

	private JdbcDaoSupportExt m_dao;
	private Map<String, HConCiudadesVo> m_ciudades;
	
	private HConCiudadesDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public void refresh() throws DBDataAccessException {
		m_ciudades = null;
		List<HConCiudadesVo> paises = searchAll();
		Map<String, HConCiudadesVo> mapCiudades = new HashMap<String, HConCiudadesVo>();
		for (HConCiudadesVo vo : paises) {
			mapCiudades.put(vo.toString(), vo);
		}
		m_ciudades = mapCiudades;
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HConCiudadesDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HConCiudadesDao)SpringApplicationContext.getBean("instanceHconCiudadesDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<HConCiudadesVo> searchAll() throws DBDataAccessException {
		HConCiudadesDao dao = getInstance();
		String query = String.format("SELECT %s,%s,%s FROM %s",
				FIELD_CVE_CIUDAD, FIELD_DESCRIPTION, FIELD_CVE_PAIS, NAME_TABLE);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConCiudadesVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static boolean deleteCityByCountry(String idCountry) {
		String deleteCommand = " DELETE FROM " + NAME_TABLE+" WHERE "+FIELD_CVE_PAIS +"= '"+idCountry+"'";
		int response = 0;
		logger.debug(deleteCommand);
		HConCiudadesDao dao = getInstance();
		synchronized(dao){
			try {
				response = dao.getJdbcDao().doUpdate(deleteCommand, false);
				logger.info("Deleted " + response + " rows from "+NAME_TABLE+" by cleaning thread");
			} catch (Throwable e) {
				logger.error(e);
				throw new RuntimeException(" Intentando borrar Ciudades", e);
			}
			return response > 0;
		}
	}
	
	public static boolean insertRecord(final String cveCiudad, final String cvePais, final String descripcion){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s) VALUES (?, ?, ?) ", 
				NAME_TABLE,FIELD_CVE_CIUDAD, FIELD_CVE_PAIS, FIELD_DESCRIPTION);
		logger.debug("INSERT INTO "+NAME_TABLE+" for "+"Pais:"+cvePais+" Ciudad:"+cveCiudad+" Descripcion:"+descripcion);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, cveCiudad);
				statement.setString(i++, cvePais);
				statement.setString(i++, BasicFunctions.removeTildes(descripcion));
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Exception exception) {
			logger.error("Exception al escribir en ciudades: "+exception.getMessage());
			return false;
		}
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HConCiudadesVo ciudades = new HConCiudadesVo();
		ciudades.setCveCiudad(BasicFunctions.getString(result, FIELD_CVE_CIUDAD, null));
		ciudades.setCvePais(BasicFunctions.getString(result, FIELD_CVE_PAIS, null));
		ciudades.setDescripcion(BasicFunctions.getString(result, FIELD_DESCRIPTION, null));
		return ciudades;
	}
}
