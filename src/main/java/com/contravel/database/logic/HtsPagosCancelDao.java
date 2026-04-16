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

public class HtsPagosCancelDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger(HtsPagosCancelDao.class);
			
	private static HtsPagosCancelDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_pagos_cancel";
	
	private static final String FIELD_ID_CANCEL = "ID_CANCEL";
	
	private static final String FIELD_PLATAFORMA = "PLATAFORMA";
	
	private static final String FIELD_REFERENCIA = "REFERENCIA";
	
	private static final String FIELD_REFERENCIA_PAGO = "REFERENCIA_PAGO";
	
	private static final String FIELD_PLAT_HOTEL = "PLAT_HOTEL";
	
	private static final String FIELD_REF_CLIENTE = "REF_CLIENTE";
	
	private static final String FIELD_PRECIO_TOTAL = "PRECIO_TOTAL";
	
	public static final String FIELD_EJECUTADO = "EJECUTADO";
	
	public static final String FIELD_REINTENTOS = "REINTENTOS";
	
	private static final String FIELD_FCH_EJECUCION = "FCH_EJECUCION";
	
	public static final String PLAT_AMEX = "AXPG";
	
	public static final String PLAT_BANCARIA = "PAYWORKS";
	
	private JdbcDaoSupportExt m_dao;
	
	private HtsPagosCancelDao(JdbcDaoSupportExt dao) throws DBDataAccessException{
		m_dao = dao;
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HtsPagosCancelDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HtsPagosCancelDao)SpringApplicationContext.getBean("instancePagosCancelDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static List<HtsPagosCancelVo> getPagosCancel(){
		HtsPagosCancelDao dao = getInstance();
		
		try {
		
			String query = "SELECT * FROM "+TABLE_NAME+" WHERE "+FIELD_EJECUTADO+" = 0 "+" AND FCH_EJECUCION < NOW()";
		
			List<?> result = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsPagosCancelVo>)result;
		} catch (Exception e) {
			logger.debug(e);
		}
		return null;
	}
	
	public static boolean insertRecord(final HtsPagosCancelVo data){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?) ", 
				TABLE_NAME,FIELD_PLATAFORMA, FIELD_REFERENCIA, FIELD_REFERENCIA_PAGO,FIELD_PLAT_HOTEL,FIELD_REF_CLIENTE, FIELD_FCH_EJECUCION, FIELD_PRECIO_TOTAL);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "+data);
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=0;
				statement.setString(++i, data.getPlataforma());
				statement.setString(++i, data.getReferencia());
				statement.setString(++i, data.getReferenciaPago());
				statement.setInt(++i, data.getPlatHotel());
				statement.setString(++i, data.getRefCliente());
				statement.setTimestamp(++i, new Timestamp(data.getFchEjecucion().getTime()));
				statement.setDouble(++i, data.getPrecioTotal());
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Exception exception) {
			logger.error("Exception al insertar: "+exception.getMessage());
			return false;
		}
	}
	
	public static boolean updateField(final int idUpdate, final String field, final String value) throws DBDataAccessException {
		HtsPagosCancelDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = %s", 
					TABLE_NAME, field , value, FIELD_ID_CANCEL, idUpdate ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("HtsPagosCancelDao.update > ID:"+idUpdate+" " +field+"="+ value);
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
	
	@Override
	public Object mapRow(ResultSet result, int arg1) throws SQLException {
		
		HtsPagosCancelVo paises = new HtsPagosCancelVo();
		paises.setIdCancel(BasicFunctions.getInt(result, FIELD_ID_CANCEL, null));
		paises.setPlataforma(BasicFunctions.getString(result, FIELD_PLATAFORMA, null));
		paises.setPlatHotel(BasicFunctions.getInt(result, FIELD_PLAT_HOTEL, null));
		paises.setEjecutado(BasicFunctions.getInt(result, FIELD_EJECUTADO, null));
		paises.setReintentos(BasicFunctions.getInt(result, FIELD_REINTENTOS, null));
		paises.setFchEjecucion(BasicFunctions.getTimestamp(result, FIELD_FCH_EJECUCION, null));
		paises.setPrecioTotal(BasicFunctions.getDouble(result, FIELD_PRECIO_TOTAL, null));
		paises.setRefCliente(BasicFunctions.getString(result, FIELD_REF_CLIENTE, null));
		paises.setReferencia(BasicFunctions.getString(result, FIELD_REFERENCIA, null));
		paises.setReferenciaPago(BasicFunctions.getString(result, FIELD_REFERENCIA_PAGO, null));
		
		
		return paises;
	}

	
}
