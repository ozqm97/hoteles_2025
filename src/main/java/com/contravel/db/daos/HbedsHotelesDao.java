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
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
import com.contravel.utils.BasicFunctions;

public class HbedsHotelesDao {
	
	public static final Logger logger = Logger.getLogger(HbedsHotelesDao.class);
	
	private static HbedsHotelesDao SINGLETON_INSTANCE = null;
	
	private JdbcDaoSupportExt m_dao;
	
	private HbedsHotelesDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HbedsHotelesDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HbedsHotelesDao) SpringApplicationContext.getBean("instanceHotelBedsDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static Map<String, HbedsHotelesVo> searchHoteles(String[] ids) throws DBDataAccessException {
		HbedsHotelesDao dao = getInstance();
		String fields = BasicFunctions.concat(ids, ",");
		
		String query = "select min(h.VISUALIZATIONORDER) as orden, h.hotelcode, imagepath, hotelfacilities from hbeds_hotel_images h " +
				" inner join hbeds_hotel_descriptions d on h.HOTELCODE = d.HotelCode " +
				" where d.LanguageCode = 'CAS' and d.HOTELCODE in ("+fields+") " +
				" and h.IMAGECODE = 'GEN' group by  h.HOTELCODE";
		
		logger.debug(query);
		
		try {
			
			List<?> vResult = dao.getJdbcDao().doQuery(query, hotelesRowMapper, false);
			if(vResult!=null && !vResult.isEmpty()){
				List<HbedsHotelesVo>  result = (List<HbedsHotelesVo>)vResult;
				Map<String, HbedsHotelesVo> mapHoteles = new HashMap<String, HbedsHotelesVo>();
				for(HbedsHotelesVo hotel: result){
					mapHoteles.put(hotel.getHotelCode(), hotel);
				}
				return mapHoteles;
			}
			return null;
		} catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static boolean insertHotel(final String cveHotel, final String nombre,  final String categoria, final String destinoCode,
			final String zonaCode, final String zonaDesc, final String chaninCode, final String licence, final Double latitud, final Double longitud, final String direccion,
			final String telefono, final int habitaciones){
		final String updateCommand = String.format("REPLACE INTO HBEDS_HOTELES  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", 
				"HOTELCODE", "NAME", "CATEGORYCODE", "DESTINATIONCODE", "ZONECODE", "ZONE_DESC", "CHAINCODE", "LICENCE", "LATITUDE", "LONGITUDE", "ADDRESS", "TELEPHONE", "NUM_HABITACIONES");
		
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, cveHotel);
				statement.setString(i++, nombre);
				statement.setString(i++, categoria);
				statement.setString(i++, destinoCode);
				statement.setString(i++, zonaCode);
				statement.setString(i++, zonaDesc);
				statement.setString(i++, chaninCode);
				statement.setString(i++, licence);
				statement.setString(i++, latitud!=null?latitud+"":null);
				statement.setString(i++, longitud!=null?longitud+"":null);
				statement.setString(i++, direccion);
				statement.setString(i++, telefono);
				statement.setString(i++, habitaciones>0?habitaciones+"":null);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en insertHotel: "+exception.getMessage());
			//exception.printStackTrace();
			return false;
		}
	}
	
	public static boolean insertDescripcion(final String cveHotel, final String lenguaje,  final String descripcion){
		final String updateCommand = String.format("REPLACE INTO hbeds_hotel_descriptions  (%s, %s, %s) VALUES (?, ?, ?) ", 
				"HOTELCODE", "LanguageCode", "HotelFacilities");
		
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, cveHotel);
				statement.setString(i++, lenguaje);
				statement.setString(i++, descripcion);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en insertDescripcion: "+exception.getMessage());
			//exception.printStackTrace();
			return false;
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<HbedsHotelesVo> searchHotelImg(String id) {
		HbedsHotelesDao dao = getInstance();
		
		String query = "select i.ORDER_, i.hotelcode, i.imagepath from hbeds_hotel_images i " +
				" where i.HOTELCODE = '"+id+"' order by i.ORDER_ asc";
		
		logger.debug(query);
		
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, hotelesRowMapper, false);
			if(vResult!=null && !vResult.isEmpty()){
				List<HbedsHotelesVo>  result = (List<HbedsHotelesVo>)vResult;
				
				return result;
			}
			
		} catch (Exception exception) {
			exception.printStackTrace();
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static HbedsHotelesVo searchHotel(String id) throws DBDataAccessException {
		HbedsHotelesDao dao = getInstance();
		
		String query = "select h.hotelcode, d.hotelfacilities, h.ADDRESS, h.TELEPHONE, h.NUM_HABITACIONES  from hbeds_hoteles h " +
				" inner join hbeds_hotel_descriptions d on h.HOTELCODE = d.HotelCode " +
				" where d.LanguageCode='CAS' and h.HOTELCODE = '"+id+"'";
		
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, hotelesRowMapper, false);
			if(vResult!=null && !vResult.isEmpty()){
				List<HbedsHotelesVo>  result = (List<HbedsHotelesVo>)vResult;
				
				return result.get(0);
			}
			return null;
		} catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static boolean updateAddressTel(final String idHotel, final String address, final String telefono, final int numCuartos) throws DBDataAccessException {
		HbedsHotelesDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE HBEDS_HOTELES SET ADDRESS = '%s', TELEPHONE = '%s', NUM_HABITACIONES = '%s' WHERE HOTELCODE = '%s'",address, telefono, numCuartos+"", idHotel) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("Update > Hotel:"+idHotel+" " + address+" - "+telefono);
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
	
	public static HotelesRowMapper hotelesRowMapper = new HbedsHotelesDao.HotelesRowMapper();
	
	public static class HotelesRowMapper implements RowMapper {
		public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
			HbedsHotelesVo ciudad = new HbedsHotelesVo();
			ciudad.setHotelCode(BasicFunctions.getString(result, "hotelcode", null));
			ciudad.setImagePath(BasicFunctions.getString(result, "imagepath", null));
			ciudad.setDescription(BasicFunctions.getString(result, "hotelfacilities", null));
			ciudad.setDireccion(BasicFunctions.getString(result, "ADDRESS", null));
			ciudad.setTelefono(BasicFunctions.getString(result, "TELEPHONE", null));
			ciudad.setNumCuartos(BasicFunctions.getInt(result, "NUM_HABITACIONES", 0));
			ciudad.setZoneDesc(BasicFunctions.getString(result, "ZONE_DESC", null));
			
			return ciudad;
		}
	}

	
}
