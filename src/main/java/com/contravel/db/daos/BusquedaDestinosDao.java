package com.contravel.db.daos;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.data.app.DestinoInfoWs;
import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
import com.contravel.lang.DestinoTypeEnum;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.utils.BasicFunctions;


public class BusquedaDestinosDao {

	public static final Logger logger = Logger.getLogger(BusquedaDestinosDao.class);
	
	private static BusquedaDestinosDao SINGLETON_INSTANCE = null;
	
	private JdbcDaoSupportExt m_dao;

	private BusquedaDestinosDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static BusquedaDestinosDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (BusquedaDestinosDao) SpringApplicationContext.getBean("instanceDestinosDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static List<DestinoInfoWs> searchDestinos(String pattern, int limit) throws DBDataAccessException {
		BusquedaDestinosDao dao = getInstance();
		
		String query = "SELECT ctrav.cat_provincia_id as cat_id, ctrav.cve, upper(ctrav.descrip) as nombredest, ctrav.cat_pais_id, pais.descrip as nombrepais, pais.cve, 2 as tipo"
			+" FROM tbl_cat_provincia ctrav"
			+" INNER JOIN tbl_provincia_match_plat matchs ON matchs.cat_provincia_id = ctrav.cat_provincia_id"
			+" INNER JOIN tbl_cat_pais pais ON ctrav.cat_pais_id = pais.cat_pais_id"
			+" where  LOWER(ctrav.descrip) like LOWER('%" + pattern + "%')"
			+" group by ctrav.cat_provincia_id order by cat_pais_id desc";
			if(limit > 0){
				query = query +" limit "+limit;
			}
			
		logger.debug(query);
		
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, destinosInfoRowMapper, false);
			return (List<DestinoInfoWs>) vResult;
		} catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}

	
	@SuppressWarnings("unchecked")
	public static List<HtsDestinosVo> searchDestinosById(String id) throws DBDataAccessException {
		BusquedaDestinosDao dao = getInstance();
			
		String query = "SELECT ctrav.cat_provincia_id as cat_id, pais_cve, ctrav.cve, upper(ctrav.descrip) as nombredest, ctrav.cat_pais_id, matchs.provincia_match_id as match_id, plat.id_tipo_destino,plat.provincia_cve,plat.provincia_desc,plat.destino_plat_id, plat.cve as cve_plat, plat.descrip as descrip_plat, plat.cat_pais_plat_id, plat.cat_plataforma_id" 
				+" FROM tbl_cat_provincia ctrav" 
				+" INNER JOIN tbl_provincia_match_plat matchs ON matchs.cat_provincia_id = ctrav.cat_provincia_id "
				+" inner JOIN tbl_cat_destino_plat plat on plat.destino_plat_id = matchs.destino_plat_id "
				+" where ctrav.cat_provincia_id = "+ id;
		
		logger.debug(query);
		
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, destinosRowMapper, false);
			return (List<HtsDestinosVo>) vResult;
		} catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<HtsDestinosVo> searchCiudadesById(String id) throws DBDataAccessException {
		BusquedaDestinosDao dao = getInstance();
			
		String query = "SELECT ctrav.cat_ciudad_id as cat_id, pais_cve, ctrav.cve, upper(ctrav.descrip) as nombredest, ctrav.cat_pais_id, matchs.ciudad_ciudad_plat_id as match_id, plat.id_tipo_destino, "
				+" plat.provincia_cve, plat.provincia_desc, plat.destino_plat_id, plat.cve as cve_plat, plat.descrip as descrip_plat, plat.cat_pais_plat_id, plat.cat_plataforma_id "
				+" FROM tbl_cat_ciudad ctrav" 
				+" INNER JOIN tbl_ciudad_ciudad_plat matchs ON matchs.cat_ciudad_id = ctrav.cat_ciudad_id"
				+" inner JOIN tbl_cat_destino_plat plat on plat.destino_plat_id = matchs.cat_ciudad_plat_id"
				+" where ctrav.cat_ciudad_id = "+id;
		
		logger.debug(query);
		
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, destinosRowMapper, false);
			return (List<HtsDestinosVo>) vResult;
		} catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<DestinoInfoWs> searchCiudades(String pattern, int limit) throws DBDataAccessException {
		BusquedaDestinosDao dao = getInstance();
		
			
		String query = "SELECT ctrav.cat_ciudad_id as cat_id, ctrav.cve, upper(ctrav.descrip) as nombredest, ctrav.cat_pais_id, pais.descrip as nombrepais, pais.cve, 1 as tipo"
				+" FROM tbl_cat_ciudad ctrav" 
				+" INNER JOIN tbl_ciudad_ciudad_plat matchs ON matchs.cat_ciudad_id = ctrav.cat_ciudad_id"
				+" INNER JOIN tbl_cat_pais pais ON ctrav.cat_pais_id = pais.cat_pais_id"
				+" where matchs.estatus = 'AC' and LOWER(ctrav.descrip) like LOWER('%" + pattern + "%')"
				+" group by ctrav.cat_ciudad_id";
		
			if(limit > 0){
				query = query +" limit "+limit;
			}
			
		logger.debug(query);
		
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, destinosInfoRowMapper, false);
			return (List<DestinoInfoWs>) vResult;
		} catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static DestinosRowMapper destinosRowMapper = new BusquedaDestinosDao.DestinosRowMapper();
		
	public static class DestinosRowMapper implements RowMapper {
		public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
			HtsDestinosVo ciudad = new HtsDestinosVo();
			ciudad.setIdDestino(BasicFunctions.getInt(result, "cat_id", null));
			ciudad.setDescrip(BasicFunctions.getString(result, "nombredest", null));
			ciudad.setCatPaisId(BasicFunctions.getInt(result, "cat_pais_id", null));
			ciudad.setMatchId(BasicFunctions.getInt(result, "match_id", null));
			ciudad.setDestinoPlatId(BasicFunctions.getInt(result, "destino_plat_id", null));
			ciudad.setCvePlataforma(BasicFunctions.getString(result, "cve_plat", null));
			ciudad.setDescripcionPlat(BasicFunctions.getString(result, "descrip_plat", null));
			ciudad.setCatPaisPlatId(BasicFunctions.getInt(result, "cat_pais_plat_id", null));
			ciudad.setPaisCve(BasicFunctions.getString(result, "pais_cve", null));
			ciudad.setCatPlataformaId(HotelPlataformEnum.toEnum(BasicFunctions.getInt(result, "cat_plataforma_id", null)));

			ciudad.setCatProvinciaCve(BasicFunctions.getString(result, "provincia_cve", null));
			ciudad.setCatProvinciaDesc(BasicFunctions.getString(result, "provincia_desc", null));
			
			ciudad.setTipoDestino(DestinoTypeEnum.toEnum(BasicFunctions.getInt(result, "id_tipo_destino", null)));
			return ciudad;
		}
	}

	
	
	public static DestinosInfoRowMapper destinosInfoRowMapper = new BusquedaDestinosDao.DestinosInfoRowMapper();
	
	public static class DestinosInfoRowMapper implements RowMapper {
		public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
			DestinoInfoWs destino = new DestinoInfoWs();
			destino.setDestinoId(BasicFunctions.getInt(result, "cat_id", null));
			destino.setNombreDestino(BasicFunctions.getString(result, "nombredest", null));
			destino.setPaisId(BasicFunctions.getInt(result, "cat_pais_id", null));
			
			String nombrePais = BasicFunctions.getString(result, "nombrepais", null);
			if(nombrePais!=null && !nombrePais.isEmpty()){
				nombrePais = nombrePais.substring(0, 1).toUpperCase()+nombrePais.substring(1).toLowerCase();
			}
			destino.setNombrePais(nombrePais);
			
			destino.setCvePais(BasicFunctions.getString(result, "cve", null));
			
			destino.setTipoDestino(BasicFunctions.getInt(result, "tipo", null));
			
			return destino;
		}
	}
}
