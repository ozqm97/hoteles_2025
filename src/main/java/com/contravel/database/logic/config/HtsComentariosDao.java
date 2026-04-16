package com.contravel.database.logic.config;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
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

public class HtsComentariosDao implements RowMapper{
	
	public static final Logger logger = Logger.getLogger(HtsComentariosDao.class);
	
	private static HtsComentariosDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_comentarios";
	private static final String FIELD_ID_COMENTARIO = "ID_COMENTARIO";
	public static final String FIELD_CVE_AGENCIA = "CVE_AGENCIA";
	public static final String FIELD_USUARIO = "USUARIO";
	public static final String FIELD_TITULO = "TITULO";
	public static final String FIELD_DESCRIPCION = "DESCRIPCION";
	private static final String FIELD_TIPO_DATO = "TIPO_DATO";
	private static final String FIELD_ESTATUS = "ESTATUS";
	public static final String FIELD_NOMBRE = "NOMBRE";
	public static final String FIELD_RATING = "RATING";
	private static final String FIELD_IMG_DATA = "IMG_DATA";
	private static final String FIELD_FILE_NAME = "FILE_NAME";
	private static final String FIELD_IS_IMAGE = "IS_IMAGE";
	public static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	
	private static final String[] FIELDS_INSERT = {
		FIELD_CVE_AGENCIA, FIELD_USUARIO, FIELD_TITULO, FIELD_DESCRIPCION, FIELD_TIPO_DATO, FIELD_ESTATUS, FIELD_NOMBRE, FIELD_RATING, FIELD_IMG_DATA, FIELD_FILE_NAME, FIELD_IS_IMAGE, FIELD_FCH_REGISTRO
	};
	
	private static final String[] FIELDS_SELECT = {
		FIELD_ID_COMENTARIO, FIELD_CVE_AGENCIA, FIELD_USUARIO, FIELD_TITULO, FIELD_DESCRIPCION, FIELD_TIPO_DATO, FIELD_ESTATUS, FIELD_NOMBRE, FIELD_RATING, FIELD_IS_IMAGE, FIELD_FCH_REGISTRO
	};

	private JdbcDaoSupportExt m_dao;
	
