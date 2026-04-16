package com.contravel.database.firmas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.data.app.PaymentData;
import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class FirmasDatosTitularDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( FirmasDatosTitularDao.class );

	private static FirmasDatosTitularDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "tbl_agencia_datos_titular";
	public static final String FIELD_DATOS_ID = "DATOS_ID";
	public static final String FIELD_FIRMAS_ID = "FIRMAS_ID";
	public static final String FIELD_NUM_CLIENTE = "NUM_CLIENTE";
	public static final String FIELD_NOMBRE = "NOMBRE";
	public static final String FIELD_APELLIDOS = "APELLIDOS";
	public static final String FIELD_CALLE = "CALLE";
	public static final String FIELD_NUMERO_CALLE = "NUMERO_CALLE";
	public static final String FIELD_COLONIA = "COLONIA";
	public static final String FIELD_DELEGACION = "DELEGACION";
	public static final String FIELD_CIUDAD = "CIUDAD";
	public static final String FIELD_ESTADO = "ESTADO";
	public static final String FIELD_PAIS = "PAIS";
	public static final String FIELD_TELEFONO = "TELEFONO";
	public static final String FIELD_CODIGO_POSTAL = "CODIGO_POSTAL";
	public static final String FIELD_EMAIL = "EMAIL";
	
	
	private static final String[] ALL_FIELDS = {FIELD_FIRMAS_ID, FIELD_NUM_CLIENTE, FIELD_NOMBRE, FIELD_APELLIDOS, FIELD_CALLE,FIELD_NUMERO_CALLE, FIELD_COLONIA, FIELD_DELEGACION,
			FIELD_CIUDAD, FIELD_ESTADO, FIELD_PAIS, FIELD_TELEFONO, FIELD_CODIGO_POSTAL, FIELD_EMAIL};

	private JdbcDaoSupportExt m_dao;
	
	private FirmasDatosTitularDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static FirmasDatosTitularDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (FirmasDatosTitularDao)SpringApplicationContext.getBean("instanceDatosTitularDao");
		}
		return SINGLETON_INSTANCE;
	}

	public static boolean insertRecord(FirmasDatosTitularVo datos){
		
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + updateCommand);
		FirmasDatosTitularDao dao = getInstance();
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setInt(i++, datos.getIdFirma());
					statement.setString(i++, datos.getNumCliente());
					statement.setString(i++, datos.getNombre());
					statement.setString(i++, datos.getApellido());
					statement.setString(i++, datos.getCalle());
					statement.setString(i++, datos.getNumCalle());
					statement.setString(i++, datos.getColonia());
					statement.setString(i++, datos.getDelegacion());
					statement.setString(i++, datos.getCiudad());
					statement.setString(i++, datos.getEstado());
					statement.setString(i++, datos.getPais());
					statement.setString(i++, datos.getTelefono());
					statement.setString(i++, datos.getCodigoPostal());
					statement.setString(i++, datos.getEmail());
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en firmasDao: "+exception,exception);
			return false;
		}
	}
	
	public static boolean insertRecord(PaymentData payment){
		
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + updateCommand);
		FirmasDatosTitularDao dao = getInstance();
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setInt(i++, payment.getFirma().getId());
					statement.setString(i++, payment.getFirma().getNumCliente());
					statement.setString(i++, payment.getFirstName());
					statement.setString(i++, payment.getLastName());
					statement.setString(i++, payment.getStreet());
					statement.setString(i++, payment.getStreetNumber());
					statement.setString(i++, payment.getStreetCol());
					statement.setString(i++, payment.getStreetDel());
					statement.setString(i++, payment.getCity());
					statement.setString(i++, payment.getState().getCveEstado());
					statement.setString(i++, payment.getCountry());
					statement.setString(i++, payment.getPhoneNumber());
					statement.setString(i++, payment.getPostalCode());
					statement.setString(i++, payment.getEmail());
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en firmasDao: "+exception,exception);
			return false;
		}
	}
	
	public static boolean updateRecord(int idFirma, String numCliente, PaymentData datos){
		final String updateCommand = String.format("UPDATE %s  SET %s=?, %s=?, %s=?, %s=?, %s=?, %s=?, %s=?, %s=? , %s=?, %s=?, %s=?, %s=? WHERE %s=? AND %s=? ",
			TABLE_NAME, FIELD_NOMBRE, FIELD_APELLIDOS ,FIELD_CALLE, FIELD_NUMERO_CALLE, FIELD_COLONIA, FIELD_DELEGACION, 
			FIELD_CIUDAD, FIELD_ESTADO,FIELD_PAIS,FIELD_TELEFONO,FIELD_CODIGO_POSTAL,FIELD_EMAIL, FIELD_FIRMAS_ID, FIELD_NUM_CLIENTE);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + updateCommand);
		FirmasDatosTitularDao dao = getInstance();
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, datos.getFirstName());
					statement.setString(i++, datos.getLastName());
					statement.setString(i++, datos.getStreet());
					statement.setString(i++, datos.getStreetNumber());
					statement.setString(i++, datos.getStreetCol());
					statement.setString(i++, datos.getStreetDel());
					statement.setString(i++, datos.getCity());
					statement.setString(i++, datos.getState().getCveEstado());
					statement.setString(i++, datos.getCountry());
					statement.setString(i++, datos.getPhoneNumber());
					statement.setString(i++, datos.getPostalCode());
					statement.setString(i++, datos.getEmail());
					statement.setInt(i++, idFirma);
					statement.setString(i++, numCliente);
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en firmasDao: "+exception,exception);
			return false;
		}
	}
	
	
