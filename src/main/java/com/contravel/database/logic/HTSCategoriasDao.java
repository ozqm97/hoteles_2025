package com.contravel.database.logic;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class HTSCategoriasDao implements RowMapper {

	public static final Logger logger = Logger.getLogger(HTSCategoriasDao.class);
	private static HTSCategoriasDao SINGLETON_INSTANCE = null;
	private final static String TABLE_NAME = "hts_categorias2";
	
	private final static String FIELD_ID = "ID_CATEGORIA";
	private final static String FIELD_CLAVE = "CLAVE";
	private final static String FIELD_NUM_CATEGORIA = "NUM_CATEGORIA";
	private final static String FIELD_DESCRIPCION = "DESCRIPCION";
	private final static String FIELD_PLATAFORMA = "CAT_PLATAFORMA_ID";
	private final static String FIELD_NOMBRE = "NOMBRE";
	
	private static final String[] ALL_FIELDS = {FIELD_ID, FIELD_CLAVE, FIELD_NUM_CATEGORIA, FIELD_DESCRIPCION, FIELD_PLATAFORMA,FIELD_NOMBRE};

	private JdbcDaoSupportExt m_dao;

	private HTSCategoriasDao(JdbcDaoSupportExt dao) {
		m_dao = dao;
	}

	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	@SuppressWarnings("unchecked")
	public static Map<String, HTSCategoriasVo> searchAll(){
		try{
			Map<String, HTSCategoriasVo> hash = new HashMap<String, HTSCategoriasVo>();
			String selectCommand = " select * from " + TABLE_NAME;
			HTSCategoriasDao dao = getInstance();
			logger.debug(selectCommand);
			List<?> listRow = dao.getJdbcDao().doQuery(selectCommand, dao, false);
			if (listRow != null) {
				for( HTSCategoriasVo cat: (List<HTSCategoriasVo>)listRow){
					if(cat.getPlataforma() != null){
						if(cat.getPlataforma() != null){
							hash.put(cat.getClave()+"_"+cat.getPlataforma().toInt(), cat);
						}
					}
				}
				return hash;
			}else{
				return null;
			}
		} catch (DBDataAccessException e) {
			logger.error(e);
			logger.error(" Fallo al obtener informacion de las categorias ");
			return null;
		}
	}
	
	public static HTSCategoriasVo getCategoria(final String clave, final HotelPlataformEnum plataforma ){
		
		HTSCategoriasVo result = null;
		HTSCategoriasDao dao = getInstance();
		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
		String query = String.format("SELECT "+fields+" FROM %s where %s=%d and %s='%s'",
				TABLE_NAME,FIELD_PLATAFORMA,plataforma.toInt(), FIELD_CLAVE , clave);
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult!=null && vResult.size() > 0){
				result = (HTSCategoriasVo)vResult.get(0);
				return result;
			}else{
				return null;
			}
		} catch (Exception e) {
			logger.error(e);
			logger.error(" Fallo al obtener informacion de las categorias ");
			return null;
		}
	}


	public static HTSCategoriasDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HTSCategoriasDao) SpringApplicationContext.getBean("categoriasDao");
		}
		return SINGLETON_INSTANCE;
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HTSCategoriasVo parameter = new HTSCategoriasVo();
		parameter.setIdCategoria(BasicFunctions.getInt(result, FIELD_ID, null));
		parameter.setClave(BasicFunctions.getString(result, FIELD_CLAVE, null));
		parameter.setNumCategoria(BasicFunctions.getInt(result, FIELD_NUM_CATEGORIA, null));
		parameter.setDescripcion(BasicFunctions.getString(result, FIELD_DESCRIPCION, null));
		parameter.setPlataforma(HotelPlataformEnum.toEnum(BasicFunctions.getInt(result, FIELD_PLATAFORMA, null)));
		parameter.setNombre(BasicFunctions.getString(result, FIELD_NOMBRE, null));
		
		return parameter;
	}
}
