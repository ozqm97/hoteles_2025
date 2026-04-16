package com.contravel.database.logic.config;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class HconLogoDao implements RowMapper{
	
	public static final Logger logger = Logger.getLogger(HconLogoDao.class);
	
	private static HconLogoDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hcon_logos";
	private static final String FIELD_ID_LOGO = "ID_LOGO";
	public static final String FIELD_CVE_AGENCIA = "CVE_AGENCIA";
	public static final String FIELD_USUARIO = "USUARIO";
	public static final String FIELD_IMG_NOM = "IMG_NOM";
	public static final String FIELD_WIDTH = "WIDTH";
	public static final String FIELD_LOGO_OPERADOR = "LOGO_OPERADOR";
	private static final String FIELD_IMG_DATA = "IMG_DATA";
	public static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	
	private static final String[] FIELDS_INSERT = {
		FIELD_CVE_AGENCIA, FIELD_USUARIO, FIELD_IMG_NOM, FIELD_IMG_DATA
	};
	
//	private static final String[] FIELDS_SELECT = {
//		FIELD_ID_LOGO, FIELD_CVE_AGENCIA, FIELD_USUARIO, FIELD_IMG_NOM, FIELD_IMG_DATA, FIELD_FCH_REGISTRO
//	};

	private JdbcDaoSupportExt m_dao;
	
	private HconLogoDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HconLogoDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HconLogoDao)SpringApplicationContext.getBean("dconLogoDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	
//	@SuppressWarnings("unchecked")
//	public static List<HtsComentariosVo> searchAll() {
//		HconLogoDao dao = getInstance();
//		try {
//			String fields = BasicFunctions.concat(FIELDS_SELECT, ",");
//			//String vigencia = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "yyyy-MM-dd");
//			
//			String query = String.format("SELECT %s FROM %s where %s = 'NUEVO' order by %s desc", fields,  TABLE_NAME,  FIELD_ESTATUS, FIELD_ID_COMENTARIO);
//			
//			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
//			return (List<HtsComentariosVo>)vResult;
//		}
//		catch (Exception exception) {
//			exception.printStackTrace();
//		}
//		
//		return null;
//	}
	
//	public synchronized static HtsComentariosVo getFileById(final int reg){
//		String query = "SELECT * FROM "+TABLE_NAME+" WHERE "+FIELD_ID_COMENTARIO +" = "+reg;
//		logger.debug("Busqueda Unitaria > " + query);
//		try {
//			JdbcDaoSupportExt dao = getInstance().getJdbcDao();
//			HtsComentariosVo file = (HtsComentariosVo)dao.doQuery(query,
//					new ResultSetExtractor() {
//						public Object extractData(ResultSet set) throws SQLException, DataAccessException {
//							if (set == null || !set.next()) {
//								throw new SQLException("SEQUENCE " + reg+" not found");
//							}
//							HtsComentariosVo regCom = new HtsComentariosVo();
//							regCom.setIdComentario( BasicFunctions.getInt(set, FIELD_ID_COMENTARIO, null));
//							regCom.setFchRegistro( BasicFunctions.getTimestamp(set,FIELD_FCH_REGISTRO , null));
//							regCom.setDescripcion( BasicFunctions.getString(set, FIELD_DESCRIPCION, null));
//							regCom.setArchivoNombre(BasicFunctions.getString(set, FIELD_FILE_NAME, null));
//							regCom.setImgData( BasicFunctions.getBlob(set, FIELD_IMG_DATA, null));
//							return regCom;
//						}
//					}, false);
//			return file;
//			
//		}catch(Exception e){
//			e.printStackTrace();
//		}
//		return null;
//	}
	
	public static boolean deleteForAgencia(final String cveAgencia) {
		String deleteCommand = " DELETE FROM " + TABLE_NAME + " WHERE "+FIELD_CVE_AGENCIA+" = '"+cveAgencia+"'";
		int response = 0;
		logger.debug(deleteCommand);
		HconLogoDao dao = getInstance();
		synchronized(dao){
			try {
				response = dao.getJdbcDao().doUpdate(deleteCommand, false);
				logger.info("Deleted " + response + " rows from "+TABLE_NAME+" where "+FIELD_CVE_AGENCIA+" = '"+cveAgencia+"'");
			} catch (Throwable e) {
				logger.error(e);
				return false;
			}
			return response > 0;
		}
	}
	
	public static boolean updateOperator(final String cveAgencia, final boolean showOperator) {
		String deleteCommand = " UPDATE " + TABLE_NAME + " SET "+FIELD_LOGO_OPERADOR+"="+(showOperator?"1":"0")+" WHERE "+FIELD_CVE_AGENCIA+" = '"+cveAgencia+"'";
		int response = 0;
		logger.debug(deleteCommand);
		HconLogoDao dao = getInstance();
		synchronized(dao){
			try {
				response = dao.getJdbcDao().doUpdate(deleteCommand, false);
				logger.info("Update " + response + " rows from "+TABLE_NAME+" where "+FIELD_CVE_AGENCIA+" = '"+cveAgencia+"'");
			} catch (Throwable e) {
				logger.error(e);
				return false;
			}
			return response > 0;
		}
	}
	
	public static boolean updateSizeWidth(final String cveAgencia, final int size) {
		String deleteCommand = " UPDATE " + TABLE_NAME + " SET "+FIELD_WIDTH+"="+size+" WHERE "+FIELD_CVE_AGENCIA+" = '"+cveAgencia+"'";
		int response = 0;
		logger.debug(deleteCommand);
		HconLogoDao dao = getInstance();
		synchronized(dao){
			try {
				response = dao.getJdbcDao().doUpdate(deleteCommand, false);
				logger.info("Update " + response + " rows from "+TABLE_NAME+" where "+FIELD_CVE_AGENCIA+" = '"+cveAgencia+"'");
			} catch (Throwable e) {
				logger.error(e);
				return false;
			}
			return response > 0;
		}
	}
	
	
	public synchronized static HconLogoVo getFileById(final String reg){
		String query = "SELECT * FROM "+TABLE_NAME+" WHERE "+FIELD_CVE_AGENCIA +" = '"+reg+"' order by 1 desc";
		logger.debug("Busqueda Unitaria > " + query);
		try {
			HconLogoDao dao = getInstance();
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			
			if(vResult!=null && !vResult.isEmpty()){
				
				return (HconLogoVo)vResult.get(0);
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}
	
	public static boolean insertRecord(final HconLogoVo logoVo){
		String fields = BasicFunctions.concat(FIELDS_INSERT, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?) ", 
				TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + logoVo);

		try {
			final InputStream inputStream = logoVo.getInputStream()!=null?logoVo.getInputStream():null;
			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, logoVo.getCveAgencia());
					statement.setString(i++, logoVo.getUsuario());
					statement.setString(i++, logoVo.getNombre());
					statement.setBinaryStream(i++, inputStream,15000000);
					return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Exception exception) {
			logger.error("Exception al escribir en LOGO: "+exception,exception);
			exception.printStackTrace();
			return false;
		}
		
	}
	
	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HconLogoVo dato = new HconLogoVo();
		
		dato.setIdLogo(BasicFunctions.getInt(result, FIELD_ID_LOGO, null));
		dato.setCveAgencia(BasicFunctions.getString(result, FIELD_CVE_AGENCIA, null));
		dato.setUsuario(BasicFunctions.getString(result, FIELD_USUARIO, null));
		dato.setNombre(BasicFunctions.getString(result, FIELD_IMG_NOM, null));
		dato.setWidth(BasicFunctions.getInt(result, FIELD_WIDTH, null));
		dato.setShowOperator(BasicFunctions.getInt(result, FIELD_LOGO_OPERADOR, 1)==1?true:false);
		dato.setImgData(BasicFunctions.getBlob(result, FIELD_IMG_DATA, null));
		dato.setFchRegistro(BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null));
		
		return dato;
	}	
}


