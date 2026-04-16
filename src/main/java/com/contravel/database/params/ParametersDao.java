package com.contravel.database.params;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class ParametersDao implements RowMapper {

	public static final Logger logger = Logger.getLogger(ParametersDao.class);
	private static ParametersDao SINGLETON_INSTANCE = null;
	private final static String NAME_TABLE = "hts_parameters";
	
	private final static String FIELD_NAME = "NAME";
	private final static String FIELD_PARAMETER = "PARAMETER";

	private JdbcDaoSupportExt m_dao;

	private ParametersDao(JdbcDaoSupportExt dao) {
		m_dao = dao;
	}

	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	@SuppressWarnings("unchecked")
	public static HashMap<String, String> searchAll(){
		try{
			HashMap<String, String> hash = new HashMap<String, String>();
			String selectCommand = " select * from " + NAME_TABLE;
			ParametersDao dao = getInstance();
			List<?> listRow = dao.getJdbcDao().doQuery(selectCommand, dao, false);
			if (listRow != null) {
				for( ParametersVo par: (List<ParametersVo>)listRow){
					hash.put(par.getName(), par.getParameter());
				}
				return hash;
			}else{
				return null;
			}
		} catch (DBDataAccessException e) {
			logger.error(e);
			logger.error(" Fallo al obtener informacion de los parametros ");
			return null;
		}
	}

	public static ParametersVo searchParam(String key){
		try{
			String selectCommand = " select * from " + NAME_TABLE+" where "+FIELD_NAME+"='"+key+"'";
			ParametersDao dao = getInstance();
			logger.debug(selectCommand);
			List<?> listRow = dao.getJdbcDao().doQuery(selectCommand, dao, false);
			if (listRow != null && listRow.size() > 0) {
				ParametersVo par = (ParametersVo)listRow.get(0);
				return par;
			}else{
				return null;
			}
		} catch (DBDataAccessException e) {
			logger.error(e);
			logger.error(" Fallo al obtener informacion de los parametros ");
			return null;
		}
	}
	
	@SuppressWarnings("unchecked")
	public static Map<String, ParametersVo> searchParamsMap(String...keys){
		try{
			String fields = "'"+BasicFunctions.concat(keys, "','")+"'";
			String selectCommand = " select * from " + NAME_TABLE+" where "+FIELD_NAME+" in ("+fields+")";
			ParametersDao dao = getInstance();
			logger.debug(selectCommand);
			List<?> listRow = dao.getJdbcDao().doQuery(selectCommand, dao, false);
			if (listRow != null && listRow.size() > 0) {
				
				Map<String, ParametersVo> map = new HashMap<String, ParametersVo>();
				for(ParametersVo param: (List<ParametersVo>)listRow){
					map.put(param.getName(), param);
				}
				return map;
				
			}else{
				return null;
			}
		} catch (DBDataAccessException e) {
			logger.error(e);
			logger.error(" Fallo al obtener informacion de los parametros ");
			return null;
		}
	}
	
	public static boolean searchParamBoolean(String key){
		try{
			String selectCommand = " select "+FIELD_PARAMETER+" from " + NAME_TABLE+" where "+FIELD_NAME+"='"+key+"'";
			ParametersDao dao = getInstance();
			logger.debug(selectCommand);
			
			Boolean valor = (Boolean)dao.getJdbcDao().doQuery(selectCommand,
					new ResultSetExtractor() {
						public Object extractData(ResultSet set) throws SQLException, DataAccessException {
							if (set == null || !set.next()) {
								logger.error(" No hay existe el parametro ");
								return false;
							}
							return set.getBoolean(1);
						}
					}, false);
			return valor;
			
		} catch (Exception e) {
			logger.error(e);
			logger.error(" Fallo al obtener informacion de los parametros ");
			return false;
		}
	}

	public static ParametersDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (ParametersDao) SpringApplicationContext.getBean("parametersDao");
		}
		return SINGLETON_INSTANCE;
	}

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		ParametersVo parameter = new ParametersVo();
		parameter.setName(BasicFunctions.getString(result, FIELD_NAME, null));
		parameter.setParameter(BasicFunctions.getString(result, FIELD_PARAMETER, null));
		return parameter;
	}
}
