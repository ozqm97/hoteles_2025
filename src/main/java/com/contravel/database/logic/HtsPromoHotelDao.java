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
	
public class HtsPromoHotelDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( HtsPromoHotelDao.class );

	private static HtsPromoHotelDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_promo_hoteles";
	private static final String FIELD_CVE_PROMO = "CVE_PROMO";
	public static final String FIELD_CVE_PLATAFORMA = "CVE_PLATAFORMA";
	public static final String FIELD_NOMBRE_HOTEL = "NOMBRE_HOTEL";
	public static final String FIELD_CVE_HOTEL = "CVE_HOTEL";
	public static final String FIELD_CVE_PAIS = "CVE_PAIS";
	public static final String FIELD_DESTINO = "DESTINO";
	public static final String FIELD_BOOK_INI = "BOOK_INI";
	public static final String FIELD_BOOK_FIN = "BOOK_FIN";
	public static final String FIELD_NUM_CATEGORIA = "NUM_CATEGORIA";
	public static final String FIELD_CHECKIN = "CHECKIN";
	public static final String FIELD_CHECKOUT = "CHECKOUT";
	public static final String FIELD_VIGENCIA = "VIGENCIA";
	public static final String FIELD_IMG_HOTEL = "IMG_HOTEL";
	public static final String FIELD_TEXTO_PROMO = "TEXTO_PROMO";
	public static final String FIELD_PORCENTAJE_PROMO = "PORCENTAJE_PROMO";
	public static final String FIELD_TIPO_HOTEL = "TIPO_HOTEL";
	public static final String FIELD_ID_TIPO_PROMO = "ID_TIPO_PROMO";
	public static final String FIELD_DIAS_CHECKIN_PROMO = "DIAS_CHECKIN_PROMO";
	public static final String FIELD_DIAS_ESTANCIA = "DIAS_ESTANCIA";
	public static final String FIELD_ESTATUS = "ESTATUS";
	public static final String FIELD_FILA = "FILA";
	public static final String FIELD_CKICS = "CKICS";
	
	private static final String[] ALL_FIELDS = {FIELD_CVE_PROMO,FIELD_CVE_PLATAFORMA,FIELD_NOMBRE_HOTEL,FIELD_CVE_HOTEL,FIELD_CVE_PAIS,
		FIELD_DESTINO,FIELD_BOOK_INI, FIELD_BOOK_FIN, FIELD_NUM_CATEGORIA, FIELD_CHECKIN,FIELD_CHECKOUT,FIELD_VIGENCIA,FIELD_IMG_HOTEL,FIELD_TEXTO_PROMO,
		FIELD_PORCENTAJE_PROMO,FIELD_TIPO_HOTEL,FIELD_ID_TIPO_PROMO,FIELD_DIAS_CHECKIN_PROMO,FIELD_ESTATUS,FIELD_FILA, FIELD_CKICS,FIELD_DIAS_ESTANCIA};
	
	private static final String[] ALL_FIELDS_INSERT = {FIELD_CVE_PLATAFORMA,FIELD_NOMBRE_HOTEL,FIELD_CVE_HOTEL,FIELD_CVE_PAIS,
		FIELD_DESTINO,FIELD_BOOK_INI, FIELD_BOOK_FIN, FIELD_NUM_CATEGORIA, FIELD_CHECKIN,FIELD_CHECKOUT,FIELD_VIGENCIA,FIELD_IMG_HOTEL,FIELD_TEXTO_PROMO,
		FIELD_PORCENTAJE_PROMO,FIELD_TIPO_HOTEL,FIELD_ID_TIPO_PROMO,FIELD_DIAS_CHECKIN_PROMO,FIELD_ESTATUS,FIELD_FILA,FIELD_DIAS_ESTANCIA};

	private JdbcDaoSupportExt m_dao;
	
	private HtsPromoHotelDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HtsPromoHotelDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HtsPromoHotelDao)SpringApplicationContext.getBean("htsPromoHotelDao");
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
	public static List<HtsPromoHotelVo> searchAllActive() throws DBDataAccessException {
		HtsPromoHotelDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s where %s='AC' order by %s desc ",
				TABLE_NAME,FIELD_ESTATUS,FIELD_VIGENCIA, FIELD_CVE_PROMO);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsPromoHotelVo>)vResult;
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
		HtsPromoHotelDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = %d", 
					TABLE_NAME, FIELD_ESTATUS , cveStatus, FIELD_CVE_PROMO, cvePromo ) ;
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
		HtsPromoHotelDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = %s+1 WHERE %s = %d", 
					TABLE_NAME, FIELD_CKICS , FIELD_CKICS, FIELD_CVE_PROMO, cvePromo ) ;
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
	
	public static boolean insertRecord(final HtsPromoHotelVo promo){
		String fields = BasicFunctions.concat(ALL_FIELDS_INSERT, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+")" +
				" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", TABLE_NAME);
//		logger.debug("INSERT INTO "+TABLE_NAME+" for " +"idSession=" + idSession +" paramUsuario=" + paramUsuario 
//				+" numCuartos=" + numCuartos + " numAdultos=" +numAdultos	+ " numChild=" + numChild 
//				+ " edadesChild=" + edadesChild + " operacion=" +operacion);
		
		try {
			
			int rowsAffected = getInstance().getJdbcDao().doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setInt(i++, promo.getCvePlataforma());
				statement.setString(i++, promo.getNombreHotel());
				statement.setString(i++, promo.getCveHotel());
				statement.setString(i++, promo.getCvePais());
				statement.setString(i++, promo.getDestino());
				statement.setTimestamp(i++, promo.getBookIni() != null ? new Timestamp(promo.getBookIni().getTime()):null);
				statement.setTimestamp(i++, promo.getBookFin() != null ? new Timestamp(promo.getBookFin().getTime()):null);
				
				statement.setInt(i++, promo.getCategoria());
				
				statement.setTimestamp(i++, promo.getCheckIn() != null ? new Timestamp(promo.getCheckIn().getTime()):null);
				statement.setTimestamp(i++, promo.getCheckOut() != null ? new Timestamp(promo.getCheckOut().getTime()):null);
				
				statement.setTimestamp(i++, promo.getVigencia() != null ? new Timestamp(promo.getVigencia().getTime()):null);
				
				statement.setString(i++, promo.getImgHotel());
				statement.setString(i++, promo.getTextoPromo());
				statement.setString(i++, promo.getPorcentaje());
				statement.setString(i++, promo.getTipoHotel());
				statement.setInt(i++, promo.getIdTipoPromo());
				statement.setInt(i++, promo.getDiasCheckinPromo());

				statement.setString(i++, promo.getEstatus());
				statement.setInt(i++, promo.getFila());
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
		HtsPromoHotelVo session = new HtsPromoHotelVo();
		
		session.setCvePromo(BasicFunctions.getLong(result, FIELD_CVE_PROMO, null));
		session.setCvePlataforma(BasicFunctions.getInt(result, FIELD_CVE_PLATAFORMA, null));
		session.setNombreHotel(BasicFunctions.getString(result, FIELD_NOMBRE_HOTEL, null));
		session.setCveHotel(BasicFunctions.getString(result, FIELD_CVE_HOTEL, null));
		session.setCvePais(BasicFunctions.getString(result, FIELD_CVE_PAIS, null));
		session.setDestino(BasicFunctions.getString(result, FIELD_DESTINO, null));
		session.setBookIni(BasicFunctions.getTimestamp(result, FIELD_BOOK_INI, null));
		session.setBookFin(BasicFunctions.getTimestamp(result, FIELD_BOOK_FIN, null));
		session.setCategoria(BasicFunctions.getInt(result, FIELD_NUM_CATEGORIA, 0));
		session.setCheckIn(BasicFunctions.getTimestamp(result, FIELD_CHECKIN, null));
		session.setCheckOut(BasicFunctions.getTimestamp(result, FIELD_CHECKOUT, null));
		session.setVigencia(BasicFunctions.getTimestamp(result, FIELD_VIGENCIA, null));
		
		session.setImgHotel(BasicFunctions.getString(result, FIELD_IMG_HOTEL, null));
		session.setTextoPromo(BasicFunctions.getString(result, FIELD_TEXTO_PROMO, null));
		session.setPorcentaje(BasicFunctions.getString(result, FIELD_PORCENTAJE_PROMO, null));
		session.setTipoHotel(BasicFunctions.getString(result, FIELD_TIPO_HOTEL, null));
		session.setIdTipoPromo(BasicFunctions.getInt(result, FIELD_ID_TIPO_PROMO, 99));
		session.setDiasCheckinPromo(BasicFunctions.getInt(result, FIELD_DIAS_CHECKIN_PROMO, 15));
		session.setDiasEstancia(BasicFunctions.getInt(result, FIELD_DIAS_ESTANCIA, 1));
		session.setEstatus(BasicFunctions.getString(result, FIELD_ESTATUS, null));
		session.setFila(BasicFunctions.getInt(result, FIELD_FILA, null));
		session.setCkics(BasicFunctions.getInt(result, FIELD_CKICS, null));
		
		return session;
	}
}
