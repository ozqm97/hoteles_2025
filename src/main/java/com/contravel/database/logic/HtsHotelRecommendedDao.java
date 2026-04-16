package com.contravel.database.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class HtsHotelRecommendedDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( HtsHotelRecommendedDao.class );

	private static HtsHotelRecommendedDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_top_recommended";
	private static final String FIELD_CVE_ID = "ID_RECOMMENDED";
	public static final String FIELD_CVE_PLATAFORMA = "CVE_PLATAFORMA";
	public static final String FIELD_NOMBRE_HOTEL = "NOMBRE_HOTEL";
	public static final String FIELD_CVE_HOTEL = "CVE_HOTEL";
	public static final String FIELD_CVE_PAIS = "CVE_PAIS";
	public static final String FIELD_PAIS_DESC = "PAIS_DESC";
	
	public static final String FIELD_DESTINO = "DESTINO";
	
	public static final String FIELD_NUM_CATEGORIA = "NUM_CATEGORIA";
	public static final String FIELD_CHECKIN = "CHECKIN";
	public static final String FIELD_CHECKOUT = "CHECKOUT";
	public static final String FIELD_VIGENCIA = "VIGENCIA";
	public static final String FIELD_IMG_HOTEL = "IMG_HOTEL";
	
	public static final String FIELD_CADENA_HOTELERA = "CADENA_HOTELERA";
	public static final String FIELD_TIPO_PRODUCTO = "TIPO_PRODUCTO";
	
	public static final String FIELD_DIAS_CHECKIN_PROMO = "DIAS_CHECKIN_PROMO";
	public static final String FIELD_DIAS_ESTANCIA = "DIAS_ESTANCIA";
	public static final String FIELD_ESTATUS = "ESTATUS";
	public static final String FIELD_CKICS = "CKICS";
	
	private static final String[] ALL_FIELDS = {FIELD_CVE_ID,FIELD_CVE_PLATAFORMA,FIELD_NOMBRE_HOTEL,FIELD_CVE_HOTEL,FIELD_CVE_PAIS,FIELD_PAIS_DESC,
		FIELD_DESTINO, FIELD_NUM_CATEGORIA, FIELD_CHECKIN,FIELD_CHECKOUT,FIELD_VIGENCIA,FIELD_IMG_HOTEL,FIELD_CADENA_HOTELERA,FIELD_TIPO_PRODUCTO,
		FIELD_DIAS_CHECKIN_PROMO,FIELD_ESTATUS, FIELD_CKICS,FIELD_DIAS_ESTANCIA};
	
	private static final String[] ALL_FIELDS_INSERT = {FIELD_CVE_PLATAFORMA,FIELD_NOMBRE_HOTEL,FIELD_CVE_HOTEL,FIELD_CVE_PAIS,FIELD_PAIS_DESC,
		FIELD_DESTINO, FIELD_NUM_CATEGORIA, FIELD_CHECKIN,FIELD_CHECKOUT,FIELD_VIGENCIA,FIELD_IMG_HOTEL,FIELD_CADENA_HOTELERA,FIELD_TIPO_PRODUCTO,
		FIELD_DIAS_CHECKIN_PROMO,FIELD_ESTATUS,FIELD_DIAS_ESTANCIA};

	private JdbcDaoSupportExt m_dao;
	
	private HtsHotelRecommendedDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HtsHotelRecommendedDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HtsHotelRecommendedDao)SpringApplicationContext.getBean("htsHotelRecommendDao");
		}
		return SINGLETON_INSTANCE;
	}

