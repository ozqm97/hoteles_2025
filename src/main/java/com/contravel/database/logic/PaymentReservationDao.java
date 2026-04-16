package com.contravel.database.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.PreparedStatementCreator;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class PaymentReservationDao {

	public static final Logger logger = Logger.getLogger( PaymentReservationDao.class );

	private static PaymentReservationDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_pagos_reservaciones";
	
	private static final String FIELD_PAYMENT_TYPE = "PAYMENT_TYPE";
	private static final String FIELD_CLAVE_RESERVA = "CLAVE_RESERVA";
	private static final String FIELD_PLATAFORMA = "PLATAFORMA";
	private static final String FIELD_PRECIO_NETO = "PRECIO_NETO";
	private static final String FIELD_PRECIO_AGENCIA = "PRECIO_AGENCIA";
	private static final String FIELD_PRECIO_PUBLICO = "PRECIO_PUBLICO";
	private static final String FIELD_CARGO_BANCARIO = "CARGO_BANCARIO";
	private static final String FIELD_PROPIETARIO_TARJETA = "PROPIETARIO_TARJETA"; 
	private static final String FIELD_UTILIDAD_CONTRAVEL = "UTILIDAD_CONTRAVEL";
	
	private JdbcDaoSupportExt m_dao;
	
	private PaymentReservationDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static PaymentReservationDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (PaymentReservationDao)SpringApplicationContext.getBean("instancePaymentReservationDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	public static boolean insertReservation(PaymentReservationVo reservation){
		final String updateCommand = String.format("INSERT INTO  %s  (%s, %s, %s,  %s, %s, %s, %s, %s, %s) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
				TABLE_NAME,FIELD_PAYMENT_TYPE,FIELD_CLAVE_RESERVA,FIELD_PLATAFORMA,FIELD_PRECIO_NETO,FIELD_PRECIO_AGENCIA,FIELD_PRECIO_PUBLICO,
				FIELD_CARGO_BANCARIO,FIELD_PROPIETARIO_TARJETA,FIELD_UTILIDAD_CONTRAVEL);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + updateCommand);
		
		try {
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=0;
					statement.setString(++i, reservation.getPaymentType());
					statement.setString(++i, reservation.getClaveReserv());
					statement.setInt(++i, reservation.getPlatform());
					statement.setDouble(++i, reservation.getNetPrice());
					statement.setDouble(++i, reservation.getAgentPrice());
					statement.setDouble(++i, reservation.getPublicPrice());
					statement.setDouble(++i, reservation.getBankCharge());
					statement.setString(++i, reservation.getPropietarioTarjeta());
					statement.setDouble(++i, reservation.getUtilityContravel());
					
					return statement;
				}
			}, true);
					
			return (rowsAffected > 0);
		} catch (Throwable exception) {
			logger.error("Exception al escribir en usuarios: "+exception,exception);
			return false;
		}
	}
}
