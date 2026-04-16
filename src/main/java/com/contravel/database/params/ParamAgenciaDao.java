package com.contravel.database.params;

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

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class ParamAgenciaDao implements RowMapper{
	
	public static final Logger logger = Logger.getLogger(ParamAgenciaDao.class);
	
	private static ParamAgenciaDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_param_agencia";
	private static final String FIELD_PARAM_ID = "PARAM_ID";
	private static final String FIELD_CVE_AGENCIA = "CVE_AGENCIA";
	public static final String FIELD_COMISION = "COMISION";
	private static final String FIELD_FCH_ACTUALIZACION = "FCH_ACTUALIZACION";
	private static final String FIELD_CARGO_BANCARIO_DESCUENTA = "CARGO_BANCARIO_DESCUENTA";
	private static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	
	private static final String[] FIELDS_INSERT = {
		FIELD_CVE_AGENCIA, FIELD_COMISION, FIELD_CARGO_BANCARIO_DESCUENTA
	};

	private JdbcDaoSupportExt m_dao;
	
	private ParamAgenciaDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static ParamAgenciaDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (ParamAgenciaDao)SpringApplicationContext.getBean("paramAgenciaDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	public static Double getComisionAgencia(String agencia) {
		
		try {
			String query = "select "+FIELD_COMISION+" from "+TABLE_NAME+"  where "+FIELD_CVE_AGENCIA+"='"+agencia+"'";
			
			JdbcDaoSupportExt dao = getInstance().getJdbcDao();
			Double ticket = (Double)dao.doQuery(query,
					new ResultSetExtractor() {
						public Object extractData(ResultSet set) throws SQLException, DataAccessException {
							if (set == null || !set.next()) {
								//throw new SQLException("SEQUENCE " + secuence+" not found");
								return null;
							}
							return new Double(set.getDouble(1));
						}
					}, false);
			
			return ticket;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	public static ParamAgenciaVo getRecord(String agencia) {
		
		try {
			String query = "select * from "+TABLE_NAME+"  where "+FIELD_CVE_AGENCIA+"='"+agencia+"'";
			
			JdbcDaoSupportExt dao = getInstance().getJdbcDao();
			List<?> vResult = dao.doQuery(query, getInstance(), false);
			if(vResult!= null && !vResult.isEmpty()){
				return (ParamAgenciaVo)vResult.get(0);
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	public static Double getComisionUsuario(String usuario) {
		
		try {
			//String query = "select "+FIELD_COMISION+" from "+TABLE_NAME+"  where "+FIELD_CVE_AGENCIA+"='"+agencia+"'";
			
			String query = "select a.COMISION from hcon_usuarios_iris u inner join hts_param_agencia a on u.CODIGO_AGENCIA = a.CVE_AGENCIA where u.CVE_USUARIO = '"+usuario+"'";
			
			JdbcDaoSupportExt dao = getInstance().getJdbcDao();
			Double ticket = (Double)dao.doQuery(query,
					new ResultSetExtractor() {
						public Object extractData(ResultSet set) throws SQLException, DataAccessException {
							if (set == null || !set.next()) {
								//throw new SQLException("SEQUENCE " + secuence+" not found");
								return null;
							}
							return new Double(set.getDouble(1));
						}
					}, false);
			
			return ticket;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	public static boolean updateParam(final String cveAgencia, final Double comision) {
		ParamAgenciaDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = %f WHERE %s = '%s'", TABLE_NAME, FIELD_COMISION , comision, FIELD_CVE_AGENCIA, cveAgencia ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("Update > Comentarios:"+cveAgencia+" " + comision);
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
	
	public static boolean updateParamBancario(final String cveAgencia, final int valor) {
		ParamAgenciaDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = %d WHERE %s = '%s'", TABLE_NAME, FIELD_CARGO_BANCARIO_DESCUENTA , valor, FIELD_CVE_AGENCIA, cveAgencia ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("Update > Cargo Bancario:"+cveAgencia+" " + valor);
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
	
	
	public static boolean insertRecord(final ParamAgenciaVo paramsVo){
		String fields = BasicFunctions.concat(FIELDS_INSERT, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?) ", TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + paramsVo);

		try {
			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, paramsVo.getCveAgencia());
					statement.setString(i++, paramsVo.getComision());
					statement.setInt(i++, paramsVo.getCargoBancarioDecComisiones());
					//statement.setTimestamp(i++,ratingVo.getFchRegistro() !=null ? new Timestamp(ratingVo.getFchRegistro().getTime()):null);
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Exception exception) {
			logger.error("Exception al escribir en parametros agencia: "+exception,exception);
			exception.printStackTrace();
			return false;
		}
		
	}
	
	public static boolean deleteAgencia(final String cveAgencia) {
		String deleteCommand = " DELETE FROM " + TABLE_NAME + " WHERE "+FIELD_CVE_AGENCIA+" = '"+cveAgencia+"'";
		int response = 0;
		logger.debug(deleteCommand);
		ParamAgenciaDao dao = getInstance();
		synchronized(dao){
			try {
				response = dao.getJdbcDao().doUpdate(deleteCommand, false);
				logger.info("Deleted " + response + " rows from "+TABLE_NAME+" where "+FIELD_CVE_AGENCIA+" = "+cveAgencia);
			} catch (Throwable e) {
				logger.error(e);
				return false;
			}
			return response > 0;
		}
	}
	
	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		ParamAgenciaVo dato = new ParamAgenciaVo();
		
		dato.setParamId(BasicFunctions.getInt(result, FIELD_PARAM_ID, null));
		dato.setCveAgencia(BasicFunctions.getString(result, FIELD_CVE_AGENCIA, null));
		dato.setComision(BasicFunctions.getString(result, FIELD_COMISION, null));
		dato.setCargoBancarioDecComisiones(BasicFunctions.getInt(result, FIELD_CARGO_BANCARIO_DESCUENTA, 0));
		dato.setFchActualizacion(BasicFunctions.getTimestamp(result, FIELD_FCH_ACTUALIZACION, null));
		dato.setFchRegistro(BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null));
		
		return dato;
	}
	
}