//	@SuppressWarnings("unchecked")
//	public static List<HConPosterioresVo> searchAll() throws DBDataAccessException {
//		HtsPromoHotelDao dao = getInstance();
//		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
//		String query = String.format("SELECT "+fields+" FROM %s",
//				TABLE_NAME);
//		try {
//			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
//			return (List<HConPosterioresVo>)vResult;
//		}
//		catch (DataAccessException exception) {
//			throw new DBDataAccessException(exception, query);
//		}
//	}
	
	@SuppressWarnings("unchecked")
	public static List<HtsHotelRecommendedVo> searchAllActive() throws DBDataAccessException {
		HtsHotelRecommendedDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s where %s='AC' order by %s desc ",
				TABLE_NAME,FIELD_ESTATUS,FIELD_VIGENCIA, FIELD_CVE_ID);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsHotelRecommendedVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<HtsHotelRecommendedVo> searchAllActive(String tipo) throws DBDataAccessException {
		HtsHotelRecommendedDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s where %s='AC' and %s='%s' order by %s desc ",
				TABLE_NAME, FIELD_ESTATUS, FIELD_TIPO_PRODUCTO, tipo, FIELD_VIGENCIA, FIELD_CVE_ID);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsHotelRecommendedVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}

//	@SuppressWarnings("unchecked")
//	public static int searchIdMaxByReservation(final String cveReserva,final int cvePlataforma) throws DBDataAccessException {
//		HtsPromoHotelDao dao = getInstance();
//		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
//		String query = String.format("SELECT "+fields+" FROM %s where %s='%s' and %s = %d order by %s DESC",
//				TABLE_NAME,FIELD_USUARIO,cveReserva,FIELD_PARAM_USUARIO, cvePlataforma, FIELD_ID_SESSION);
//		try {
//			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
//			if(vResult != null && vResult.size()>0){
//				return ((List<HConPosterioresVo>)vResult).get(0).getCvePosteriores();
//			}
//			return 0;
//		}
//		catch (DataAccessException exception) {
//			throw new DBDataAccessException(exception, query);
//		}
//	}
	
//	public static boolean updateField(final long idSession, final String field, final String value) throws DBDataAccessException {
//		HtsPromoHotelDao dao = getInstance();
//		final String updateCommand = 
//			String.format("UPDATE %s SET %s = '%s' WHERE %s = %d" , 
//					TABLE_NAME, field , value, 
//					FIELD_ID_SESSION, idSession ) ;
//		
//		try {
//			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
//				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
//					PreparedStatement m_dbStatement = null;
//					logger.debug("HTSSessioesDao.update > Session:"+idSession+" UPDATE :" +updateCommand);
//					m_dbStatement = conn.prepareStatement(updateCommand);
//					return m_dbStatement;
//				}
//			}, true);
//			return (rowsAffected > 0);
//		}
//		catch (DataAccessException exception) {
//			throw new DBDataAccessException(exception, updateCommand);
//		}
//	}
	
