package com.contravel.db.daos;

import org.apache.log4j.Logger;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.JdbcDaoSupportExt;

public class TblGeoSitiosDao {

	public static final Logger logger = Logger.getLogger(BusquedaDestinosDao.class);
	
	private static BusquedaDestinosDao SINGLETON_INSTANCE = null;
	
	private JdbcDaoSupportExt m_dao;
	
	private static final String NAME_TABLE = "tbl_geo_sitios";
	private static final String FIELD_PLACE_ID         ="PLACE_ID";
	private static final String FIELD_ADRESS_FRMATTED  ="ADRESS_FORMATTED";
	private static final String FIELD_COUNTRY          ="COUNTRY";
	private static final String FIELD_SHORT_CONTRY     ="SHORT_COUNTRY";
	private static final String FIELD_AREA_NIVL1       ="AREA_NIVEL1";
	private static final String FIELD_SHORT_ARA_N1     ="SHORT_AREA_N1";
	private static final String FIELD_AREA_NIVL2       ="AREA_NIVEL2";
	private static final String FIELD_SHORT_ARA_N2     ="SHORT_AREA_N2";
	private static final String FIELD_LATITUDE         ="LATITUDE";
	private static final String FIELD_LONGITUD         ="LONGITUDE" ;
	private static final String FIELD_VIEW_SOUTH_LAT    ="VIEW_SOUTH_LAT";
	private static final String FIELD_VIEW_SOUTH_LON    ="VIEW_SOUTH_LON";
	private static final String FIELD_VIEW_NORTH_LAT    ="VIEW_NORTH_LAT";
	private static final String FIELD_VIEW_NORTH_LON    ="VIEW_NORTH_LON";
	private static final String FIELD_BOUND_SOUTH_LAT   ="BOUND_SOUTH_LAT";
	private static final String FIELD_BOUND_SOUTH_LON   ="BOUND_SOUTH_LON";
	private static final String FIELD_BOUND_NORTH_LAT  ="BOUND_NORTH_LAT";
	private static final String FIELD_BOUND_NORTH_LON  ="BOUND_NORTH_LON";

	private TblGeoSitiosDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
	}
	
//	public JdbcDaoSupportExt getJdbcDao() {
//		return m_dao;
//	}
//
//	public static BusquedaDestinosDao getInstance() {
//		if (SINGLETON_INSTANCE == null) {
//			SINGLETON_INSTANCE = (BusquedaDestinosDao) SpringApplicationContext.getBean("instanceGeoDao");
//		}
//		return SINGLETON_INSTANCE;
//	}
//	
//	public static boolean insertRecord(final TblGeoSitiosVo record){
//		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", 
//				NAME_TABLE, FIELD_HOTELCODE, FIELD_CVE_PLAT, FIELD_CODIGO_SERVICIO, FIELD_NOMBRE, FIELD_DESCRIPCION, FIELD_TIENE_COSTO,
//				FIELD_LATITUDE, FIELD_LONGITUDE, FIELD_DISTANCIA, FIELD_TIPO_SERVICIO);
//		
//		logger.debug("INSERT INTO "+NAME_TABLE+" for "  +"cveHotel="+ cveHotel+" cveCiudad="+longitude+" cveCategoria="+tieneCosto+" nomCategoria="+latitude+" descripcion="+nombre);
//		try {
//			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
//			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
//				PreparedStatement statement = conn.prepareStatement(updateCommand);
//				int i=1;
//				statement.setString(i++, cveHotel);
//				statement.setInt(i++, cvePlat);
//				statement.setString(i++, codigoServicio);
//				statement.setString(i++, nombre);
//				statement.setString(i++, descripcion);
//				statement.setInt(i++, tieneCosto?1:0);
//				statement.setString(i++, latitude!=null?latitude+"":null);
//				statement.setString(i++, longitude!=null?longitude+"":null);
//				statement.setString(i++, distancia!=null?distancia+"":null);
//				statement.setString(i++, tipoServicio);
//				return statement;
//				}
//			}, true);
//			return (rowsAffected > 0);
//		}catch (Throwable exception) {
//			logger.error("Exception al escribir en ServiciosHotel: "+exception.getMessage());
//			exception.printStackTrace();
//			return false;
//		}
//	}
}
