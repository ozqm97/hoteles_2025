package com.contravel.database.firmas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
import com.contravel.utils.BasicFunctions;
	
public class DconAgenciaDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( DconAgenciaDao.class );

	private static DconAgenciaDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "dcon_agencias";
	private static final String FIELD_AGENCIA_ID = "AGENCIA_ID";
	public static final String FIELD_NUM_CLIENTE = "NUM_CLIENTE";
	public static final String FIELD_NOM_AGENCIA = "NOM_AGENCIA";
	public static final String FIELD_FCH_INGRESO = "FCH_INGRESO";
	public static final String FIELD_FCH_BAJA = "FCH_BAJA";
	public static final String FIELD_ESQUEMA_ID = "ESQUEMA_ID";
	private static final String FIELD_ESTATUS = "ESTATUS";
	public static final String FIELD_EJECUTIVO_ID = "EJECUTIVO_ID";
	public static final String FIELD_OLD_EJECUTIVO_ID = "EJECUTIVO_ANT";
	public static final String FIELD_LIMITE_CONTADO = "LIMITE_CONTADO";
	public static final String FIELD_LIMITE_TC = "LIMITE_TC";
	public static final String FIELD_FIANZA = "FIANZA";
	public static final String FIELD_APORTACION = "APORTACION";
	public static final String FIELD_GLOBALIZADOR = "GLOBALIZADOR";
	//public static final String FIELD_MEMEBRESIA = "MEMBRESIA";
	//public static final String FIELD_PAGO_MEMBRESIA = "PAGO_MEMBRESIA";
	public static final String FIELD_MONTO = "MONTO";
	public static final String FIELD_GARANTIA = "GARANTIA";
	
	public static final String FIELD_EXPIRA_GARANTIA = "EXPIRA_GARANTIA";
	
	//datos de cata_ejecutivo
	private static final String FIELD_NOMBRE = "NOMBRE";
	
	//datos de info_fiscal
	private static final String FIELD_ESTADO = "ESTADO";
	private static final String FIELD_CIUDAD = "CIUDAD";
	
	private JdbcDaoSupportExt m_dao;
	
	private DconAgenciaDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static DconAgenciaDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (DconAgenciaDao)SpringApplicationContext.getBean("agenciasDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static List<DconAgenciaVo> searchLikeClient(String client) throws DBDataAccessException {
		DconAgenciaDao dao = getInstance();
		String query = "SELECT AGENCIA_ID,NUM_CLIENTE,NOM_AGENCIA,ESTATUS,EJECUTIVO_ID FROM "+TABLE_NAME+" WHERE estatus = 'ACTIVA' and "+FIELD_NUM_CLIENTE+" LIKE '%"+client+"%'";
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<DconAgenciaVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<DconAgenciaVo> searchLikeClientFirmas(String client) throws DBDataAccessException {
		DconAgenciaDao dao = getInstance();
		String query = "SELECT AGENCIA_ID,a.NUM_CLIENTE,NOM_AGENCIA,ESTATUS FROM "+TABLE_NAME+" a "
				+ " inner join DCON_FIRMAS_EXPEDIENTE f on a.num_cliente = f.num_cliente  WHERE a.estatus = 'ACTIVA' and "
				+ "a."+FIELD_NUM_CLIENTE+" LIKE '%"+client+"%' and f.tipo_tarjeta <> 'Sin firma' group by a.num_cliente";
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<DconAgenciaVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<DconAgenciaVo> searchLikeClientActive(String client) throws DBDataAccessException {
		DconAgenciaDao dao = getInstance();
		String query = "SELECT AGENCIA_ID,NUM_CLIENTE,NOM_AGENCIA,ESTATUS FROM "+TABLE_NAME+" WHERE "+FIELD_ESTATUS+" = 'ACTIVA' AND "+FIELD_NUM_CLIENTE+" LIKE '%"+client+"%'";
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<DconAgenciaVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}

	@SuppressWarnings("unchecked")
	public static List<DconAgenciaVo> searchAll() throws DBDataAccessException {
		DconAgenciaDao dao = getInstance();
		String query = String.format("SELECT ag.*,ej.*,i.%s,i.%s FROM %s ag inner join cata_ejecutivo ej on ag.EJECUTIVO_ID = ej.EJECUTIVO_ID "
				+ "LEFT OUTER JOIN dcon_info_fiscal_agencia i on ag.NUM_CLIENTE = i.NUM_CLIENTE ORDER BY ag."+FIELD_NUM_CLIENTE+" DESC", FIELD_ESTADO, FIELD_CIUDAD, TABLE_NAME);
		//System.out.println(query);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<DconAgenciaVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<DconAgenciaVo> searchAllActive() throws DBDataAccessException {
		DconAgenciaDao dao = getInstance();
		String query = String.format("SELECT * FROM %s ag inner join cata_ejecutivo ej on ag.EJECUTIVO_ID = ej.EJECUTIVO_ID" +
				" WHERE %s='%s' ORDER BY ag."+FIELD_EJECUTIVO_ID+", %s",TABLE_NAME, FIELD_ESTATUS, "ACTIVA","DATE_FORMAT(ag.FCH_INGRESO,'%m/%d')");
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<DconAgenciaVo>)vResult;
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}

	@SuppressWarnings("unchecked")
	public static DconAgenciaVo searchByFieldActive(String field, String value) {
		DconAgenciaDao dao = getInstance();
		String query = String.format("SELECT * FROM %s WHERE %s='%s' AND %s='%s'",TABLE_NAME, field, value, FIELD_ESTATUS,"ACTIVA");
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return ((List<DconAgenciaVo>)vResult).get(0);
			}else{
				return null;
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();
			return null;
		}
	}
	
	@SuppressWarnings("unchecked")
	public static DconAgenciaVo searchByField(String field, String value) {
		DconAgenciaDao dao = getInstance();
		String query = String.format("SELECT * FROM %s WHERE %s='%s'",TABLE_NAME, field, value);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return ((List<DconAgenciaVo>)vResult).get(0);
			}else{
				return null;
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();
			return null;
		}
	}

	
	public static boolean insertRecord(final String numCliente, final String nomAgencia, final Date fchIngreso, final String esquema,
				final String estatus, final String ejecutivo, final Double limiteContado, final Double limiteTC, final Double fianza, final Double aportacion, final String globalizador,
				final Double monto, final String garantia){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ? , ?, ?, ?, ?) ", 
				TABLE_NAME, FIELD_NUM_CLIENTE, FIELD_NOM_AGENCIA, FIELD_FCH_INGRESO , FIELD_ESQUEMA_ID, FIELD_ESTATUS, FIELD_EJECUTIVO_ID, FIELD_LIMITE_CONTADO,
				FIELD_LIMITE_TC, FIELD_FIANZA, 	FIELD_APORTACION,FIELD_GLOBALIZADOR, FIELD_MONTO,FIELD_GARANTIA);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + updateCommand);
		DconAgenciaDao dao = getInstance();
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, numCliente);
					statement.setString(i++, nomAgencia);
					statement.setTimestamp(i++, fchIngreso == null? null: new Timestamp(fchIngreso.getTime()));
					statement.setString(i++, esquema);
					statement.setString(i++, estatus);

					
					statement.setString(i++, ejecutivo);
					statement.setDouble(i++, limiteContado);
					statement.setDouble(i++, limiteTC);
					statement.setDouble(i++, fianza);
					statement.setDouble(i++, aportacion);
					statement.setString(i++, globalizador);
					
					if(monto == null){
						statement.setString(i++, null);
					}else{
						statement.setDouble(i++, monto);
					}
					statement.setString(i++, garantia);
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en DconAgenciaDao: "+exception,exception);
			return false;
		}
	}
	
	public static boolean insertRecord(final DconAgenciaVo agencia, final String ejecutivo){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ? , ?, ?, ?, ?, ?) ", 
				TABLE_NAME, FIELD_NUM_CLIENTE, FIELD_NOM_AGENCIA, FIELD_FCH_INGRESO , FIELD_ESQUEMA_ID, FIELD_ESTATUS, FIELD_EJECUTIVO_ID, FIELD_LIMITE_CONTADO,
				FIELD_LIMITE_TC, FIELD_FIANZA, 	FIELD_APORTACION,FIELD_GLOBALIZADOR, FIELD_MONTO,FIELD_GARANTIA, FIELD_EXPIRA_GARANTIA);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + updateCommand);
		DconAgenciaDao dao = getInstance();
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, agencia.getNumCliente());
					statement.setString(i++, agencia.getNombreAgencia());
					statement.setTimestamp(i++, agencia.getFechaIngreso() == null? null: new Timestamp(agencia.getFechaIngreso().getTime()));
					statement.setString(i++, agencia.getEsquema());
					statement.setString(i++, agencia.getEstatus());
	
					
					statement.setString(i++, ejecutivo);
					statement.setDouble(i++, agencia.getLimiteContado());
					statement.setDouble(i++, agencia.getLimiteTC());
					statement.setDouble(i++, agencia.getFianza());
					statement.setDouble(i++, agencia.getAportacion());
					statement.setString(i++, agencia.getGlobalizadorNew());
					
					if(agencia.getMonto() == null){
						statement.setString(i++, null);
					}else{
						statement.setDouble(i++, agencia.getMonto());
					}
					statement.setString(i++, agencia.getGarantia());
					statement.setTimestamp(i++, agencia.getExpiraGarantia() != null? new Timestamp(agencia.getExpiraGarantia().getTime()): null);
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en DconAgenciaDao: "+exception,exception);
			return false;
		}
	}
	
	
	public static boolean updateRecord(final String numCliente, final String nomAgencia, final Date fchIngreso, final Date fechaBaja, final String esquema,
			final String estatus, final String ejecutivo, final Double limiteContado, final Double limiteTC, final Double fianza, final Double aportacion, 
			final String globalizador, final Double monto, final String garantia){
		final String updateCommand = String.format("UPDATE %s  SET %s=?, %s=?, %s=?, %s=?, %s=?, %s=?, %s=? , %s=?, %s=?, %s=?, %s=?, %s=?, %s=? WHERE %s=? ",
			TABLE_NAME, FIELD_NOM_AGENCIA, FIELD_FCH_INGRESO , FIELD_FCH_BAJA, FIELD_ESQUEMA_ID, FIELD_ESTATUS, FIELD_EJECUTIVO_ID, FIELD_LIMITE_CONTADO,
			FIELD_LIMITE_TC, FIELD_FIANZA, FIELD_APORTACION,FIELD_GLOBALIZADOR, FIELD_MONTO, FIELD_GARANTIA, FIELD_NUM_CLIENTE);
		logger.debug(updateCommand);
		DconAgenciaDao dao = getInstance();
		try {
			
			logger.debug("DAO: "+dao+" :"+numCliente +" - "+ nomAgencia+" - "+   fchIngreso+" - "+  fechaBaja+" - "+  esquema+" - "+  estatus+" - "+ 
			ejecutivo+" - "+  limiteContado+" - "+ limiteTC+" - "+  fianza+" - "+ aportacion+" - "+ globalizador+" - "+ 
			monto+" - "+  garantia);
			
			//logger.debug(dao.getJdbcDao());
			
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, nomAgencia);
					statement.setTimestamp(i++, fchIngreso == null? null: new Timestamp(fchIngreso.getTime()));
					statement.setTimestamp(i++, fechaBaja == null? null: new Timestamp(fechaBaja.getTime()));
					statement.setString(i++, esquema);
					statement.setString(i++, estatus);
					
					statement.setString(i++, ejecutivo);
					statement.setDouble(i++, limiteContado);
					statement.setDouble(i++, limiteTC);
					statement.setDouble(i++, fianza);
					statement.setDouble(i++, aportacion);
					statement.setString(i++, globalizador);
					if(monto == null){
						statement.setString(i++, null);
					}else{
						statement.setDouble(i++, monto);
					}
						
					statement.setString(i++, garantia);

					statement.setString(i++, numCliente);
					
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en DconAgenciaDao: "+exception,exception);
			return false;
		}
	}
	
	public static boolean updateRecord(final DconAgenciaVo agencia, final String ejecutivo){
		final String updateCommand = String.format("UPDATE %s  SET %s=?, %s=?, %s=?, %s=?, %s=?, %s=?, %s=? , %s=?, %s=?, %s=?, %s=?, %s=?, %s=?, %s=? WHERE %s=? ",
			TABLE_NAME, FIELD_NOM_AGENCIA, FIELD_FCH_INGRESO , FIELD_FCH_BAJA, FIELD_ESQUEMA_ID, FIELD_ESTATUS, FIELD_EJECUTIVO_ID, FIELD_LIMITE_CONTADO,
			FIELD_LIMITE_TC, FIELD_FIANZA, FIELD_APORTACION,FIELD_GLOBALIZADOR, FIELD_MONTO, FIELD_GARANTIA, FIELD_EXPIRA_GARANTIA ,FIELD_NUM_CLIENTE);
		logger.debug(updateCommand);
		DconAgenciaDao dao = getInstance();
		try {
			
//			logger.debug("DAO: "+dao+" :"+numCliente +" - "+ nomAgencia+" - "+   fchIngreso+" - "+  fechaBaja+" - "+  esquema+" - "+  estatus+" - "+ 
//			ejecutivo+" - "+  limiteContado+" - "+ limiteTC+" - "+  fianza+" - "+ aportacion+" - "+ globalizador+" - "+ 
//			monto+" - "+  garantia);
			
			//logger.debug(dao.getJdbcDao());
			
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, agencia.getNombreAgencia());
					statement.setTimestamp(i++, agencia.getFechaIngreso() == null? null: new Timestamp(agencia.getFechaIngreso().getTime()));
					statement.setTimestamp(i++, agencia.getFechaBaja() == null? null: new Timestamp(agencia.getFechaBaja().getTime()));
					statement.setString(i++, agencia.getEsquema());
					statement.setString(i++, agencia.getEstatus());
					
					statement.setString(i++, ejecutivo);
					statement.setDouble(i++, agencia.getLimiteContado());
					statement.setDouble(i++, agencia.getLimiteTC());
					statement.setDouble(i++, agencia.getFianza());
					statement.setDouble(i++, agencia.getAportacion());
					statement.setString(i++, agencia.getGlobalizadorNew());
					if(agencia.getMonto() == null){
						statement.setString(i++, null);
					}else{
						statement.setDouble(i++, agencia.getMonto());
					}
						
					statement.setString(i++, agencia.getGarantia());

					statement.setTimestamp(i++, agencia.getExpiraGarantia() != null? new Timestamp(agencia.getExpiraGarantia().getTime()): null);
					
					statement.setString(i++, agencia.getNumCliente());
					
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en DconAgenciaDao: "+exception,exception);
			return false;
		}
	}


	
	public static boolean updateField(final int agenciaId,final String field, final String value){
		final String updateCommand = String.format("UPDATE %s SET %s=? WHERE %s=? ",
			TABLE_NAME,field, FIELD_AGENCIA_ID);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + updateCommand);
		DconAgenciaDao dao = getInstance();
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, value);
					statement.setInt(i++, agenciaId);
					
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al actualizar datos: "+exception,exception);
			return false;
		}
	}
	
