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

import com.contravel.data.HotelDetailBean;
import com.contravel.exceptions.DBDataAccessException;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class TblHotelesPlatDao implements RowMapper {

	public static final Logger logger = Logger.getLogger( TblHotelesPlatDao.class );
	
	private static TblHotelesPlatDao SINGLETON_INSTANCE = null;
	
	private static final String NAME_TABLE = "TBL_HOTELES_PLAT";
	public static final String FIELD_CVE_HOTEL = "CVE_HOTEL";
	private static final String FIELD_CVE_PLAT = "CVE_PLATAFORMA";
	private static final String FIELD_ID_GRUPO_HOTEL = "ID_GRUPO_HOTEL";
	private static final String FIELD_NOMBRE = "NOMBRE";
	public static final String FIELD_DESCRIPCION = "DESCRIPCION";
	private static final String FIELD_DIRECCION = "DIRECCION";
	private static final String FIELD_CVE_CATEGORIA = "CVE_CATEGORIA";
	private static final String FIELD_NOM_CATEGORIA = "NOM_CATEGORIA";
	private static final String FIELD_CVE_DESTINO = "CVE_DESTINO";
	private static final String FIELD_CVE_PAIS = "CVE_PAIS";
	
	private static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	
	private static final String FIELD_URL_IMAGEN = "URL_IMAGEN";
	private static final String FIELD_LATITUD = "LATITUD";
	private static final String FIELD_LONGITUD = "LONGITUD";
	
	private static final String FIELD_NUM_HABITACIONES = "NUM_HABITACIONES";
	private static final String FIELD_TELEFONO = "TELEFONO";
	
	private static final String FIELD_CHECKIN_TIME = "CHECKIN_TIME";
	private static final String FIELD_CHECKOUT_TIME = "CHECKOUT_TIME";
	

	private JdbcDaoSupportExt m_dao;
	
	private TblHotelesPlatDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static TblHotelesPlatDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (TblHotelesPlatDao)SpringApplicationContext.getBean("instanceTblHotelesDao");
		}
		return SINGLETON_INSTANCE;
	}

