package com.contravel.database.logic;

import java.io.InputStream;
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
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.lang.Chronometer;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class HtsNovedadesDao implements RowMapper{
	
	public static final Logger logger = Logger.getLogger(HtsNovedadesDao.class);
	
	private static HtsNovedadesDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hts_novedades";
	private static final String FIELD_ID_NOVEDAD = "ID_NOVEDAD";
	public static final String FIELD_CVE_NOVEDAD = "CVE_NOVEDAD";
	public static final String FIELD_ORDEN = "ORDEN";
	public static final String FIELD_DESCRIPCION = "DESCRIPCION";
	public static final String FIELD_IMG_DATA = "IMG_DATA";
	private static final String FIELD_TIPO_DATO = "TIPO_DATO";
	public static final String FIELD_ESTATUS = "ESTATUS";
	private static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	private static final String FIELD_FCH_PUBLICACION = "FCH_PUBLICACION";
	public static final String FIELD_VIGENCIA = "FCH_VIGENCIA";
	
	private static final String[] FIELDS_INSERT = {
		FIELD_CVE_NOVEDAD, FIELD_ORDEN, FIELD_DESCRIPCION, FIELD_IMG_DATA, FIELD_TIPO_DATO, FIELD_ESTATUS, FIELD_FCH_PUBLICACION, FIELD_VIGENCIA
	};

	private JdbcDaoSupportExt m_dao;
	
	private HtsNovedadesDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static HtsNovedadesDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HtsNovedadesDao)SpringApplicationContext.getBean("htsNovedadesDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	public static int getNumRecords() {
		
		Chronometer chrono = new Chronometer();
		//System.out.println("Inicia consulta de novedades");
		try {
			String vigencia = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "yyyy-MM-dd");
			String query = String.format("select count(1) from (SELECT count(DISTINCT %s) FROM %s where %s > '%s' group by %s) as total", FIELD_CVE_NOVEDAD, TABLE_NAME,  FIELD_VIGENCIA, vigencia, FIELD_CVE_NOVEDAD);
			logger.debug(query);
			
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
			
			//System.out.println("Fin consulta de novedades:"+(chrono.getTimeInMillis()/1000)+" seg");
			if (ticket > 0)
				return ticket;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return 0;
	}
	
	@SuppressWarnings("unchecked")
	public static List<HtsNovedadesVo> searchAll() {
		HtsNovedadesDao dao = getInstance();
		try {
			String vigencia = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "yyyy-MM-dd");
			
			String query = String.format("SELECT * FROM %s where %s > '%s' order by %s desc,%s,%s", TABLE_NAME,  FIELD_VIGENCIA, vigencia, FIELD_FCH_PUBLICACION, FIELD_CVE_NOVEDAD, FIELD_ORDEN);
			
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsNovedadesVo>)vResult;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public static List<HtsNovedadesVo> searchAllComplete() {
		HtsNovedadesDao dao = getInstance();
		try {
			
			String query = String.format("SELECT * FROM %s where %s = '%s' order by %s desc,%s,%s", TABLE_NAME, FIELD_ESTATUS, "ACTIVO", FIELD_FCH_PUBLICACION, FIELD_CVE_NOVEDAD, FIELD_ORDEN);
			
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsNovedadesVo>)vResult;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	public static boolean updateStatus(final String cveNovedad, final String cveStatus) {
		HtsNovedadesDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = %s", 
					TABLE_NAME, FIELD_ESTATUS , cveStatus, FIELD_ID_NOVEDAD, cveNovedad ) ;
		try {
			int rowsAffected = dao.getJdbcDao().doUpdate(new PreparedStatementCreator(){
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = null;
					logger.debug("Update > Reserva:"+cveNovedad+" " + cveStatus);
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
	
	public synchronized static HtsNovedadesVo getFileById(final int reg){
		String query = "SELECT * FROM "+TABLE_NAME+" WHERE "+FIELD_ID_NOVEDAD +" = "+reg;
		//logger.debug("Busqueda Unitaria > " + query);
		try {
			JdbcDaoSupportExt dao = getInstance().getJdbcDao();
			HtsNovedadesVo file = (HtsNovedadesVo)dao.doQuery(query,
					new ResultSetExtractor() {
						public Object extractData(ResultSet set) throws SQLException, DataAccessException {
							if (set == null || !set.next()) {
								throw new SQLException("SEQUENCE " + reg+" not found");
							}
							HtsNovedadesVo regCom = new HtsNovedadesVo();
							regCom.setIdNovedad( BasicFunctions.getInt(set, FIELD_ID_NOVEDAD, null));
							regCom.setFchRegistro( BasicFunctions.getTimestamp(set,FIELD_FCH_REGISTRO , null));
							regCom.setDescripcion( BasicFunctions.getString(set, FIELD_DESCRIPCION, null));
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
	
	
	public static boolean insertRecord(final HtsNovedadesVo novedadesVo){
		String fields = BasicFunctions.concat(FIELDS_INSERT, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?, ?, ?, ?, ?) ", 
				TABLE_NAME);
		logger.debug("INSERT INTO "+TABLE_NAME+" for "  + novedadesVo);

		try {
			final InputStream inputStream = novedadesVo.getInputStream()!=null?novedadesVo.getInputStream():null;
			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				int i=1;
				statement.setString(i++, novedadesVo.getCveNovedad());
				statement.setInt(i++, novedadesVo.getOrden());
				statement.setString(i++, novedadesVo.getDescripcion());
				statement.setBinaryStream(i++, inputStream,15000000);
				statement.setString(i++, novedadesVo.getTipoDato().getName());
				statement.setString(i++, novedadesVo.getEstatus());
				statement.setTimestamp(i++,novedadesVo.getFchPublicacion() !=null ? new Timestamp(novedadesVo.getFchPublicacion().getTime()):null);
				statement.setTimestamp(i++, novedadesVo.getVigencia() != null ? new Timestamp(novedadesVo.getVigencia().getTime()):null);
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
		HtsNovedadesVo dato = new HtsNovedadesVo();
		
		dato.setIdNovedad(BasicFunctions.getInt(result, FIELD_ID_NOVEDAD, null));
		dato.setCveNovedad(BasicFunctions.getString(result, FIELD_CVE_NOVEDAD, null));
		dato.setDescripcion(BasicFunctions.getString(result, FIELD_DESCRIPCION, null));
		
		//dato.setImgData(BasicFunctions.getBlob(result, FIELD_IMG_DATA, null));
		dato.setTipoDato(TipoNovedadEnum.toEnum(BasicFunctions.getString(result, FIELD_TIPO_DATO, null)));
		dato.setOrden(BasicFunctions.getInt(result, FIELD_ORDEN, null));
		
		
		dato.setEstatus(BasicFunctions.getString(result, FIELD_ESTATUS, null));
		
		dato.setFchPublicacion(BasicFunctions.getTimestamp(result, FIELD_FCH_PUBLICACION, null));
		dato.setVigencia(BasicFunctions.getTimestamp(result, FIELD_VIGENCIA, null));
		dato.setFchRegistro(BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null));
		
		return dato;
	}
	
	public enum TipoNovedadEnum {
		TYPE_TITULO, TYPE_DESCRIPCION, TYPE_IMAGEN, TYPE_FECHA;
		
		public static TipoNovedadEnum toEnum(String tipo){
			if(tipo!= null){
				if(tipo.equals("TITULO")){
					return TYPE_TITULO;
				}else if(tipo.equals("DESCRIPCION")){
					return TYPE_DESCRIPCION;
				}else if(tipo.equals("IMAGEN")){
					return TYPE_IMAGEN;
				}else if(tipo.equals("FECHA")){
					return TYPE_FECHA;
				}
			}
			return null;
		}
		
		public String toString(){
			switch(this){
				case TYPE_TITULO : return "TITULO";
				case TYPE_DESCRIPCION : return "DESCRIPCION";
				case TYPE_IMAGEN : return "IMAGEN";
				case TYPE_FECHA : return "FECHA";
				default : return "";
			}
		}
		
		public String getName(){
			switch(this){
				case TYPE_TITULO : return "TITULO";
				case TYPE_DESCRIPCION : return "DESCRIPCION";
				case TYPE_IMAGEN : return "IMAGEN";
				case TYPE_FECHA : return "FECHA";
				default : return "";
			}
		}

	}
	
}