//	public static boolean updateRecord(FirmasDatosTitularVo datps){
//		final String updateCommand = String.format("UPDATE %s  SET %s=?, %s=?, %s=?, %s=?, %s=?, %s=?, %s=?, %s=? , %s=? WHERE %s=? ",
//			TABLE_NAME,FIELD_NUM_CLIENTE, FIELD_NOMBRE_AGENCIA, FIELD_TIPO_TARJETA ,FIELD_NUM_TARJETA, FIELD_TITULAR, FIELD_VENCIMIENTO, FIELD_EJECUTIVO, FIELD_NOTAS, FIELD_ESTATUS, FIELD_FIRMAS_ID);
//		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + updateCommand);
//		FirmasDatosTitularDao dao = getInstance();
//		try {
//			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator() {
//				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
//					PreparedStatement statement = conn.prepareStatement(updateCommand);
//					int i=1;
//					statement.setString(i++, numCliente);
//					statement.setString(i++, nombreAgencia);
//					statement.setString(i++, tipoTarjeta);
//					statement.setString(i++, numTarjeta);
//					statement.setString(i++, titular);
//	
//					statement.setTimestamp(i++, vencimiento == null ? null: new Timestamp(vencimiento.getTime()));
//					statement.setString(i++, ejecutivo);
//					statement.setString(i++, notas);
//					statement.setString(i++, estatus);
//					statement.setInt(i++, firmasId);
//					return statement;
//				}
//			}, true);
//			return (rowsAffected > 0);
//		}catch (Throwable exception) {
//			logger.error("Exception al escribir en firmasDao: "+exception,exception);
//			return false;
//		}
//	}
	
	@SuppressWarnings("unchecked")
	public static FirmasDatosTitularVo searchLast(String numCliente) {
		FirmasDatosTitularDao dao = getInstance();
		String query = String.format("SELECT * FROM %s WHERE %s='%s' order by %s desc",TABLE_NAME, FIELD_NUM_CLIENTE, numCliente, FIELD_DATOS_ID);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				return ((List<FirmasDatosTitularVo>)vResult).get(0);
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
	public static Map<Integer,FirmasDatosTitularVo> searchByClient(String numCliente) {
		FirmasDatosTitularDao dao = getInstance();
		String query = String.format("SELECT * FROM %s WHERE %s='%s' order by %s desc",TABLE_NAME, FIELD_NUM_CLIENTE, numCliente, FIELD_DATOS_ID);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				Map<Integer, FirmasDatosTitularVo> mapFirmas = new HashMap<Integer, FirmasDatosTitularVo>();
				for(FirmasDatosTitularVo firma : (List<FirmasDatosTitularVo>)vResult) {
					mapFirmas.put(firma.getIdFirma(), firma);
				}
				return mapFirmas;
			}else{
				return null;
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();
			return null;
		}
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		FirmasDatosTitularVo firmas = new FirmasDatosTitularVo();
		
		
		firmas.setIdDatos(BasicFunctions.getInt(result, FirmasDatosTitularDao.FIELD_DATOS_ID, null));
		firmas.setIdFirma(BasicFunctions.getInt(result, FirmasDatosTitularDao.FIELD_FIRMAS_ID, null));
		firmas.setNumCliente(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_NUM_CLIENTE, null));
		firmas.setNombre(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_NOMBRE, null));
		firmas.setApellido(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_APELLIDOS, null));
		firmas.setCalle(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_CALLE, null));
		firmas.setNumCalle(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_NUMERO_CALLE, null));
		firmas.setColonia(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_COLONIA, null));
		firmas.setDelegacion(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_DELEGACION, null));
		firmas.setCiudad(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_CIUDAD, null));
		firmas.setEstado(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_ESTADO, null));
		firmas.setPais(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_PAIS, null));
		firmas.setTelefono(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_TELEFONO, null));
		firmas.setCodigoPostal(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_CODIGO_POSTAL, null));
		firmas.setEmail(BasicFunctions.getString(result, FirmasDatosTitularDao.FIELD_EMAIL, null));
		
		return firmas;
	}
}
