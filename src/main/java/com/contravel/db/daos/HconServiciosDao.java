package com.contravel.db.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.data.HotelFoto;
import com.contravel.exceptions.DBDataAccessException;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

	
public class HconServiciosDao implements RowMapper {

	public static final Logger logger = Logger.getLogger( HconServiciosDao.class );
	
	private static HconServiciosDao SINGLETON_INSTANCE = null;
	
	private static final String NAME_TABLE = "HCON_HOTEL_SERVICIOS";
	private static final String FIELD_HOTELCODE = "CVE_HOTEL";
	private static final String FIELD_CVE_PLAT = "CVE_PLAT";
	private static final String FIELD_ID_GRUPO_HOTEL = "ID_GRUPO_HOTEL";
	private static final String FIELD_CODIGO_SERVICIO = "CODIGO_SERVICIO";
	private static final String FIELD_CODIGO_GRUPO = "CODIGO_GRUPO";
	private static final String FIELD_NOMBRE = "NOMBRE";
	private static final String FIELD_DESCRIPCION = "DESCRIPCION";
	private static final String FIELD_TIENE_COSTO = "TIENE_COSTO";
	private static final String FIELD_LATITUDE = "LATITUDE";
	private static final String FIELD_LONGITUDE = "LONGITUDE";
	private static final String FIELD_TIPO_SERVICIO = "TIPO_SERVICIO";
	private static final String FIELD_GRUPO_DESCRIPCION = "GRUPO_DESCRIPCION";
	private static final String FIELD_VALOR = "VALOR";
	private static final String FIELD_FCH_ACTUALIZACION = "FCH_ACTUALIZACION";
	
	private JdbcDaoSupportExt m_dao;
	
