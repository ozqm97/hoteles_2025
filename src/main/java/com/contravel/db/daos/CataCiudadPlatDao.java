package com.contravel.db.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
import com.contravel.utils.BasicFunctions;
	
public class CataCiudadPlatDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( CataCiudadPlatDao.class );

	private static CataCiudadPlatDao SINGLETON_INSTANCE = null;
	
	private static final String NAME_TABLE = "TBL_CAT_CIUDAD_PLAT";
	private static final String FIELD_CIUDAD_ID = "cat_ciudad_plat_id";
	private static final String FIELD_CVE_CIUDAD = "cve";
	private static final String FIELD_DESCRIPTION = "descrip";
	private static final String FIELD_PAIS_ID = "cat_pais_plat_id";
	private static final String FIELD_CVE_PAIS = "pais_cve";
	private static final String FIELD_REGION_CVE = "region_cve";
	private static final String FIELD_PLATAFORMA_ID = "cat_plataforma_id";

	private JdbcDaoSupportExt m_dao;
	private Map<String, HConCiudadesVo> m_ciudades;
	
	private CataCiudadPlatDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static CataCiudadPlatDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (CataCiudadPlatDao)SpringApplicationContext.getBean("instanceCataCiudadPlatDao");
		}
		return SINGLETON_INSTANCE;
	}

	
	public static boolean insertRecord(final String cveCiudad, final String descripcion,final int paisId, final String cvePais,final String cveRegion,final int plataformaId){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?) ", 
				NAME_TABLE,FIELD_CVE_CIUDAD, FIELD_DESCRIPTION, FIELD_PAIS_ID,FIELD_CVE_PAIS,FIELD_REGION_CVE,FIELD_PLATAFORMA_ID);
		logger.debug("INSERT INTO "+NAME_TABLE+" for "+"Pais:"+cvePais+" Ciudad:"+cveCiudad+" Descripcion:"+descripcion);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, cveCiudad);
				statement.setString(i++, BasicFunctions.removeTildes(descripcion));
				statement.setInt(i++, paisId);
				statement.setString(i++, cvePais);
				statement.setString(i++, cveRegion);
				statement.setInt(i++, plataformaId);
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
