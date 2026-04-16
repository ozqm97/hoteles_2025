package com.contravel.db.daos;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class HConTempAltaDao implements RowMapper {

	public static final Logger logger = Logger.getLogger( HConTempAltaDao.class );
	
	private static HConTempAltaDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "HTS_TEMPORADA_ALTA";
	private static final String FIELD_CVE_TMP = "CVE_TEMPORADA";
	private static final String FIELD_INICIO = "INICIO";
	private static final String FIELD_FIN = "FIN";
	private static final String FIELD_DIAS = "DIAS";
	private static final String FIELD_DESCRIPCION = "DESCRIPCION";

	private JdbcDaoSupportExt m_dao;
//	private Map<String, HConHotelesVo> m_estados;
	
	private HConTempAltaDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}

	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HConTempAltaDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HConTempAltaDao)SpringApplicationContext.getBean("instanceHConTempAltaDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<HConTempAltaVo> searchAll() throws DBDataAccessException {
		HConTempAltaDao dao = HConTempAltaDao.getInstance();
		String query = String.format("SELECT %s,%s,%s,%s FROM %s",
				FIELD_CVE_TMP, FIELD_INICIO, FIELD_FIN, FIELD_DESCRIPCION, TABLE_NAME);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HConTempAltaVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static HConTempAltaVo searchTempAlta(Date fecha) throws DBDataAccessException {
		
		HConTempAltaDao dao = HConTempAltaDao.getInstance();
		try {
			BasicFunctions.dateToString(fecha, "yyyy-MM-dd");
		
			String query = String.format("SELECT %s,%s,%s,%s,%s FROM %s where " +
					" %s <= TIMESTAMP('"+BasicFunctions.dateToString(fecha, "yyyy-MM-dd")+"') and %s > TIMESTAMP('"+BasicFunctions.dateToString(fecha, "yyyy-MM-dd")+"') ",
				FIELD_CVE_TMP, FIELD_INICIO, FIELD_FIN, FIELD_DESCRIPCION, FIELD_DIAS, TABLE_NAME, FIELD_INICIO, FIELD_FIN);
			
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return ((List<HConTempAltaVo>)vResult).get(0);
			}else{
				return null;
			}
		
		} catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, "");
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
//	@SuppressWarnings("unchecked")
//	public static List<HConHotelesVo> getByCvePais(String cvePais, String cveCiudad) throws DBDataAccessException {
//		HConTempAltaDao dao = HConTempAltaDao.getInstance();
//		String query = String.format("SELECT %s,%s,%s,%s,%s,%s,%s FROM %s WHERE %s = '"+cvePais+"' AND "+FIELD_CVE_CIUDAD+"='"+cveCiudad+"'",
//				FIELD_CVE_HOTEL, FIELD_CVE_CIUDAD, FIELD_CVE_PAIS,FIELD_CVE_CATEGORIA,
//				FIELD_NOM_CATEGORIA, FIELD_URL_IMAGEN, FIELD_DESCRIPCION, TABLE_NAME, FIELD_CVE_PAIS);
//		try {
//			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
//			return (List<HConHotelesVo>)vResult;
//		}
//		catch (DataAccessException exception) {
//			throw new DBDataAccessException(exception, query);
//		}
//	}
	
//	public static boolean insertRecord(final String cveHotel,final String cveCiudad, final String cvePais, final String cveCategoria,
//			final String nomCategoria, final String urlImagen, final String descripcion){
//		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?) ", 
//				TABLE_NAME, FIELD_CVE_HOTEL, FIELD_CVE_CIUDAD, FIELD_CVE_PAIS, FIELD_CVE_CATEGORIA,
//				FIELD_NOM_CATEGORIA, FIELD_URL_IMAGEN, FIELD_DESCRIPCION);
//		logger.debug("INSERT INTO "+TABLE_NAME+" for "  +"cveHotel="+ cveHotel+" cveCiudad="+cveCiudad+" cvePais="+cvePais+" cveCategoria="+cveCategoria+" nomCategoria="+nomCategoria+" descripcion="+descripcion);
//		try {
//			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
//			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
//				PreparedStatement statement = conn.prepareStatement(updateCommand);
//				int i=1;
//				statement.setString(i++, cveHotel);
//				statement.setString(i++, cveCiudad);
//				statement.setString(i++, cvePais);
//				statement.setString(i++, cveCategoria);
//				statement.setString(i++, nomCategoria);
//				statement.setString(i++, urlImagen);
//				statement.setString(i++, descripcion);
//				return statement;
//				}
//			}, true);
//			return (rowsAffected > 0);
//		}catch (Throwable exception) {
//			logger.error("Exception al escribir en paises: "+exception.getMessage());
//			return false;
//		}
//	}


	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HConTempAltaVo hotel = new HConTempAltaVo();
		hotel.setCveTemporada(BasicFunctions.getInt(result, FIELD_CVE_TMP, null));
		hotel.setInicio(BasicFunctions.getTimestamp(result, FIELD_INICIO, null));
		hotel.setFin(BasicFunctions.getTimestamp(result, FIELD_INICIO, null));
		hotel.setDias(BasicFunctions.getInt(result, FIELD_DIAS, null));
		hotel.setDescripcion(BasicFunctions.getString(result, FIELD_DESCRIPCION, null));
		
		return hotel;
	}
}