//	@SuppressWarnings("unchecked")
//	public static List<HTSHotelesPlatVo> searchAll() throws DBDataAccessException {
//		TblHotelesPlatDao dao = TblHotelesPlatDao.getInstance();
//		String query = String.format("SELECT %s,%s,%s,%s,%s,%s,%s FROM %s",
//				FIELD_CVE_HOTEL, FIELD_CVE_DESTINO, FIELD_CVE_PAIS,FIELD_CVE_CATEGORIA,
//				FIELD_NOM_CATEGORIA, FIELD_URL_IMAGEN, FIELD_DESCRIPCION, NAME_TABLE);
//		try {
//			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
//			return (List<HTSHotelesPlatVo>)vResult;
//		}
//		catch (DataAccessException exception) {
//			throw new DBDataAccessException(exception, query);
//		}
//	}
	
	@SuppressWarnings("unchecked")
	public static List<TblHotelesPlatVo> searchAllByDest(String cveDest,int cvePlat){
		TblHotelesPlatDao dao = TblHotelesPlatDao.getInstance();
		String query = String.format("SELECT * FROM %s WHERE %s = %d and %s = '%s'",
				NAME_TABLE, FIELD_CVE_PLAT, cvePlat, FIELD_CVE_DESTINO, cveDest);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null){
				return (List<TblHotelesPlatVo>)vResult;
			}
		}
		catch (Exception exception) {
			logger.debug("Error al consultar hoteles", exception);
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static List<TblHotelesPlatVo> searchAllByPais(String cvePais,int cvePlat){
		TblHotelesPlatDao dao = TblHotelesPlatDao.getInstance();
		String query = String.format("SELECT * FROM %s WHERE %s = %d and %s = '%s'",
				NAME_TABLE, FIELD_CVE_PLAT, cvePlat, FIELD_CVE_PAIS, cvePais);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null){
				return (List<TblHotelesPlatVo>)vResult;
			}
		}
		catch (Exception exception) {
			logger.debug("Error al consultar hoteles", exception);
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static List<TblHotelesPlatVo> searchAllByPaisGeo(final String latitud, final String longitud, final int cvePlat, final String cvePais, final int distancia){
		TblHotelesPlatDao dao = TblHotelesPlatDao.getInstance();
		//String fields = BasicFunctions.concat(cvePais, "','");
		
		String query = String.format("select * from ("+
				"SELECT h.*, (acos(sin(radians(%s)) * sin(radians(h.LATITUD)) + "+ 
				"cos(radians(%s)) * cos(radians(h.LATITUD)) * "+
				"cos(radians(%s) - radians(h.LONGITUD))) * 6378) as distancia from %s h "+
				"where h.%s = %d and h.%s = '%s' and h.longitud is not null) r "+
				"where r.distancia < %d",
				latitud, latitud, longitud, NAME_TABLE, FIELD_CVE_PLAT, cvePlat, FIELD_CVE_PAIS, cvePais, distancia);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null){
				return (List<TblHotelesPlatVo>)vResult;
			}
		}
		catch (Exception exception) {
			logger.debug("Error al consultar hoteles searchAllByPaisGeo", exception);
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static List<TblHotelesPlatVo> searchAllGeo(final String latitud, final String longitud, final int distancia){
		TblHotelesPlatDao dao = TblHotelesPlatDao.getInstance();
		//String fields = BasicFunctions.concat(cvePais, "','");
		
		String query = String.format("select * from ("+
				"SELECT h.*, (acos(sin(radians(%s)) * sin(radians(h.LATITUD)) + "+ 
				"cos(radians(%s)) * cos(radians(h.LATITUD)) * "+
				"cos(radians(%s) - radians(h.LONGITUD))) * 6378) as distancia from %s h "+
				"where h.longitud is not null) r "+
				"where r.distancia < %d",
				latitud, latitud, longitud, NAME_TABLE, distancia);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null){
				return (List<TblHotelesPlatVo>)vResult;
			}
		}
		catch (Exception exception) {
			logger.debug("Error al consultar hoteles searchAllGeo", exception);
		}
		return null;
	}
	
	
	@SuppressWarnings("unchecked")
	public static List<TblHotelesPlatVo> searchAllByDestList(int cvePlat, Set<String> listDest){
		TblHotelesPlatDao dao = TblHotelesPlatDao.getInstance();
		
		String destinos = BasicFunctions.concat(listDest.toArray(), "','");
		
		String query = String.format("SELECT * FROM %s WHERE %s = %d and %s in ('%s')",
				NAME_TABLE, FIELD_CVE_PLAT, cvePlat, FIELD_CVE_DESTINO, destinos);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null){
				return (List<TblHotelesPlatVo>)vResult;
			}
		}
		catch (Exception exception) {
			logger.debug("Error al consultar hoteles", exception);
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static TblHotelesPlatVo searchByCveHotelPlat(String cveHotel, int cvePlat) {
		TblHotelesPlatDao dao = TblHotelesPlatDao.getInstance();
		String query = String.format("SELECT * FROM %s WHERE %s = '"+cveHotel+"' AND "+FIELD_CVE_PLAT+"="+cvePlat,
				NAME_TABLE, FIELD_CVE_HOTEL, FIELD_CVE_PLAT);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null && !vResult.isEmpty()){
				return ((List<TblHotelesPlatVo>)vResult).get(0);
			}else{
				return null;
			}
		}
		catch (DataAccessException exception) {
			logger.debug("No se pudo leer el hotel ",exception);
		} catch (DBDataAccessException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	@SuppressWarnings("unchecked")
	public static Map<String, TblHotelesPlatVo> searchHoteles(int cvePlat, String[] ids) {
		TblHotelesPlatDao dao = getInstance();
		String fields = BasicFunctions.concat(ids, "','");
		
		String query = "select * from tbl_hoteles_plat h " +
				" where h.cve_plataforma = "+cvePlat+" and h.cve_hotel in ('"+fields+"') ";
		
		logger.debug(query);
		Map<String, TblHotelesPlatVo> mapHoteles = new HashMap<String, TblHotelesPlatVo>();
		
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			List<TblHotelesPlatVo>  result = (List<TblHotelesPlatVo>)vResult;
			
			if(vResult!=null && !vResult.isEmpty()){
				
				
				for(TblHotelesPlatVo hotel: result){
					mapHoteles.put(hotel.getCveHotel(), hotel);
				}
				return mapHoteles;
			}
		} catch (Exception exception) {
			exception.printStackTrace();
		}
		return mapHoteles;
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
	
	public static boolean updateField(final String field, final String value, final String fieldCondition, final String valueCondition, final int plat ){
		final String updateCommand = String.format("UPDATE %s SET %s=? WHERE %s=? and %s=?",
			NAME_TABLE,field, fieldCondition, FIELD_CVE_PLAT);
		logger.debug("UPDATE INTO "+NAME_TABLE+" for "  + updateCommand + " "+ value+ " "+valueCondition);
		System.out.println("UPDATE INTO "+NAME_TABLE+" for "  + updateCommand + " "+ value+ " "+valueCondition);
		TblHotelesPlatDao dao = getInstance();
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, value);
					statement.setString(i++, valueCondition);
					statement.setInt(i++, plat);
					
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al actulizar status: "+exception,exception);
			return false;
		}
	}
	

	public static boolean insertRecord(final TblHotelesPlatVo hotel){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", 
				NAME_TABLE, FIELD_CVE_HOTEL, FIELD_CVE_PLAT, FIELD_ID_GRUPO_HOTEL, FIELD_NOMBRE, FIELD_DESCRIPCION, FIELD_DIRECCION, FIELD_CVE_CATEGORIA,
				FIELD_NOM_CATEGORIA, FIELD_CVE_DESTINO, FIELD_CVE_PAIS, FIELD_URL_IMAGEN, FIELD_LATITUD, FIELD_LONGITUD, FIELD_NUM_HABITACIONES,
				FIELD_TELEFONO, FIELD_CHECKIN_TIME, FIELD_CHECKOUT_TIME);
		
		//logger.debug("INSERT INTO "+NAME_TABLE+" for "  +"cveHotel="+ hotel.getCveHotel()+" cveDestino="+cveDestino+" cveCategoria="+cveCategoria+" nomCategoria="+nomCategoria+" descripcion="+descripcion);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, hotel.getCveHotel());
				statement.setInt(i++, hotel.getPlataforma().toInt());
				statement.setString(i++, hotel.getIdGrupoHotel());
				statement.setString(i++, hotel.getNombre());
				statement.setString(i++, hotel.getDescripcion());
				statement.setString(i++, hotel.getDireccion());
				statement.setString(i++, hotel.getCveCategoria());
				statement.setString(i++, hotel.getNomCategoria());
				statement.setString(i++, hotel.getCveDestino());
				statement.setString(i++, hotel.getCvePais());
				statement.setString(i++, hotel.getUrlImagen());
				statement.setString(i++, hotel.getLatitud());
				statement.setString(i++, hotel.getLongitud());
				statement.setString(i++, hotel.getNumHabitaciones()!=null?hotel.getNumHabitaciones()+"":null);
				statement.setString(i++, hotel.getTelefono());
				statement.setString(i++, hotel.getCheckInTime());
				statement.setString(i++, hotel.getCheckOutTime());
				
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en paises: "+exception.getMessage());
			return false;
		}
	}
	