	private HconServiciosDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HconServiciosDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HconServiciosDao)SpringApplicationContext.getBean("instanceHconServiciosDao");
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
	public static List<HconServiciosVo> searchAll(String cveHotel,int cvePlat){
		HconServiciosDao dao = HconServiciosDao.getInstance();
		String query = String.format("SELECT * FROM %s WHERE %s = '%s' and %s = %d",
				NAME_TABLE, FIELD_HOTELCODE, cveHotel, FIELD_CVE_PLAT, cvePlat );
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null){
				return (List<HconServiciosVo>)vResult;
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
			final boolean tieneCosto, final Double latitude, final Double longitude, final Double valor, final String tipoServicio, final String grupoDesc){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", 
				NAME_TABLE, FIELD_HOTELCODE, FIELD_CVE_PLAT, FIELD_CODIGO_SERVICIO, FIELD_CODIGO_GRUPO, FIELD_NOMBRE, FIELD_DESCRIPCION, FIELD_TIENE_COSTO,
				 FIELD_VALOR, FIELD_TIPO_SERVICIO,FIELD_GRUPO_DESCRIPCION);
		
		logger.debug("INSERT INTO "+NAME_TABLE+" for "  +"cveHotel="+ cveHotel+" cveCiudad="+longitude+" cveCategoria="+tieneCosto+" nomCategoria="+latitude+" descripcion="+nombre);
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
				statement.setString(i++, grupoDesc);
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
	
	public static boolean insertRecordMultiple(final List<HconServiciosVo> servicios){
		
		List<String> values = new ArrayList<String>();
		String tipo = null;
		
		for(HconServiciosVo servicio :servicios){
			List<String> datos = new ArrayList<String>();
			datos.add("'"+servicio.getCveHotel()+"'");
			datos.add(servicio.getPlataforma().toInt()+"");
			datos.add(servicio.getIdGrupoHotel()!=null?"'"+servicio.getIdGrupoHotel()+"'":null);
			datos.add("'"+servicio.getCodigoServicio()+"'");
			datos.add(servicio.getCodigoGrupo()!=null?"'"+servicio.getCodigoGrupo()+"'":null);
			datos.add(servicio.getNombre()!=null?"'"+servicio.getNombre()+"'":null);
			datos.add(servicio.getDescripcion()!=null?"'"+servicio.getDescripcion()+"'":null);
			datos.add(servicio.isTieneCosto()?"1":"0");
			//datos.add(servicio.getLatitud()!=null?"'"+servicio.getLatitud()+"'":null);
			//datos.add(servicio.getLongitud()!=null?"'"+servicio.getLongitud()+"'":null);
			datos.add(servicio.getDistancia()!=null?servicio.getDistancia()+"":null);
			datos.add(servicio.getTipoServicio()!=null?"'"+servicio.getTipoServicio()+"'":null);
			datos.add(servicio.getDescripcionGrupo()!=null?"'"+servicio.getDescripcionGrupo()+"'":null);
			
			String datosStr = BasicFunctions.concat(datos.toArray(), ",");
			
			if(tipo==null){
				tipo = servicio.getTipoServicio();
			}
			
			values.add("("+datosStr+")");
			
		}
		
		String datosStr = BasicFunctions.concat(values.toArray(), ",");
		
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES %s ", 
				NAME_TABLE, FIELD_HOTELCODE, FIELD_CVE_PLAT, FIELD_ID_GRUPO_HOTEL, FIELD_CODIGO_SERVICIO, FIELD_CODIGO_GRUPO, FIELD_NOMBRE, FIELD_DESCRIPCION, FIELD_TIENE_COSTO,
				FIELD_VALOR, FIELD_TIPO_SERVICIO,FIELD_GRUPO_DESCRIPCION, datosStr);
		
		//logger.debug("INSERT INTO "+NAME_TABLE+" for "  +datosStr);
		try {
			int rowsAffected =getInstance().m_dao.doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					m_dbStatement = conn.prepareStatement(updateCommand); 
					return m_dbStatement;
				}
			}, true);
			//logger.debug("RowsAffected "+tipo+" :"+rowsAffected);
			return (rowsAffected>0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en ServiciosHotel: "+exception.getMessage());
			exception.printStackTrace();
			return false;
		}
	}
	
	public static boolean insertRecordMultiple2(final List<HconServiciosVo> servicios){
		
		String values = getNValues(servicios.size(), 11);
		
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES %s ", 
				NAME_TABLE, FIELD_HOTELCODE, FIELD_CVE_PLAT, FIELD_ID_GRUPO_HOTEL, FIELD_CODIGO_SERVICIO, FIELD_CODIGO_GRUPO, FIELD_NOMBRE, FIELD_DESCRIPCION, FIELD_TIENE_COSTO,
				FIELD_VALOR, FIELD_TIPO_SERVICIO,FIELD_GRUPO_DESCRIPCION, values);
		
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					for (HconServiciosVo servicio: servicios) {
						
						statement.setString(i++,servicio.getCveHotel());
						statement.setInt(i++,servicio.getPlataforma().toInt());
						statement.setString(i++,servicio.getIdGrupoHotel());
						statement.setString(i++,servicio.getCodigoServicio());
						statement.setString(i++,servicio.getCodigoGrupo());
						statement.setString(i++,servicio.getNombre());
						statement.setString(i++,servicio.getDescripcion());
						statement.setString(i++,servicio.isTieneCosto()?"1":"0");
						//statement.setString(i++,servicio.getLatitud()!=null?"'"+servicio.getLatitud()+"'":null);
						//statement.setString(i++,servicio.getLongitud()!=null?"'"+servicio.getLongitud()+"'":null);
						statement.setString(i++,servicio.getDistancia()!=null?servicio.getDistancia()+"":null);
						statement.setString(i++,servicio.getTipoServicio());
						statement.setString(i++,servicio.getDescripcionGrupo());
						
					}
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en servicios: "+exception.getMessage());
			return false;
		}
		
	}
	
	
	public static boolean insertImage(final String cveHotel, final Integer cvePlat, final String imageCode,  final Integer order, final String tipo, final Integer orderVisual,
			 final String imagePath){
		final String updateCommand = String.format("INSERT INTO %s  (%s, %s %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?) ", 
				"HCON_HOTEL_IMAGES", FIELD_HOTELCODE, FIELD_CVE_PLAT, "IMAGECODE", "ORDER_", "TIPO", "VISUALIZATIONORDER", "IMAGEPATH");
		//logger.debug("INSERT INTO HBEDS_HOTEL_IMAGES for "  +cveHotel+" "+imageCode+" "+order);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, cveHotel);
				statement.setInt(i++, cvePlat);
				statement.setString(i++, imageCode);
				statement.setInt(i++, order);
				statement.setString(i++, tipo!=null?tipo:"HOTEL");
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
	
	public static boolean insertMultipleImage2(final List<HotelFoto> images){
		
		String values = getNValues(images.size(), 9);
		
		final String updateCommand = String.format("INSERT INTO %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES %s ", 
				"HCON_HOTEL_IMAGES", FIELD_HOTELCODE, FIELD_CVE_PLAT, FIELD_ID_GRUPO_HOTEL, "IMAGE_CODE", "TITULO", "ORDEN", "TIPO", "PRINCIPAL", "IMAGEPATH", values);
		
//		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES "+values, 
//				NAME_TABLE, FIELD_CVE_HOTEL, FIELD_CVE_PLAT, FIELD_NOMBRE, FIELD_DESCRIPCION, FIELD_DIRECCION, FIELD_CVE_CATEGORIA,
//				FIELD_NOM_CATEGORIA, FIELD_CVE_CIUDAD, FIELD_FCH_REGISTRO, FIELD_URL_IMAGEN, FIELD_LATITUD, FIELD_LONGITUD);
		
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					for (HotelFoto image: images) {
						
						statement.setString(i++,image.getCveHotel());
						statement.setInt(i++,image.getCvePlat());
						statement.setString(i++,image.getIdGrupoHotel());
						statement.setString(i++,image.getImageCode());
						statement.setString(i++,image.getTitulo());
						statement.setInt(i++,image.getOrder());
						statement.setString(i++,image.getTipo());
						statement.setInt(i++,image.getPrincipal());
						statement.setString(i++,image.getImagePath());
					}
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en imagenes: "+exception.getMessage());
			return false;
		}
		
	}
	
	private static String getNValues(Integer nvalues, Integer signInterrogation) {
		
		String res = BasicFunctions.concatRepeat("("+BasicFunctions.concatRepeat("?", ",", signInterrogation)+")", ",", nvalues);
		return res;
	}
	
	public static boolean insertMultipleImage(final List<HotelFoto> servicios){
		
		List<String> values = new ArrayList<String>();
		
		for(HotelFoto servicio :servicios){
			List<String> datos = new ArrayList<String>();
			datos.add("'"+servicio.getCveHotel()+"'");
			datos.add(servicio.getCvePlat()+"");
			datos.add(servicio.getIdGrupoHotel()!=null?"'"+servicio.getIdGrupoHotel()+"'":null);
			datos.add("'"+servicio.getImageCode()+"'");
			datos.add(servicio.getTitulo()!=null?"'"+servicio.getTitulo()+"'":null);
			datos.add(servicio.getOrder()!=null?servicio.getOrder()+"":null);
			datos.add(servicio.getTipo()!=null?"'"+servicio.getTipo()+"'":null);
			datos.add(servicio.getPrincipal()!=null?servicio.getPrincipal()+"":null);
			datos.add(servicio.getImagePath()!=null?"'"+servicio.getImagePath()+"'":null);
			
			String datosStr = BasicFunctions.concat(datos.toArray(), ",");
			
			values.add("("+datosStr+")");
			
		}
		
		String datosStr = BasicFunctions.concat(values.toArray(), ",");
		
		final String updateCommand = String.format("INSERT INTO %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES %s ", 
				"HCON_HOTEL_IMAGES", FIELD_HOTELCODE, FIELD_CVE_PLAT, FIELD_ID_GRUPO_HOTEL, "IMAGE_CODE", "TITULO", "ORDEN", "TIPO", "PRINCIPAL", "IMAGEPATH", datosStr);
		
		//logger.debug("INSERT INTO "+NAME_TABLE+" for "  +datosStr);
		try {
			int rowsAffected =getInstance().m_dao.doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					m_dbStatement = conn.prepareStatement(updateCommand); 
					return m_dbStatement;
				}
			}, true);
			logger.debug("RowsAffected IMAGES___________:"  +rowsAffected);
			return (rowsAffected>0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en ImagenesMultiple: "+exception.getMessage());
			exception.printStackTrace();
			return false;
		}
	}
	
	public static int cleanTable() throws DBDataAccessException {
		final String sqlDelete = "DELETE FROM  "+NAME_TABLE;
		try {
			HconServiciosDao dao = getInstance();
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
	
	@SuppressWarnings("unchecked")
	public static List<HotelFoto> searchHotelImg(String cveHotel, int plat) {
		HconServiciosDao dao = getInstance();
		
		String query = "select * from hcon_hotel_images i " +
				" where i.cve_hotel = '"+cveHotel+"' and cve_plat="+plat+" order by i.orden asc";
		
		logger.debug(query);
		
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, hotelesImgRowMapper, false);
			if(vResult!=null && !vResult.isEmpty()){
				List<HotelFoto>  result = (List<HotelFoto>)vResult;
				
				return result;
			}
			
		} catch (Exception exception) {
			exception.printStackTrace();
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static Map<String, HotelFoto> searchImages(Integer cvePlat, String[] ids) {
		HconServiciosDao dao = getInstance();
		String fields = BasicFunctions.concat(ids, "','");
		
		String query = "select * from hcon_hotel_images i "
				+ " where "
				+ (cvePlat!=null?"i.cve_plat = '"+cvePlat+" and ":"")  //si plataforma es null
				+ "i.cve_hotel in ('"+fields+"') ";
		
		logger.debug(query);
		
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, hotelesImgRowMapper, false);
			List<HotelFoto>  result = (List<HotelFoto>)vResult;
			
			if(vResult!=null && !vResult.isEmpty()){
				
				Map<String, HotelFoto> mapImages = new HashMap<String, HotelFoto>();
				for(HotelFoto hotel: result){
					if(!mapImages.containsKey(hotel.getCveHotel())){
						mapImages.put(hotel.getCveHotel(), hotel);
					}else{
						continue;
					}
				}
				return mapImages;
			}
		} catch (Exception exception) {
			exception.printStackTrace();
		}
		return new HashMap<String, HotelFoto>();
	}
	

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HconServiciosVo hotel = new HconServiciosVo();
		hotel.setCveHotel(BasicFunctions.getString(result, FIELD_HOTELCODE, null));
		hotel.setPlataforma(HotelPlataformEnum.toEnum(BasicFunctions.getInt(result, FIELD_CVE_PLAT, null)));
		hotel.setCodigoServicio(BasicFunctions.getString(result, FIELD_CODIGO_SERVICIO, null));
		hotel.setCodigoGrupo(BasicFunctions.getString(result, FIELD_CODIGO_GRUPO, null));
		
		hotel.setNombre(BasicFunctions.getString(result, FIELD_NOMBRE, null));
		hotel.setDescripcion(BasicFunctions.getString(result, FIELD_DESCRIPCION, null));

		hotel.setTieneCosto(BasicFunctions.getInt(result, FIELD_TIENE_COSTO, 0)==1?true:false);
		hotel.setLatitud(BasicFunctions.getDouble(result, FIELD_LATITUDE, 0.0));
		
		hotel.setLongitud(BasicFunctions.getDouble(result, FIELD_LONGITUDE, 0.0));
		hotel.setDistancia(BasicFunctions.getDouble(result, FIELD_VALOR, 0.0));
		hotel.setTipoServicio(BasicFunctions.getString(result, FIELD_TIPO_SERVICIO, null));
		
		hotel.setFchActualizacion(BasicFunctions.getTimestamp(result, FIELD_FCH_ACTUALIZACION, null));
		
		
		return hotel;
	}
	
	public static HotelesImgRowMapper hotelesImgRowMapper = new HconServiciosDao.HotelesImgRowMapper();
	
	public static class HotelesImgRowMapper implements RowMapper {
		public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
			HotelFoto img = new HotelFoto();
			img.setCveHotel(BasicFunctions.getString(result, "cve_hotel", null));
			img.setImagePath(BasicFunctions.getString(result, "imagepath", null));
			img.setTitulo(BasicFunctions.getString(result, "titulo", null));
			img.setNum(BasicFunctions.getInt(result, "orden", null));
			img.setTipo(BasicFunctions.getString(result, "tipo", null));
			
			return img;
		}
	}
}
