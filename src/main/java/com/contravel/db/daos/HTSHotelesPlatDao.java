package com.contravel.db.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class HTSHotelesPlatDao implements RowMapper {

	public static final Logger logger = Logger.getLogger( HTSHotelesPlatDao.class );
	
	private static HTSHotelesPlatDao SINGLETON_INSTANCE = null;
	
	private static final String NAME_TABLE = "HTS_HOTELES_PLAT";
	private static final String FIELD_CVE_HOTEL = "CVE_HOTEL";
	private static final String FIELD_CVE_PLAT = "CVE_PLAT";
	private static final String FIELD_NOMBRE = "NOMBRE";
	private static final String FIELD_DESCRIPCION = "DESCRIPCION";
	private static final String FIELD_DIRECCION = "DIRECCION";
	private static final String FIELD_CVE_CATEGORIA = "CVE_CATEGORIA";
	private static final String FIELD_NOM_CATEGORIA = "NOM_CATEGORIA";
	private static final String FIELD_CVE_CIUDAD = "CVE_CIUDAD";
	private static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	
	private static final String FIELD_CVE_PAIS = "CVE_PAIS";
	private static final String FIELD_URL_IMAGEN = "URL_IMAGEN";
	private static final String FIELD_LATITUD = "LATITUD";
	private static final String FIELD_LONGITUD = "LONGITUD";
	

	private JdbcDaoSupportExt m_dao;
	private Map<String, HTSHotelesPlatVo> m_estados;
	
	private HTSHotelesPlatDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public void refresh() throws DBDataAccessException {
		m_estados = null;
		List<HTSHotelesPlatVo> paises = searchAll();
		Map<String, HTSHotelesPlatVo> mapEstados = new HashMap<String, HTSHotelesPlatVo>();
		for (HTSHotelesPlatVo vo : paises) {
			mapEstados.put(vo.toString(), vo);
		}
		m_estados = mapEstados;
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HTSHotelesPlatDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HTSHotelesPlatDao)SpringApplicationContext.getBean("instanceHTSHotelesDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<HTSHotelesPlatVo> searchAll() throws DBDataAccessException {
		HTSHotelesPlatDao dao = HTSHotelesPlatDao.getInstance();
		String query = String.format("SELECT %s,%s,%s,%s,%s,%s,%s FROM %s",
				FIELD_CVE_HOTEL, FIELD_CVE_CIUDAD, FIELD_CVE_PAIS,FIELD_CVE_CATEGORIA,
				FIELD_NOM_CATEGORIA, FIELD_URL_IMAGEN, FIELD_DESCRIPCION, NAME_TABLE);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HTSHotelesPlatVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<HTSHotelesPlatVo> searchAllByDest(String cveDest,int cvePlat){
		HTSHotelesPlatDao dao = HTSHotelesPlatDao.getInstance();
		String query = String.format("SELECT * FROM %s WHERE %s = %d and %s = '%s'",
				NAME_TABLE, FIELD_CVE_PLAT, cvePlat, FIELD_CVE_CIUDAD, cveDest);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null){
				return (List<HTSHotelesPlatVo>)vResult;
			}
		}
		catch (Exception exception) {
			logger.debug("Error al consultar hoteles", exception);
		}
		return null;
	}
	
	
	@SuppressWarnings("unchecked")
	public static List<HTSHotelesPlatVo> searchAllByDestList(int cvePlat, Set<String> listDest){
		HTSHotelesPlatDao dao = HTSHotelesPlatDao.getInstance();
		
		String destinos = BasicFunctions.concat(listDest.toArray(), "','");
		
		String query = String.format("SELECT * FROM %s WHERE %s = %d and %s in ('%s')",
				NAME_TABLE, FIELD_CVE_PLAT, cvePlat, FIELD_CVE_CIUDAD, destinos);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null){
				return (List<HTSHotelesPlatVo>)vResult;
			}
		}
		catch (Exception exception) {
			logger.debug("Error al consultar hoteles", exception);
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static HTSHotelesPlatVo getByCveHotelPlat(String cveHotel, int cvePlat) {
		HTSHotelesPlatDao dao = HTSHotelesPlatDao.getInstance();
		String query = String.format("SELECT * FROM %s WHERE %s = '"+cveHotel+"' AND "+FIELD_CVE_PLAT+"="+cvePlat,
				NAME_TABLE, FIELD_CVE_HOTEL, FIELD_CVE_PLAT);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null && !vResult.isEmpty()){
				return ((List<HTSHotelesPlatVo>)vResult).get(0);
			}else{
				return null;
			}
		}
		catch (DataAccessException exception) {
			logger.debug("No se pudo leer el hotel ",exception);
		} catch (DBDataAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
//	@SuppressWarnings("unchecked")
//	public static List<HTSHotelesPlatVo> getByCveHotelPlat(String cveHotel, String cvePlat) throws DBDataAccessException {
//		HTSHotelesPlatDao dao = HTSHotelesPlatDao.getInstance();
//		String query = String.format("SELECT %s,%s,%s,%s,%s,%s,%s FROM %s WHERE %s = '"+cvePais+"' AND "+FIELD_CVE_CIUDAD+"='"+cveCiudad+"'",
//				FIELD_CVE_HOTEL, FIELD_CVE_CIUDAD, FIELD_CVE_PAIS,FIELD_CVE_CATEGORIA,
//				FIELD_NOM_CATEGORIA, FIELD_URL_IMAGEN, FIELD_DESCRIPCION, NAME_TABLE, FIELD_CVE_PAIS);
//		try {
//			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
//			return (List<HTSHotelesPlatVo>)vResult;
//		}
//		catch (DataAccessException exception) {
//			throw new DBDataAccessException(exception, query);
//		}
//	}
	

	public static boolean insertRecord(final String cveHotel, final int cvePlat, final String nombre,  final String descripcion, final String direccion,
			final String cveCategoria, final String nomCategoria, final String cveCiudad, final String urlImagen, final String latitud, final String longitud){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, ?, ?, ?) ", 
				NAME_TABLE, FIELD_CVE_HOTEL, FIELD_CVE_PLAT, FIELD_NOMBRE, FIELD_DESCRIPCION, FIELD_DIRECCION, FIELD_CVE_CATEGORIA,
				FIELD_NOM_CATEGORIA, FIELD_CVE_CIUDAD, FIELD_FCH_REGISTRO, FIELD_URL_IMAGEN, FIELD_LATITUD, FIELD_LONGITUD);
		
		logger.debug("INSERT INTO "+NAME_TABLE+" for "  +"cveHotel="+ cveHotel+" cveCiudad="+cveCiudad+" cveCategoria="+cveCategoria+" nomCategoria="+nomCategoria+" descripcion="+descripcion);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, cveHotel);
				statement.setInt(i++, cvePlat);
				statement.setString(i++, nombre);
				statement.setString(i++, descripcion);
				statement.setString(i++, direccion);
				statement.setString(i++, cveCategoria);
				statement.setString(i++, nomCategoria);
				statement.setString(i++, cveCiudad);
				statement.setString(i++, urlImagen);
				statement.setString(i++, latitud);
				statement.setString(i++, longitud);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en paises: "+exception.getMessage());
			return false;
		}
	}
	
	public static boolean insertMultiple(List<HTSHotelesPlatVo> hoteles){
		
		String values = getNValues(hoteles.size());
		
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES "+values, 
				NAME_TABLE, FIELD_CVE_HOTEL, FIELD_CVE_PLAT, FIELD_NOMBRE, FIELD_DESCRIPCION, FIELD_DIRECCION, FIELD_CVE_CATEGORIA,
				FIELD_NOM_CATEGORIA, FIELD_CVE_CIUDAD, FIELD_FCH_REGISTRO, FIELD_URL_IMAGEN, FIELD_LATITUD, FIELD_LONGITUD);
		
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					for (HTSHotelesPlatVo hotel: hoteles) {
						statement.setString(i++, hotel.getCveHotel());
						statement.setInt(i++, hotel.getPlataforma().toInt());
						statement.setString(i++, hotel.getNombre());
						statement.setString(i++, hotel.getDescripcion());
						statement.setString(i++, hotel.getDireccion());
						statement.setString(i++, hotel.getCveCategoria());
						statement.setString(i++, hotel.getNomCategoria());
						statement.setString(i++, hotel.getCveCiudad());
						statement.setString(i++, hotel.getUrlImagen());
						statement.setString(i++, hotel.getLatitud()!=null?hotel.getLatitud()+"":null);
						statement.setString(i++, hotel.getLongitud()!=null?hotel.getLongitud()+"":null);
					}
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en paises: "+exception.getMessage());
			return false;
		}
		
	}
	
	private static String getNValues(Integer nvalues) {
		String res = "";
		for (int i = 1; i < nvalues; i++) {
			res += "(?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, ?, ?, ?),";
		}

		res += "(?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, ?, ?, ?)";

		return res;
	}
	public static int cleanTable() throws DBDataAccessException {
		final String sqlDelete = "DELETE FROM  "+NAME_TABLE;
		try {
			HTSHotelesPlatDao dao = getInstance();
			synchronized (dao){
				int rowsAffected =dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
					public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
						PreparedStatement m_dbStatement = null;
						logger.debug("Borrando tabla hoteles");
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
	
//	public static boolean cleanTable(final String cveHotel,final String cveCiudad, final String cvePais, final String cveCategoria,
//			final String nomCategoria, final String urlImagen, final String descripcion) throws DBDataAccessException {
//		final String updateCommand = (statusPrevious == null) ?
//				String.format("UPDATE %s SET %s = %s WHERE %s = %d", 
//						NAME_TABLE, FIELD_CVE_ESTADO_SOLICITUD , status.toInt(), FIELD_CVE_EJECUCION_SUSCRIPCION, cveEjecucionSuscripcion) :
//				String.format("UPDATE %s SET %s = %s WHERE %s = %d AND %s = %s", 
//						NAME_TABLE, FIELD_CVE_ESTADO_SOLICITUD , status.toInt(), FIELD_CVE_EJECUCION_SUSCRIPCION, cveEjecucionSuscripcion, FIELD_CVE_ESTADO_SOLICITUD, statusPrevious.toInt());
//		try {
//			int rowsAffected = getInstance().getJdbcDao().doUpdate(new PreparedStatementCreator(){
//				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
//					PreparedStatement m_dbStatement = null;
//					logger.debug("Updated status DSD_EJECUCION_SUSCRIPCION id "+cveEjecucionSuscripcion+" to status "+status+" ");
//					m_dbStatement = conn.prepareStatement(updateCommand); 
//					return m_dbStatement;
//				}
//			}, true);
//			return (rowsAffected > 0);
//		}
//		catch (Throwable exception) {
//			throw new DBDataAccessException(exception, updateCommand);
//		}
//	}
	

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HTSHotelesPlatVo hotel = new HTSHotelesPlatVo();
		hotel.setCveHotel(BasicFunctions.getString(result, FIELD_CVE_HOTEL, null));
		hotel.setPlataforma(HotelPlataformEnum.toEnum(BasicFunctions.getInt(result, FIELD_CVE_PLAT, null)));
		hotel.setNombre(BasicFunctions.getString(result, FIELD_NOMBRE, null));
		
		hotel.setDescripcion(BasicFunctions.getString(result, FIELD_DESCRIPCION, null));
		hotel.setDireccion(BasicFunctions.getString(result, FIELD_DIRECCION, null));

		hotel.setCveCategoria(BasicFunctions.getString(result, FIELD_CVE_CATEGORIA, null));
		hotel.setNomCategoria(BasicFunctions.getString(result, FIELD_NOM_CATEGORIA, null));
		
		hotel.setCveCiudad(BasicFunctions.getString(result, FIELD_CVE_CIUDAD, null));
		hotel.setFchRegistro(BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null));
		
		hotel.setUrlImagen(BasicFunctions.getString(result, FIELD_URL_IMAGEN, null));
		
		hotel.setLatitud(BasicFunctions.getDouble(result, FIELD_LATITUD, null));
		
		hotel.setLongitud(BasicFunctions.getDouble(result, FIELD_LONGITUD, null));
		
		
		return hotel;
	}
}