//	public static int expireRecords() throws DBDataAccessException {
//		HtsPromoHotelDao dao = getInstance();
//		//40 minutos
//		final String updateCommand = String.format("UPDATE %s SET %s = '%s' WHERE %s = '%s' AND %s < CURRENT_TIMESTAMP - INTERVAL 40 MINUTE" , 
//					TABLE_NAME, FIELD_ESTATUS , StatusSessionEnum.EXPIRED.toString(), 
//					FIELD_ESTATUS , StatusSessionEnum.ACTIVE.toString() ,FIELD_FCH_REGISTRO ) ;
//		
//		try {
//			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
//				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
//					PreparedStatement m_dbStatement = null;
//					logger.debug("HTSSessioesDao.update Status > UPDATE :" +updateCommand);
//					m_dbStatement = conn.prepareStatement(updateCommand);
//					return m_dbStatement;
//				}
//			}, true);
//			return rowsAffected;
//		}
//		catch (DataAccessException exception) {
//			throw new DBDataAccessException(exception, updateCommand);
//		}
//	}
	
	public static boolean updateStatus(final long cvePromo, final String cveStatus) {
		HtsHotelRecommendedDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = %d", 
					TABLE_NAME, FIELD_ESTATUS , cveStatus, FIELD_CVE_ID, cvePromo ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("Update > Reserva:"+cvePromo+" " + cveStatus);
					m_dbStatement = conn.prepareStatement(updateCommand); 
					return m_dbStatement;
				}
			}, true);
			return (rowsAffected > 0);
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		return false;
	}
	
	public static boolean updateClick(final long cvePromo) {
		HtsHotelRecommendedDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = %s+1 WHERE %s = %d", 
					TABLE_NAME, FIELD_CKICS , FIELD_CKICS, FIELD_CVE_ID, cvePromo ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					m_dbStatement = conn.prepareStatement(updateCommand); 
					return m_dbStatement;
				}
			}, true);
			return (rowsAffected > 0);
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		return false;
	}
	
	
	public static boolean insertRecord(final HtsHotelRecommendedVo promo){
		String fields = BasicFunctions.concat(ALL_FIELDS_INSERT, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+")" +
				" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", TABLE_NAME);
		
		try {
			
			int rowsAffected = getInstance().getJdbcDao().doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setInt(i++, promo.getCvePlataforma());
				statement.setString(i++, promo.getNombreHotel());
				statement.setString(i++, promo.getCveHotel());
				statement.setString(i++, promo.getCvePais());
				statement.setString(i++, promo.getPaisDesc());
				statement.setString(i++, promo.getDestino());
				
				statement.setInt(i++, promo.getCategoria());
				statement.setTimestamp(i++, promo.getCheckIn() != null ? new Timestamp(promo.getCheckIn().getTime()):null);
				statement.setTimestamp(i++, promo.getCheckOut() != null ? new Timestamp(promo.getCheckOut().getTime()):null);
				
				
				statement.setTimestamp(i++, promo.getVigencia() != null ? new Timestamp(promo.getVigencia().getTime()):null);
				
				statement.setString(i++, promo.getImgHotel());
				statement.setString(i++, promo.getCadenaHotelera());
				statement.setString(i++, promo.getTipoProducto());
				statement.setInt(i++, promo.getDiasCheckinPromo());

				statement.setString(i++, promo.getEstatus());
				statement.setInt(i++, promo.getDiasEstancia());
				
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en Sessiones TH: "+exception,exception);
			return false;
		}
		
	}
	
	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HtsHotelRecommendedVo session = new HtsHotelRecommendedVo();
		
		session.setId(BasicFunctions.getLong(result, FIELD_CVE_ID, null));
		session.setCvePlataforma(BasicFunctions.getInt(result, FIELD_CVE_PLATAFORMA, null));
		session.setNombreHotel(BasicFunctions.getString(result, FIELD_NOMBRE_HOTEL, null));
		session.setCveHotel(BasicFunctions.getString(result, FIELD_CVE_HOTEL, null));
		session.setCvePais(BasicFunctions.getString(result, FIELD_CVE_PAIS, null));
		session.setPaisDesc(BasicFunctions.getString(result, FIELD_PAIS_DESC, null));
		session.setDestino(BasicFunctions.getString(result, FIELD_DESTINO, null));
		session.setCategoria(BasicFunctions.getInt(result, FIELD_NUM_CATEGORIA, 0));
		session.setCheckIn(BasicFunctions.getTimestamp(result, FIELD_CHECKIN, null));
		session.setCheckOut(BasicFunctions.getTimestamp(result, FIELD_CHECKOUT, null));
		session.setVigencia(BasicFunctions.getTimestamp(result, FIELD_VIGENCIA, null));
		
		session.setImgHotel(BasicFunctions.getString(result, FIELD_IMG_HOTEL, null));
		session.setCadenaHotelera(BasicFunctions.getString(result, FIELD_CADENA_HOTELERA, null));
		session.setTipoProducto(BasicFunctions.getString(result, FIELD_TIPO_PRODUCTO, null));
		session.setDiasCheckinPromo(BasicFunctions.getInt(result, FIELD_DIAS_CHECKIN_PROMO, 15));

		session.setEstatus(BasicFunctions.getString(result, FIELD_ESTATUS, null));
		session.setDiasEstancia(BasicFunctions.getInt(result, FIELD_DIAS_ESTANCIA, 1));
		session.setCkics(BasicFunctions.getInt(result, FIELD_CKICS, null));
		
		return session;
	}
}
