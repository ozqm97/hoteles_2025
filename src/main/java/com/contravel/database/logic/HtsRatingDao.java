package com.contravel.database.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.database.logic.config.HtsComentariosVo;
import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class HtsRatingDao implements RowMapper{
	
	public static final Logger logger = Logger.getLogger(HtsRatingDao.class);
	
	private static HtsRatingDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_ratings";
	private static final String FIELD_ID_RATING = "ID_RATING";
	public static final String FIELD_CVE_AGENCIA = "CVE_AGENCIA";
	public static final String FIELD_USUARIO = "USUARIO";
	public static final String FIELD_ESTATUS = "ESTATUS";
	public static final String FIELD_PUNTOS = "PUNTOS";
	public static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	
	private static final String[] FIELDS_INSERT = {
		FIELD_CVE_AGENCIA, FIELD_USUARIO, FIELD_ESTATUS, FIELD_PUNTOS
	};

	private JdbcDaoSupportExt m_dao;
	
	private HtsRatingDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HtsRatingDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HtsRatingDao)SpringApplicationContext.getBean("htsRatingDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	public static int getNumRecords() {
		
		//Chronometer chrono = new Chronometer();
		//System.out.println("Inicia consulta de novedades");
		try {
			//String vigencia = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "yyyy-MM-dd");
			String query = String.format("SELECT count(*) FROM %s where %s = 'NUEVO' order by %s desc", TABLE_NAME,  FIELD_ESTATUS, FIELD_ID_RATING);
			
			JdbcDaoSupportExt dao = getInstance().getJdbcDao();
			Integer ticket = (Integer)dao.doQuery(query,
					new ResultSetExtractor() {
						public Object extractData(ResultSet set) throws SQLException, DataAccessException {
							if (set == null || !set.next()) {
								//throw new SQLException("SEQUENCE " + secuence+" not found");
								return 0l;
							}
							return new Integer(set.getInt(1));
						}
					}, false);
			
			//System.out.println("Fin consulta de Comentarios:"+(chrono.getTimeInMillis()/1000)+" seg");
			if (ticket > 0)
				return ticket;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return 0;
	}
	
	public static double getRating() {
		
		//Chronometer chrono = new Chronometer();
		//System.out.println("Inicia consulta de novedades");
		try {
			//String vigencia = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "yyyy-MM-dd");
			String query = "select FORMAT(sum(r.PUNTOS)/count(r.PUNTOS),2) from hts_ratings r where r.ESTATUS = 'ACTIVO'";
			
			JdbcDaoSupportExt dao = getInstance().getJdbcDao();
			Double ticket = (Double)dao.doQuery(query,
					new ResultSetExtractor() {
						public Object extractData(ResultSet set) throws SQLException, DataAccessException {
							if (set == null || !set.next()) {
								//throw new SQLException("SEQUENCE " + secuence+" not found");
								return 0l;
							}
							return new Double(set.getDouble(1));
						}
					}, false);
			
			//System.out.println("Fin consulta de Comentarios:"+(chrono.getTimeInMillis()/1000)+" seg");
			if (ticket > 0)
				return ticket;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return 0;
	}
	
	public static double getRatingAdjust() {
		
		//Chronometer chrono = new Chronometer();
		//System.out.println("Inicia consulta de novedades");
		try {
			//String vigencia = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "yyyy-MM-dd");
			String query = "select sum(r.PUNTOS)/count(r.PUNTOS) from hts_ratings r where r.ESTATUS = 'ACTIVO' AND r.PUNTOS > 1";
			
			JdbcDaoSupportExt dao = getInstance().getJdbcDao();
			Double ticket = (Double)dao.doQuery(query,
					new ResultSetExtractor() {
						public Object extractData(ResultSet set) throws SQLException, DataAccessException {
							if (set == null || !set.next()) {
								//throw new SQLException("SEQUENCE " + secuence+" not found");
								return 0l;
							}
							return new Double(set.getDouble(1));
						}
					}, false);
			
			//System.out.println("Fin consulta de Comentarios:"+(chrono.getTimeInMillis()/1000)+" seg");
			if (ticket > 0)
				return ticket;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return 0;
	}
	
	
	@SuppressWarnings("unchecked")
	public static List<HtsComentariosVo> searchAll() {
		HtsRatingDao dao = getInstance();
		try {	
			String query = String.format("SELECT * FROM %s where %s = 'ACTIVO' order by %s desc,%s,%s", TABLE_NAME,  FIELD_ESTATUS, FIELD_ID_RATING);
			
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsComentariosVo>)vResult;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	public static boolean updateStatus(final Integer idComment, final String cveStatus) {
		HtsRatingDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = %d", 
					TABLE_NAME, FIELD_ESTATUS , cveStatus, FIELD_ID_RATING, idComment ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("Update > Comentarios:"+idComment+" " + cveStatus);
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
	
	
	public static boolean insertRecord(final HtsRatingVo ratingVo){
		String fields = BasicFunctions.concat(FIELDS_INSERT, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?) ", 
				TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + ratingVo);

		try {
			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, ratingVo.getCveAgencia());
					statement.setString(i++, ratingVo.getUsuario());
					statement.setString(i++, ratingVo.getEstatus());
					statement.setInt(i++, ratingVo.getPuntos());
					//statement.setTimestamp(i++,ratingVo.getFchRegistro() !=null ? new Timestamp(ratingVo.getFchRegistro().getTime()):null);
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Exception exception) {
			logger.error("Exception al escribir en novedades: "+exception,exception);
			exception.printStackTrace();
			return false;
		}
		
	}
	
	
	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HtsRatingVo dato = new HtsRatingVo();
		
		dato.setIdRating(BasicFunctions.getInt(result, FIELD_ID_RATING, null));
		dato.setCveAgencia(BasicFunctions.getString(result, FIELD_CVE_AGENCIA, null));
		dato.setUsuario(BasicFunctions.getString(result, FIELD_USUARIO, null));
		dato.setEstatus(BasicFunctions.getString(result, FIELD_ESTATUS, null));
				
		dato.setPuntos(BasicFunctions.getInt(result, FIELD_PUNTOS, null));
		dato.setFchRegistro(BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null));
		
		return dato;
	}
	
}


