package com.contravel.db.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class HconDestinosGeoDao implements RowMapper {

	public static final Logger logger = Logger.getLogger(BusquedaDestinosDao.class);
	
	private static HconDestinosGeoDao SINGLETON_INSTANCE = null;
	
	private JdbcDaoSupportExt m_dao;
	
	private static final String NAME_TABLE = "hcon_destinos_geo";
	private static final String FIELD_ID_DESTINOS_GEO = "ID_DESTINOS_GEO";
	private static final String FIELD_CAT_PAIS_ID ="CAT_PAIS_ID";
	private static final String FIELD_NOMBRE  ="NOMBRE";
	private static final String FIELD_USUARIO ="USUARIO";
	private static final String FIELD_PAIS ="PAIS";
	private static final String FIELD_ESTATUS ="ESTATUS";
	private static final String FIELD_LATITUD ="LATITUD";
	private static final String FIELD_LONGITUD ="LONGITUD";
	private static final String FIELD_FCH_REGISTRO ="FCH_REGISTRO";

	private HconDestinosGeoDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HconDestinosGeoDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HconDestinosGeoDao) SpringApplicationContext.getBean("instanceDestinoGeoDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static List<HconDestinosGeoVo> searchAllByPlataforma(String pais) throws DBDataAccessException {
		HconDestinosGeoDao dao = getInstance();
		String query = String.format("select * from hcon_destinos_geo d inner join tbl_cat_pais p on d.CAT_PAIS_ID = p.cat_pais_id where p.cve = '%s'",
				pais);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HconDestinosGeoVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static boolean insertRecord(final HconDestinosGeoVo destino){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?) ", 
				NAME_TABLE, FIELD_CAT_PAIS_ID, FIELD_NOMBRE, FIELD_USUARIO, FIELD_PAIS, FIELD_ESTATUS, FIELD_LATITUD, FIELD_LONGITUD);
		
		//logger.debug("INSERT INTO "+NAME_TABLE+" for "  +"cveHotel="+ cveHotel+" cveCiudad="+longitude+" cveCategoria="+tieneCosto+" nomCategoria="+latitude+" descripcion="+nombre);
		try {
			int rowsAffected = getInstance().getJdbcDao().doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setInt(i++, destino.getCatPaisId());
				statement.setString(i++, destino.getNombre());
				statement.setString(i++, destino.getUsuario());
				statement.setString(i++, destino.getPais());
				statement.setString(i++, destino.getEstatus());
				statement.setString(i++, destino.getLatitud()!=null?destino.getLatitud()+"":null);
				statement.setString(i++, destino.getLongitud()!=null?destino.getLongitud()+"":null);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en ServiciosHotel: "+exception.getMessage());
			exception.printStackTrace();
			return false;
		}
	}
	
	public static int delete(Integer id) throws DBDataAccessException {
		final String sqlDelete = "DELETE FROM  "+NAME_TABLE+" WHERE "+FIELD_ID_DESTINOS_GEO+"="+id;
		try {
			HconDestinosGeoDao dao = getInstance();
			synchronized (dao){
				int rowsAffected =dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
					public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
						PreparedStatement m_dbStatement = null;
						logger.debug("Borrando registro");
						m_dbStatement = conn.prepareStatement(sqlDelete); 
						return m_dbStatement;
					}
				}, true);
				return (rowsAffected);
			}
		}
		catch (Throwable exception) {
			throw new DBDataAccessException(exception, sqlDelete);
		}
	}
	
	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HconDestinosGeoVo hotel = new HconDestinosGeoVo();
		hotel.setIdDestinoGeo(BasicFunctions.getInt(result, FIELD_ID_DESTINOS_GEO, null));
		hotel.setCatPaisId(BasicFunctions.getInt(result, FIELD_CAT_PAIS_ID, null));
		hotel.setNombre(BasicFunctions.getString(result, FIELD_NOMBRE, null));
		hotel.setUsuario(BasicFunctions.getString(result, FIELD_USUARIO, null));
		
		hotel.setPais(BasicFunctions.getString(result, FIELD_PAIS, null));
		hotel.setEstatus(BasicFunctions.getString(result, FIELD_ESTATUS, null));

		hotel.setLatitud(BasicFunctions.getString(result, FIELD_LATITUD, null));
		hotel.setLongitud(BasicFunctions.getString(result, FIELD_LONGITUD, null));
		
		hotel.setFchRegistro(BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null));
		
		
		return hotel;
	}
}