	private HtsComentariosDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HtsComentariosDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HtsComentariosDao)SpringApplicationContext.getBean("htsCommentsDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	
	@SuppressWarnings("unchecked")
	public static List<HtsComentariosVo> searchAll() {
		HtsComentariosDao dao = getInstance();
		try {
			String fields = BasicFunctions.concat(FIELDS_SELECT, ",");
			//String vigencia = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "yyyy-MM-dd");
			
			String query = String.format("SELECT %s FROM %s where %s = 'NUEVO' order by %s desc", fields,  TABLE_NAME,  FIELD_ESTATUS, FIELD_ID_COMENTARIO);
			
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsComentariosVo>)vResult;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	public static boolean updateStatus(final Integer idComment, final String cveStatus) {
		HtsComentariosDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = %d", 
					TABLE_NAME, FIELD_ESTATUS , cveStatus, FIELD_ID_COMENTARIO, idComment ) ;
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
	
	public synchronized static HtsComentariosVo getFileById(final int reg){
		String query = "SELECT * FROM "+TABLE_NAME+" WHERE "+FIELD_ID_COMENTARIO +" = "+reg;
		logger.debug("Busqueda Unitaria > " + query);
		try {
			JdbcDaoSupportExt dao = getInstance().getJdbcDao();
			HtsComentariosVo file = (HtsComentariosVo)dao.doQuery(query,
					new ResultSetExtractor() {
						public Object extractData(ResultSet set) throws SQLException, DataAccessException {
							if (set == null || !set.next()) {
								throw new SQLException("SEQUENCE " + reg+" not found");
							}
							HtsComentariosVo regCom = new HtsComentariosVo();
							regCom.setIdComentario( BasicFunctions.getInt(set, FIELD_ID_COMENTARIO, null));
							regCom.setFchRegistro( BasicFunctions.getTimestamp(set,FIELD_FCH_REGISTRO , null));
							regCom.setDescripcion( BasicFunctions.getString(set, FIELD_DESCRIPCION, null));
							regCom.setArchivoNombre(BasicFunctions.getString(set, FIELD_FILE_NAME, null));
							regCom.setImgData( BasicFunctions.getBlob(set, FIELD_IMG_DATA, null));
							return regCom;
						}
					}, false);
			return file;
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}
	
	public static boolean insertRecord(final HtsComentariosVo comentarioVo){
		String fields = BasicFunctions.concat(FIELDS_INSERT, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ", 
				TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + comentarioVo);

		try {
			final InputStream inputStream = comentarioVo.getInputStream()!=null?comentarioVo.getInputStream():null;
			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement statement = conn.prepareStatement(updateCommand);
					int i=1;
					statement.setString(i++, comentarioVo.getCveAgencia());
					statement.setString(i++, comentarioVo.getUsuario());
					statement.setString(i++, comentarioVo.getTitulo());
					statement.setString(i++, comentarioVo.getDescripcion());
					statement.setString(i++, comentarioVo.getTipoDato().getName());
					statement.setString(i++, comentarioVo.getEstatus());
					statement.setString(i++, comentarioVo.getNombre());
					statement.setString(i++, comentarioVo.getRating()!=null?comentarioVo.getRating()+"":null);
					statement.setBinaryStream(i++, inputStream,15000000);
					statement.setString(i++, comentarioVo.getArchivoNombre());
					statement.setInt(i++, comentarioVo.getFileType());
					statement.setTimestamp(i++,comentarioVo.getFchRegistro() !=null ? new Timestamp(comentarioVo.getFchRegistro().getTime()):null);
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
		HtsComentariosVo dato = new HtsComentariosVo();
		
		dato.setIdComentario(BasicFunctions.getInt(result, FIELD_ID_COMENTARIO, null));
		dato.setCveAgencia(BasicFunctions.getString(result, FIELD_CVE_AGENCIA, null));
		dato.setUsuario(BasicFunctions.getString(result, FIELD_USUARIO, null));
		dato.setTitulo(BasicFunctions.getString(result, FIELD_TITULO, null));
		dato.setDescripcion(BasicFunctions.getString(result, FIELD_DESCRIPCION, null));
		
		//dato.setImgData(BasicFunctions.getBlob(result, FIELD_IMG_DATA, null));
		dato.setTipoDato(TypeCommentEnum.toEnum(BasicFunctions.getString(result, FIELD_TIPO_DATO, null)));
		dato.setEstatus(BasicFunctions.getString(result, FIELD_ESTATUS, null));
		
		dato.setFileType(BasicFunctions.getInt(result, FIELD_IS_IMAGE, 0));
		dato.setNombre(BasicFunctions.getString(result, FIELD_NOMBRE, null));
		dato.setRating(BasicFunctions.getInt(result, FIELD_RATING, null));
		dato.setFchRegistro(BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null));
		
		return dato;
	}
	
	public enum TypeCommentEnum {
		TYPE_SUGERENCIA, TYPE_COMENTARIO, TYPE_ERROR;
		
		public static TypeCommentEnum toEnum(String tipo){
			if(tipo!= null){
				if(tipo.equals("SUGERENCIA")){
					return TYPE_SUGERENCIA;
				}else if(tipo.equals("COMENTARIO")){
					return TYPE_COMENTARIO;
				}else if(tipo.equals("ERROR")){
					return TYPE_ERROR;
				}
			}
			return null;
		}
		
		public String toString(){
			switch(this){
				case TYPE_SUGERENCIA : return "SUGERENCIA";
				case TYPE_COMENTARIO : return "COMENTARIO";
				case TYPE_ERROR : return "ERROR";
				default : return "";
			}
		}
		
		public String getName(){
			switch(this){
				case TYPE_SUGERENCIA : return "SUGERENCIA";
				case TYPE_COMENTARIO : return "COMENTARIO";
				case TYPE_ERROR : return "ERROR";
				default : return "";
			}
		}

	}
	
}


