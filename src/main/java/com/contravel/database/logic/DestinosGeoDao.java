package com.contravel.database.logic;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class DestinosGeoDao implements RowMapper{
	
	public static final Logger logger = Logger.getLogger(DestinosGeoDao.class);
	
	private static DestinosGeoDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "hcon_destinos_geo";
	private static final String FIELD_DESTINOS_GEO_ID = "DESTINOS_GEO_ID";
	public static final String FIELD_CAT_PAIS_ID = "CAT_PAIS_ID";
	public static final String FIELD_NOMBRE = "NOMBRE";
	public static final String FIELD_USUARIO = "USUARIO";
	public static final String FIELD_PAIS = "PAIS";
	public static final String FIELD_ESTATUS = "ESTATUS";
	public static final String FIELD_LATITUD = "LATITUD";
	public static final String FIELD_LONGITUD = "LONGITUD";
	private static final String FIELD_FCH_REGISTRO = "FCH_REGISTRO";
	private static final String FIELD_FCH_PUBLICACION = "FCH_PUBLICACION";
	
	
	private static final String[] FIELDS_INSERT = {
		FIELD_DESTINOS_GEO_ID, FIELD_CAT_PAIS_ID, FIELD_NOMBRE, FIELD_USUARIO, FIELD_PAIS, FIELD_ESTATUS, FIELD_ESTATUS, 
		FIELD_LATITUD, FIELD_LONGITUD
	};

	private JdbcDaoSupportExt m_dao;
	
	private DestinosGeoDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static DestinosGeoDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (DestinosGeoDao)SpringApplicationContext.getBean("destinosGeoDao");
		}
		return SINGLETON_INSTANCE;
	}
	
//	public static int getNumRecords() {
//		
//		Chronometer chrono = new Chronometer();
//		//System.out.println("Inicia consulta de novedades");
//		try {
//			String vigencia = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "yyyy-MM-dd");
//			String query = String.format("select count(1) from (SELECT count(DISTINCT %s) FROM %s where %s > '%s' group by %s) as total", 
//					FIELD_CVE_NOVEDAD, TABLE_NAME,  FIELD_VIGENCIA, vigencia, FIELD_CVE_NOVEDAD);
//			logger.debug(query);
//			
//			JdbcDaoSupportExt dao = getInstance().getJdbcDao();
//			Integer ticket = (Integer)dao.doQuery(query,
//					new ResultSetExtractor() {
//						public Object extractData(ResultSet set) throws SQLException, DataAccessException {
//							if (set == null || !set.next()) {
//								//throw new SQLException("SEQUENCE " + secuence+" not found");
//								return 0l;
//							}
//							return new Integer(set.getInt(1));
//						}
//					}, false);
//			
//			//System.out.println("Fin consulta de novedades:"+(chrono.getTimeInMillis()/1000)+" seg");
//			if (ticket > 0)
//				return ticket;
//		}
//		catch (Exception exception) {
//			exception.printStackTrace();
//		}
//		
//		return 0;
//	}
	
	@SuppressWarnings("unchecked")
	public static List<HtsNovedadesVo> searchAll() {
		DestinosGeoDao dao = getInstance();
		try {
			//String vigencia = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "yyyy-MM-dd");
			
			String query = String.format("SELECT * FROM %s where %s > 'ACTIVO' order by %s desc", TABLE_NAME,  
					FIELD_ESTATUS, FIELD_FCH_PUBLICACION, FIELD_CAT_PAIS_ID);
			
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<HtsNovedadesVo>)vResult;
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
		
		return null;
	}
	
	public static boolean updateStatus(final Integer cveNovedad, final String cveStatus) {
		DestinosGeoDao dao = getInstance();
		final String updateCommand = 
			String.format("UPDATE %s SET %s = '%s' WHERE %s = %s", 
					TABLE_NAME, FIELD_ESTATUS , cveStatus, FIELD_DESTINOS_GEO_ID, cveNovedad ) ;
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
		DestinosGeoVo dato = new DestinosGeoVo();
		
		dato.setIdDestinosGeo(BasicFunctions.getInt(result, FIELD_DESTINOS_GEO_ID, null));
		dato.setCatPaisId(BasicFunctions.getInt(result, FIELD_CAT_PAIS_ID, null));
		dato.setEstatus(BasicFunctions.getString(result, FIELD_ESTATUS, null));
		
		//dato.setImgData(BasicFunctions.getBlob(result, FIELD_IMG_DATA, null));
		dato.setNombre(BasicFunctions.getString(result, FIELD_NOMBRE, null));
		dato.setUsuario(BasicFunctions.getString(result, FIELD_USUARIO, null));
		
		
		dato.setEstatus(BasicFunctions.getString(result, FIELD_ESTATUS, null));
		
		dato.setLongitud(BasicFunctions.getString(result, FIELD_LATITUD, null));
		dato.setLatitud(BasicFunctions.getString(result, FIELD_LONGITUD, null));
		
		dato.setFchUpdate(BasicFunctions.getTimestamp(result, FIELD_FCH_PUBLICACION, null));
		dato.setFchRegistro(BasicFunctions.getTimestamp(result, FIELD_FCH_REGISTRO, null));
		
		return dato;
	}
	
	
}


