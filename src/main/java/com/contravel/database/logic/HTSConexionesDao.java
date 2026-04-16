package com.contravel.database.logic;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class HTSConexionesDao implements RowMapper {

	public static final Logger logger = Logger.getLogger(HTSConexionesDao.class);
	private static HTSConexionesDao SINGLETON_INSTANCE = null;
	private final static String NAME_TABLE = "hts_conexiones";
	
	private final static String FIELD_NAME = "NOMBRE";
	private final static String FIELD_PARAMETER = "PARAMETROS";

	private JdbcDaoSupportExt m_dao;

	private HTSConexionesDao(JdbcDaoSupportExt dao) {
		m_dao = dao;
	}

	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	@SuppressWarnings("unchecked")
	public static HashMap<String, HTSConexionesVo> searchAll(){
		try{
			HashMap<String, HTSConexionesVo> hash = new HashMap<String, HTSConexionesVo>();
			String selectCommand = " select * from " + NAME_TABLE;
			HTSConexionesDao dao = getInstance();
			logger.debug(selectCommand);
			List<?> listRow = dao.getJdbcDao().doQuery(selectCommand, dao, false);
			if (listRow != null) {
				for( HTSConexionesVo par: (List<HTSConexionesVo>)listRow){
					hash.put(par.getName(), par);
				}
				return hash;
			}else{
				return null;
			}
		} catch (DBDataAccessException e) {
			logger.error(e);
			logger.error(" Fallo al obtener informacion de conexiones ");
			return null;
		}
	}
	
	@SuppressWarnings("unchecked")
	public static HTSConexionesVo searchByParametro(String nombre) {
	    try {
	        HTSConexionesDao dao = getInstance();
	        String selectCommand = "SELECT * FROM " + NAME_TABLE + " WHERE " + FIELD_NAME + " = '" + nombre + "'";
	        List<?> listRow = dao.getJdbcDao().doQuery(selectCommand, dao, false);

	        if (listRow != null && !listRow.isEmpty()) {
	            return (HTSConexionesVo) listRow.get(0);
	        } else {
	            return null;
	        }
	    } catch (DBDataAccessException e) {
	    	System.out.println(e.getCause());
	        logger.error(e.getCause());
	        logger.error("Fallo al buscar conexión exacta: " + nombre);
	        return null;
	    }
	}


	public static HTSConexionesDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HTSConexionesDao) SpringApplicationContext.getBean("HtsConexionesDao");
		}
		return SINGLETON_INSTANCE;
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HTSConexionesVo parameter = new HTSConexionesVo();
		parameter.setName(BasicFunctions.getString(result, FIELD_NAME, null));
		parameter.setParameters(BasicFunctions.getString(result, FIELD_PARAMETER, null));
		return parameter;
	}
}
