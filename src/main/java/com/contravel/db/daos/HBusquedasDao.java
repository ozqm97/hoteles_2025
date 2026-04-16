package com.contravel.db.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
	
public class HBusquedasDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( HBusquedasDao.class );

	private static HBusquedasDao SINGLETON_INSTANCE = null;
	
	private static final String NAME_TABLE = "HOTELES_BUSQUEDAS";
	private static final String FIELD_ID = "ID";
	private static final String FIELD_CVE_HOTEL = "CVE_HOTEL";
	private static final String FIELD_NOMBRE = "NOMBRE";
	private static final String FIELD_DIRECCION = "DIRECCION";
	private static final String FIELD_PLATAFORMA = "PLATAFORMA";
	private static final String FIELD_CIUDAD = "CIUDAD";
	
	private JdbcDaoSupportExt m_dao;
	private Map<String, HConCiudadesVo> m_ciudades;
	
	private HBusquedasDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public void refresh() throws DBDataAccessException {
//		m_ciudades = null;
//		List<HConCiudadesVo> paises = searchAll();
//		Map<String, HConCiudadesVo> mapCiudades = new HashMap<String, HConCiudadesVo>();
//		for (HConCiudadesVo vo : paises) {
//			mapCiudades.put(vo.toString(), vo);
//		}
//		m_ciudades = mapCiudades;
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HBusquedasDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HBusquedasDao)SpringApplicationContext.getBean("instanceHBusquedaDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<HConCiudadesVo> searchAll() throws DBDataAccessException {
		HBusquedasDao dao = getInstance();
		String query = String.format("SELECT %s,%s,%s FROM %s",
				FIELD_NOMBRE, FIELD_DIRECCION, FIELD_CVE_HOTEL, NAME_TABLE);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConCiudadesVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static boolean deleteCityByCountry(String idCountry) {
		String deleteCommand = " DELETE FROM " + NAME_TABLE+" WHERE "+FIELD_CVE_HOTEL +"= '"+idCountry+"'";
		int response = 0;
		logger.debug(deleteCommand);
		HBusquedasDao dao = getInstance();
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
	
	public static boolean insertRecord(final String cveHotel, final String ciudad, final String nombre, final String direccion, final String plataforma){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?) ", 
				NAME_TABLE,FIELD_CVE_HOTEL, FIELD_CIUDAD, FIELD_NOMBRE, FIELD_DIRECCION, FIELD_PLATAFORMA);
		
		//logger.debug("INSERT INTO "+NAME_TABLE+" for "+"Pais:"+cvePais+" Ciudad:"+cveCiudad+" Descripcion:"+descripcion);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, cveHotel);
				statement.setString(i++, ciudad);
				statement.setString(i++, nombre); //revisar que no tenga acentos BasicFunctions.removeTildes
				statement.setString(i++, direccion);//revisar que no tenga acentos BasicFunctions.removeTildes
				statement.setString(i++, plataforma);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Exception exception) {
			logger.error("Exception al escribir: "+exception.getMessage());
			return false;
		}
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HBusquedasVo busqueda = new HBusquedasVo();
		busqueda.setId(BasicFunctions.getInt(result, FIELD_ID, null));
		busqueda.setNombre(BasicFunctions.getString(result, FIELD_NOMBRE, null));
		busqueda.setCveHotel(BasicFunctions.getString(result, FIELD_CVE_HOTEL, null));
		busqueda.setCiudad(BasicFunctions.getString(result, FIELD_CIUDAD, null));
		busqueda.setDireccion(BasicFunctions.getString(result, FIELD_DIRECCION, null));
		busqueda.setPlataforma(BasicFunctions.getString(result, FIELD_PLATAFORMA, null));
		return busqueda;
	}
}