//	public static boolean deleteAll() {
//		String deleteCommand = " DELETE FROM " + NAME_TABLE;
//		int response = 0;
//		logger.debug(deleteCommand);
//		HTSPaisesDao dao = getInstance();
//		synchronized(dao){
//			try {
//				response = dao.getJdbcDao().doUpdate(deleteCommand, false);
//				logger.info("Deleted " + response + " rows from "+NAME_TABLE+" by cleaning thread");
//			} catch (Throwable e) {
//				logger.error(e);
//				throw new RuntimeException(" Intentando borrar Paises", e);
//			}
//			return response > 0;
//		}
//	}
	
	public static boolean deleteForId(final Integer id) {
		String deleteCommand = " DELETE FROM " + TABLE_NAME + " WHERE "+FIELD_AGENCIA_ID+" = "+id;
		int response = 0;
		logger.debug(deleteCommand);
		DconAgenciaDao dao = getInstance();
		synchronized(dao){
			try {
				response = dao.getJdbcDao().doUpdate(deleteCommand, false);
				logger.info("Deleted " + response + " rows from "+TABLE_NAME+" where "+FIELD_AGENCIA_ID+" = "+id);
			} catch (Throwable e) {
				logger.error(e);
				return false;
			}
			return response > 0;
		}
	}
	

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		DconAgenciaVo firmas = new DconAgenciaVo();
		
		firmas.setAgenciaId( BasicFunctions.getInt(result, FIELD_AGENCIA_ID, null));
		String numCliente = BasicFunctions.getString(result, FIELD_NUM_CLIENTE, null);
		if(numCliente!=null && !numCliente.isEmpty() && numCliente.length() > 5 ){
			firmas.setNumClienteStr(numCliente.substring(0, 3)+"-"+numCliente.substring(3));
		}
		firmas.setNumCliente( BasicFunctions.getString(result, FIELD_NUM_CLIENTE, null));
		firmas.setNombreAgencia( BasicFunctions.getString(result, FIELD_NOM_AGENCIA, null));
		firmas.setFechaIngreso( BasicFunctions.getTimestamp(result, FIELD_FCH_INGRESO, null));
		firmas.setFechaBaja(BasicFunctions.getTimestamp(result, FIELD_FCH_BAJA, null));
		firmas.setEsquema( BasicFunctions.getString(result, FIELD_ESQUEMA_ID, null));
		firmas.setEstatus( BasicFunctions.getString(result, FIELD_ESTATUS, null));
		firmas.setEjecutivoId( BasicFunctions.getString(result, FIELD_EJECUTIVO_ID, null));
		firmas.setOldEjecutivoId( BasicFunctions.getString(result, FIELD_OLD_EJECUTIVO_ID, null));
		
		firmas.setLimiteContado( BasicFunctions.getDouble(result, FIELD_LIMITE_CONTADO, 0.0));

		firmas.setGarantia(BasicFunctions.getString(result, FIELD_GARANTIA, null));
		firmas.setMonto(BasicFunctions.getDouble(result, FIELD_MONTO, 0.0));
		firmas.setExpiraGarantia( BasicFunctions.getTimestamp(result, FIELD_EXPIRA_GARANTIA, null));
		firmas.setLimiteTC(BasicFunctions.getDouble(result, FIELD_LIMITE_TC, 0.0));
		firmas.setFianza(BasicFunctions.getDouble(result, FIELD_FIANZA, 0.0));
		firmas.setAportacion( BasicFunctions.getDouble(result, FIELD_APORTACION, 0.0));
		firmas.setNombreAgente(BasicFunctions.getString(result, FIELD_NOMBRE, null));
		if(firmas.getOldEjecutivoId()!=null && "FH".equals(firmas.getOldEjecutivoId())){
			//firmas.setNombreAgencia(firmas.getNombreAgencia()+" **");
		}
		firmas.setGlobalizadorNew(BasicFunctions.getString(result, FIELD_GLOBALIZADOR, null));

		firmas.setEstado(BasicFunctions.getStringNoNull(result, FIELD_ESTADO, ""));
		firmas.setCiudad(BasicFunctions.getStringNoNull(result, FIELD_CIUDAD, ""));
		
		return firmas;
	}
}
