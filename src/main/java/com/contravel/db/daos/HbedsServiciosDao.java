package com.contravel.db.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class HbedsServiciosDao implements RowMapper {

	public static final Logger logger = Logger.getLogger( HbedsServiciosDao.class );
	
	private static HbedsServiciosDao SINGLETON_INSTANCE = null;
	
	private static final String NAME_TABLE = "HBEDS_HOTEL_SERVICIOS";
	private static final String FIELD_HOTELCODE = "HOTELCODE";
	private static final String FIELD_CVE_PLAT = "CVE_PLAT";
	private static final String FIELD_CODIGO_SERVICIO = "CODIGO_SERVICIO";
	private static final String FIELD_CODIGO_GRUPO = "CODIGO_GRUPO";
	private static final String FIELD_NOMBRE = "NOMBRE";
	private static final String FIELD_DESCRIPCION = "DESCRIPCION";
	private static final String FIELD_TIENE_COSTO = "TIENE_COSTO";
	private static final String FIELD_TIPO_SERVICIO = "TIPO_SERVICIO";
	private static final String FIELD_VALOR = "VALOR";
	private static final String FIELD_FCH_ACTUALIZACION = "FCH_ACTUALIZACION";
	
	private JdbcDaoSupportExt m_dao;
	
	private HbedsServiciosDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HbedsServiciosDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HbedsServiciosDao)SpringApplicationContext.getBean("instanceHbedsServiciosDao");
		}
		return SINGLETON_INSTANCE;
	}

//	@SuppressWarnings("unchecked")
//	public static List<HTSHotelesPlatVo> searchAll() throws DBDataAccessException {
//		HbedsServiciosDao dao = HbedsServiciosDao.getInstance();
//		String query = String.format("SELECT %s,%s,%s,%s,%s,%s,%s FROM %s",
//				FIELD_CVE_HOTEL, FIELD_CVE_CIUDAD, FIELD_CVE_PAIS,FIELD_CVE_CATEGORIA,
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
	public static List<HbedsServiciosVo> searchAll(String cveHotel,int cvePlat){
		HbedsServiciosDao dao = HbedsServiciosDao.getInstance();
		String query = String.format("SELECT * FROM %s WHERE %s = '%s' and %s = %d",
				NAME_TABLE, FIELD_HOTELCODE, cveHotel, FIELD_CVE_PLAT, cvePlat );
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null){
				return (List<HbedsServiciosVo>)vResult;
			}
		}
		catch (Exception exception) {
			logger.debug("Error al consultar hoteles", exception);
		}
		return null;
	}
	
//	
//	@SuppressWarnings("unchecked")
//	public static List<HbedsServiciosVo> searchAllByDestList(int cvePlat, Set<String> listDest){
//		HbedsServiciosDao dao = HbedsServiciosDao.getInstance();
//		
//		String destinos = BasicFunctions.concat(listDest.toArray(), "','");
//		
//		String query = String.format("SELECT * FROM %s WHERE %s = %d and %s in ('%s')",
//				NAME_TABLE, FIELD_CVE_PLAT, cvePlat, FIELD_CVE_CIUDAD, destinos);
//		try {
//			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
//			if(vResult!=null){
//				return (List<HTSHotelesPlatVo>)vResult;
//			}
//		}
//		catch (Exception exception) {
//			logger.debug("Error al consultar hoteles", exception);
//		}
//		return null;
//	}
	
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
	

	public static boolean insertRecord(final String cveHotel, final int cvePlat, final String codigoServicio, final String codigoGrupo, final String nombre, final String descripcion,
			final boolean tieneCosto, final Double valor, final String tipoServicio){
		final String updateCommand = String.format("REPLACE INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) ", 
				NAME_TABLE, FIELD_HOTELCODE, FIELD_CVE_PLAT, FIELD_CODIGO_SERVICIO, FIELD_CODIGO_GRUPO, FIELD_NOMBRE, FIELD_DESCRIPCION, FIELD_TIENE_COSTO,
				FIELD_VALOR, FIELD_TIPO_SERVICIO);
		
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, cveHotel);
				statement.setInt(i++, cvePlat);
				statement.setString(i++, codigoServicio);
				statement.setString(i++, codigoGrupo);
				statement.setString(i++, nombre);
				statement.setString(i++, descripcion);
				statement.setInt(i++, tieneCosto?1:0);
				statement.setString(i++, valor!=null?valor+"":null);
				statement.setString(i++, tipoServicio);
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
	
	public static boolean insertImage(final String cveHotel, final String imageCode,  final Integer order, final Integer orderVisual,
			 final String imagePath){
		final String updateCommand = String.format("REPLACE INTO %s  (%s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?) ", 
				"HBEDS_HOTEL_IMAGES", FIELD_HOTELCODE, "IMAGECODE", "ORDER_", "VISUALIZATIONORDER", "IMAGEPATH");
		
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, cveHotel);
				statement.setString(i++, imageCode);
				statement.setInt(i++, order);
				statement.setInt(i++, orderVisual);
				statement.setString(i++, imagePath);
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en insertImage: "+exception.getMessage());
			//exception.printStackTrace();
			return false;
		}
	}
	
	public static int cleanTable() throws DBDataAccessException {
		final String sqlDelete = "DELETE FROM  "+NAME_TABLE;
		try {
			HbedsServiciosDao dao = getInstance();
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
		HbedsServiciosVo hotel = new HbedsServiciosVo();
		hotel.setCveHotel(BasicFunctions.getString(result, FIELD_HOTELCODE, null));
		hotel.setPlataforma(HotelPlataformEnum.toEnum(BasicFunctions.getInt(result, FIELD_CVE_PLAT, null)));
		hotel.setCodigoServicio(BasicFunctions.getString(result, FIELD_CODIGO_SERVICIO, null));
		hotel.setCodigoGrupo(BasicFunctions.getString(result, FIELD_CODIGO_GRUPO, null));
		
		hotel.setNombre(BasicFunctions.getString(result, FIELD_NOMBRE, null));
		hotel.setDescripcion(BasicFunctions.getString(result, FIELD_DESCRIPCION, null));

		hotel.setTieneCosto(BasicFunctions.getInt(result, FIELD_TIENE_COSTO, 0)==1?true:false);
		hotel.setDistancia(BasicFunctions.getDouble(result, FIELD_VALOR, 0.0));
		hotel.setTipoServicio(BasicFunctions.getString(result, FIELD_TIPO_SERVICIO, null));
		
		hotel.setFchActualizacion(BasicFunctions.getTimestamp(result, FIELD_FCH_ACTUALIZACION, null));
		
		
		return hotel;
	}
}