public static boolean insertMultiple(List<TblHotelesPlatVo> hoteles){
		
		String values = getNValues(hoteles.size(), 17);
		
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES %s ", 
				NAME_TABLE, FIELD_CVE_HOTEL, FIELD_CVE_PLAT, FIELD_ID_GRUPO_HOTEL, FIELD_NOMBRE, FIELD_DESCRIPCION, FIELD_DIRECCION, FIELD_CVE_CATEGORIA,
				FIELD_NOM_CATEGORIA, FIELD_CVE_DESTINO, FIELD_CVE_PAIS, FIELD_URL_IMAGEN, FIELD_LATITUD, FIELD_LONGITUD, FIELD_NUM_HABITACIONES,
				FIELD_TELEFONO, FIELD_CHECKIN_TIME, FIELD_CHECKOUT_TIME, values);
		
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					for (TblHotelesPlatVo hotel: hoteles) {
						statement.setString(i++, hotel.getCveHotel());
						statement.setInt(i++, hotel.getPlataforma().toInt());
						statement.setString(i++, hotel.getIdGrupoHotel());
						statement.setString(i++, hotel.getNombre());
						statement.setString(i++, hotel.getDescripcion());
						statement.setString(i++, hotel.getDireccion());
						statement.setString(i++, hotel.getCveCategoria());
						statement.setString(i++, hotel.getNomCategoria());
						statement.setString(i++, hotel.getCveDestino());
						statement.setString(i++, hotel.getCvePais());
						statement.setString(i++, hotel.getUrlImagen());
						statement.setString(i++, hotel.getLatitud());
						statement.setString(i++, hotel.getLongitud());
						statement.setString(i++, hotel.getNumHabitaciones()!=null?hotel.getNumHabitaciones()+"":null);
						statement.setString(i++, hotel.getTelefono());
						statement.setString(i++, hotel.getCheckInTime());
						statement.setString(i++, hotel.getCheckOutTime());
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
	
	private static String getNValues(Integer nvalues, Integer signInterrogation) {
		
		String res = BasicFunctions.concatRepeat("("+BasicFunctions.concatRepeat("?", ",", signInterrogation)+")", ",", nvalues);
		return res;
	}
	
	
	public static boolean insertRecord(final HotelDetailBean hotel){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", 
				NAME_TABLE, FIELD_CVE_HOTEL, FIELD_CVE_PLAT, FIELD_ID_GRUPO_HOTEL, FIELD_NOMBRE, FIELD_DESCRIPCION, FIELD_DIRECCION, FIELD_CVE_CATEGORIA,
				FIELD_NOM_CATEGORIA, FIELD_CVE_DESTINO, FIELD_CVE_PAIS, FIELD_URL_IMAGEN, FIELD_LATITUD, FIELD_LONGITUD, FIELD_NUM_HABITACIONES, 
				FIELD_TELEFONO, FIELD_CHECKIN_TIME, FIELD_CHECKOUT_TIME);
		
		//logger.debug("INSERT INTO "+NAME_TABLE+" for "  +"cveHotel="+ hotel.getCveHotel()+" cveDestino="+cveDestino+" cveCategoria="+cveCategoria+" nomCategoria="+nomCategoria+" descripcion="+descripcion);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, hotel.getIdHotel());
				statement.setInt(i++, hotel.getPlataforma().toInt());
				statement.setString(i++, hotel.getIdGroupHotel());
				statement.setString(i++, hotel.getName());
				statement.setString(i++, hotel.getDescripcion());
				statement.setString(i++, hotel.getAddress());
				statement.setString(i++, hotel.getCategoriaId());
				statement.setString(i++, hotel.getCategoria());
				statement.setString(i++, hotel.getDestinoId());
				statement.setString(i++, hotel.getCountry());
				statement.setString(i++, hotel.getImage());
				statement.setString(i++, hotel.getLatitude()+"");
				statement.setString(i++, hotel.getLongitude()+"");
				statement.setString(i++, hotel.getNumCuartos()!=null?hotel.getNumCuartos()+"":null);
				statement.setString(i++, hotel.getTelephone());
				statement.setString(i++, hotel.getCheckinTime());
				statement.setString(i++, hotel.getCheckoutTime());
				
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en paises: "+exception.getMessage());
			return false;
		}
	}
	
	public static int cleanTable() throws DBDataAccessException {
		final String sqlDelete = "DELETE FROM  "+NAME_TABLE;
		try {
			TblHotelesPlatDao dao = getInstance();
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
		TblHotelesPlatVo hotel = new TblHotelesPlatVo();
		hotel.setCveHotel(BasicFunctions.getString(result, FIELD_CVE_HOTEL, null));
		hotel.setPlataforma(HotelPlataformEnum.toEnum(BasicFunctions.getInt(result, FIELD_CVE_PLAT, null)));
		hotel.setNombre(BasicFunctions.getString(result, FIELD_NOMBRE, null));
		
		hotel.setDescripcion(BasicFunctions.getString(result, FIELD_DESCRIPCION, null));
		hotel.setDireccion(BasicFunctions.getString(result, FIELD_DIRECCION, null));

		hotel.setCveCategoria(BasicFunctions.getString(result, FIELD_CVE_CATEGORIA, null));
		hotel.setNomCategoria(BasicFunctions.getString(result, FIELD_NOM_CATEGORIA, null));
		
		hotel.setCveDestino(BasicFunctions.getString(result, FIELD_CVE_DESTINO, null));
		hotel.setCvePais(BasicFunctions.getString(result, FIELD_CVE_PAIS, null));
		hotel.setFchRegistro(BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null));
		
		hotel.setUrlImagen(BasicFunctions.getString(result, FIELD_URL_IMAGEN, null));
		
		hotel.setTelefono(BasicFunctions.getString(result, FIELD_TELEFONO, null));
		
		hotel.setLatitud(BasicFunctions.getString(result, FIELD_LATITUD, null));
		
		hotel.setLongitud(BasicFunctions.getString(result, FIELD_LONGITUD, null));
		
		hotel.setNumHabitaciones(BasicFunctions.getInt(result, FIELD_NUM_HABITACIONES, null));
		
		hotel.setCheckInTime(BasicFunctions.getString(result, FIELD_CHECKIN_TIME, null));
		
		hotel.setCheckOutTime(BasicFunctions.getString(result, FIELD_CHECKOUT_TIME, null));
		
		return hotel;
	}
}
