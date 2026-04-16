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

public class HTSRegimenDao implements RowMapper {

	public static final Logger logger = Logger.getLogger(HTSRegimenDao.class);
	private static HTSRegimenDao SINGLETON_INSTANCE = null;
	private final static String TABLE_REGIMEN = "hts_regimen";
	private final static String TABLE_CATA_REGIMEN = "cata_regimen";
	
	private final static String FIELD_ID = "regimen_id";
	private final static String FIELD_CVE_REGIMEN = "cve_regimen";
	private final static String FIELD_CVE_PLATAFORMA = "cve_plataforma";
	private final static String FIELD_PLATAFORMA = "cat_plataforma_id";
	private final static String FIELD_DESC_PLATAFORMA = "desc_plataforma";
	
	private final static String FIELD_DESCRIPCION = "descripcion";
	
	//private static final String[] ALL_FIELDS = {FIELD_ID, FIELD_CVE_REGIMEN, FIELD_CVE_PLATAFORMA, FIELD_DESCRIPCION, FIELD_PLATAFORMA,FIELD_DESC_PLATAFORMA};

	private JdbcDaoSupportExt m_dao;

	private HTSRegimenDao(JdbcDaoSupportExt dao) {
		m_dao = dao;
	}

	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	@SuppressWarnings("unchecked")
	public static Map<String, HTSRegimenVo> searchAll(){
		try{
			Map<String, HTSRegimenVo> hash = new HashMap<String, HTSRegimenVo>();
			String selectCommand = " select r.regimen_id, r.cve_regimen, r.cat_plataforma_id, r.cve_plataforma, r.desc_plataforma, c.Descripcion from hts_regimen r inner join cata_regimen c on r.cve_regimen = c.cve_regimen";
			HTSRegimenDao dao = getInstance();
			logger.debug(selectCommand);
			List<?> listRow = dao.getJdbcDao().doQuery(selectCommand, dao, false);
			if (listRow != null) {
				for( HTSRegimenVo cat: (List<HTSRegimenVo>)listRow){
					if(cat.getPlataforma() != null){
						hash.put(cat.getCve_plataforma()+"_"+cat.getPlataforma().toInt(), cat);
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
	
//	public static HTSCategoriasVo getCategoria(final String clave, final GlobalizerTypeEnum plataforma ){
//		
//		HTSCategoriasVo result = null;
//		HTSRegimenDao dao = getInstance();
//		String fields = BasicFunctions.concat(ALL_FIELDS, ",");
//		String query = String.format("SELECT "+fields+" FROM %s where %s=%d and %s='%s'",
//				TABLE_REGIMEN,FIELD_PLATAFORMA,plataforma.toInt(), FIELD_CVE_REGIMEN , clave);
//		try {
//			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
//			if(vResult!=null && vResult.size() > 0){
//				result = (HTSCategoriasVo)vResult.get(0);
//				return result;
//			}else{
//				return null;
//			}
//		} catch (Exception e) {
//			logger.error(e);
//			logger.error(" Fallo al obtener informacion de las categorias ");
//			return null;
//		}
//	}


	public static HTSRegimenDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (HTSRegimenDao) SpringApplicationContext.getBean("regimenDao");
		}
		return SINGLETON_INSTANCE;
	}
	

	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		HTSRegimenVo parameter = new HTSRegimenVo();
		parameter.setIdRegimen(BasicFunctions.getInt(result, FIELD_ID, null));
		parameter.setCve_regimen(BasicFunctions.getString(result, FIELD_CVE_REGIMEN, null));
		parameter.setCve_plataforma(BasicFunctions.getString(result, FIELD_CVE_PLATAFORMA, null));
		parameter.setPlataforma(HotelPlataformEnum.toEnum(BasicFunctions.getInt(result, FIELD_PLATAFORMA, null)));
		parameter.setDesc_plataforma(BasicFunctions.getString(result, FIELD_DESC_PLATAFORMA, null));

		parameter.setDescripcion(BasicFunctions.getString(result, FIELD_DESCRIPCION, null));
		
		return parameter;
	}
}
