package com.contravel.db.daos;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
import com.contravel.lang.DestinoTypeEnum;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.utils.BasicFunctions;

public class BusquedaCiudadPaisDao {

	public static final Logger logger = Logger.getLogger(BusquedaCiudadPaisDao.class);

	private static BusquedaCiudadPaisDao SINGLETON_INSTANCE = null;

	private JdbcDaoSupportExt m_dao;

	private BusquedaCiudadPaisDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
	}

	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static BusquedaCiudadPaisDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (BusquedaCiudadPaisDao) SpringApplicationContext.getBean("instanceBusquedaCiudadPaisDao");
		}
		return SINGLETON_INSTANCE;
	}

	@SuppressWarnings("unchecked")
	public static List<PaisInfo> searchPaises(String pattern) throws DBDataAccessException {
		BusquedaCiudadPaisDao dao = getInstance();

//		String query = "SELECT * " + 
//		" FROM tbl_cat_pais_plat cp " +
//		" INNER JOIN tbl_pais_pais_plat cc " + 
//		" ON cp.cat_pais_plat_id = cc.cat_pais_plat_id " +
//		" where LOWER(descrip) like LOWER('%"+pattern+"%')";

		String query =  "SELECT ctp.cat_pais_id, ctp.cve, upper(ctp.descrip) as descrip, " + 
			"ppp.pais_pais_plat_id, " + 
			"ctpp.cat_pais_plat_id, ctpp.cve as cve_plat, ctpp.descrip as descrip_plat, ctpp.cat_plataforma_id " + 
			"FROM tbl_cat_pais ctp " + 
			"INNER JOIN tbl_pais_pais_plat ppp ON ppp.cat_pais_id = ctp .cat_pais_id " + 
			"INNER JOIN tbl_cat_pais_plat ctpp  ON ctpp.cat_pais_plat_id = ppp.cat_pais_plat_id " + 
			"where LOWER(ctp.descrip) like LOWER('%"+pattern+"%')";
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, paisRowMapper, false);
			return (List<PaisInfo>) vResult;
		} catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<DestinoInfo> searchCiudades(String pattern, Integer[] idPaises) throws DBDataAccessException {
		BusquedaCiudadPaisDao dao = getInstance();
		// String query = "SELECT * " +
		// " FROM tbl_cat_ciudad_plat cp " +
		// " INNER JOIN " +
		// " tbl_ciudad_ciudad_plat cc" +
		// " ON cp.cat_ciudad_plat_id = cc.cat_ciudad_plat_id" +
		// " where LOWER(descrip) like LOWER('%"+pattern+"%') and cat_pais_plat_id = "+idPais;
		// //+
		// " where LOWER(descrip) like LOWER(?) and cat_pais_plat_id = "+idPais;
		
		/**String query = "SELECT ctc.cat_ciudad_id, ctc.cve, upper(ctc.descrip) as descrip, ctcp.region_cve, ctc.cat_pais_id, " 
				+ "ccp.ciudad_ciudad_plat_id, "
				+ "ctcp.cat_ciudad_plat_id, ctcp.cve as cve_plat, ctcp.descrip as descrip_plat, ctcp.cat_pais_plat_id, ctcp.pais_cve, ctcp.cat_plataforma_id " 
				+ "FROM tbl_cat_ciudad ctc "
				+ "INNER JOIN tbl_ciudad_ciudad_plat ccp ON ccp.cat_ciudad_id = ctc.cat_ciudad_id " 
				+ "inner join tbl_cat_ciudad_plat ctcp on ctcp.cat_ciudad_plat_id = ccp.cat_ciudad_plat_id "
				+ "where ctcp.cat_pais_plat_id in (" + BasicFunctions.concat(idPaises, ",") + ") " 
				+ "and LOWER(ctc.descrip) like LOWER('%" + pattern + "%') "
				+ "order by ctc.descrip";**/
		
		
		//Query Simplificado
		
		
		String query = "SELECT ctc.cat_ciudad_id, upper(ctc.descrip) as descrip, ctcp.provincia_cve,ctcp.provincia_desc, ctc.cat_pais_id, " 
			+ " ccp.ciudad_ciudad_plat_id, ctcp.id_tipo_destino,"
			+ " ctcp.destino_plat_id, ctcp.cve as cve_plat, ctcp.descrip as descrip_plat, ctcp.cat_pais_plat_id, ctcp.pais_cve, ctcp.cat_plataforma_id, "
			+ " ccp.estatus" 
			+ " FROM tbl_cat_ciudad ctc "
			+ " INNER JOIN tbl_ciudad_ciudad_plat ccp ON ccp.cat_ciudad_id = ctc.cat_ciudad_id " 
			+ " inner join tbl_cat_destino_plat ctcp on ctcp.destino_plat_id = ccp.cat_ciudad_plat_id "
			+ " where ctcp.id_tipo_destino = "+DestinoTypeEnum.TYPE_CIUDAD.toInt()
			+ " and ctcp.cat_pais_plat_id in (" + BasicFunctions.concat(idPaises, ",") + ") "
			+ " and ccp.estatus = 'AC'" 
			+ " and LOWER(ctc.descrip) like LOWER('%" + pattern + "%') "
			+ " order by ctc.descrip";
		
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, ciudadesRowMapper, false);
			return (List<DestinoInfo>) vResult;
		} catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	@SuppressWarnings("unchecked")
	public static List<DestinoInfo> searchProvincesByCountry(String pattern , Integer[] idPaises) throws DBDataAccessException {
		BusquedaCiudadPaisDao dao = getInstance();

//		String query = "SELECT * " + 
//		" FROM tbl_cat_pais_plat cp " +
//		" INNER JOIN tbl_pais_pais_plat cc " + 
//		" ON cp.cat_pais_plat_id = cc.cat_pais_plat_id " +
//		" where LOWER(descrip) like LOWER('%"+pattern+"%')";

		String query =  "SELECT ctrav.cat_provincia_id, ctrav.cve, upper(ctrav.descrip) as descrip, ctrav.cat_pais_id, "+
				"matchs.provincia_match_id, plat.id_tipo_destino,plat.provincia_cve,plat.provincia_desc,"+
				"plat.destino_plat_id, plat.cve as cve_plat, plat.descrip as descrip_plat, plat.cat_pais_plat_id, plat.cat_plataforma_id "+ 
				"FROM tbl_cat_provincia ctrav "+
				"INNER JOIN tbl_provincia_match_plat matchs ON matchs.cat_provincia_id = ctrav.cat_provincia_id "+ 
				"inner JOIN tbl_cat_destino_plat plat on plat.destino_plat_id = matchs.destino_plat_id "+ 
				"where " //plat.id_tipo_destino = "+DestinoTypeEnum.TYPE_PROVINCIA.toInt()+" and "
				+" plat.cat_pais_plat_id in (" + BasicFunctions.concat(idPaises, ",") + ")" 
				+" and LOWER(ctrav.descrip) like LOWER('%" + pattern + "%') ";
		
//		String query =  "SELECT ctrav.cat_ciudad_id, ctrav.cve, upper(ctrav.descrip) as descrip, plat.provincia_cve, ctrav.cat_pais_id, "+
//				"match.ciudad_ciudad_plat_id, "+
//				"plat.cat_ciudad_plat_id, plat.cve as cve_plat, plat.descrip as descrip_plat, plat.cat_pais_plat_id, plat.pais_cve, plat.cat_plataforma_id "+ 
//				"FROM tbl_cat_provincia ctrav  "+ ctc+
//				"INNER JOIN tbl_provincia_match_plat match ccp ON match.cat_ciudad_id = ctrav.cat_ciudad_id "+ 
//				"inner JOIN tbl_cat_ciudad_plat plat ctcp on plat.cat_ciudad_plat_id = match.cat_ciudad_plat_id "+ 
//				"where plat.cat_pais_plat_id in (" + BasicFunctions.concat(idPaises, ",") + ")";
		
		logger.debug(query);
		
		try {

			List<?> vResult = dao.getJdbcDao().doQuery(query, provincesRowMapper, false);
			return (List<DestinoInfo>) vResult;
		} catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, query);
		}
	}
	
	public static ProvinciaRowMapper provincesRowMapper = new BusquedaCiudadPaisDao.ProvinciaRowMapper();
	
	public static class ProvinciaRowMapper implements RowMapper {
		public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
			DestinoInfo ciudad = new DestinoInfo();
			ciudad.setIdDestino(BasicFunctions.getInt(result, "cat_provincia_id", null));
			ciudad.setDescrip(BasicFunctions.getString(result, "descrip", null));
			ciudad.setCatPaisId(BasicFunctions.getInt(result, "cat_pais_id", null));
			ciudad.setMatchId(BasicFunctions.getInt(result, "provincia_match_id", null));
			ciudad.setDestinoPlatId(BasicFunctions.getInt(result, "destino_plat_id", null));
			ciudad.setCvePlat(BasicFunctions.getString(result, "cve_plat", null));
			ciudad.setDescripPlat(BasicFunctions.getString(result, "descrip_plat", null));
			ciudad.setCatPaisPlatId(BasicFunctions.getInt(result, "cat_pais_plat_id", null));
			ciudad.setPaisCve(BasicFunctions.getString(result, "pais_cve", null));
			ciudad.setCatPlataformaId(HotelPlataformEnum.toEnum(BasicFunctions.getInt(result, "cat_plataforma_id", null)));

			ciudad.setCatProvinciaCve(BasicFunctions.getString(result, "provincia_cve", null));
			ciudad.setCatProvinciaDesc(BasicFunctions.getString(result, "provincia_desc", null));
			
			ciudad.setTipoDestino(DestinoTypeEnum.toEnum(BasicFunctions.getInt(result, "id_tipo_destino", null)));
			return ciudad;
		}
	}

	public static CiudadesRowMapper ciudadesRowMapper = new BusquedaCiudadPaisDao.CiudadesRowMapper();

	public static class CiudadesRowMapper implements RowMapper {
		public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
			DestinoInfo ciudad = new DestinoInfo();
			ciudad.setIdDestino(BasicFunctions.getInt(result, "cat_ciudad_id", null));
			ciudad.setDescrip(BasicFunctions.getString(result, "descrip", null));
			ciudad.setCatPaisId(BasicFunctions.getInt(result, "cat_pais_id", null));
			ciudad.setMatchId(BasicFunctions.getInt(result, "ciudad_ciudad_plat_id", null));
			ciudad.setDestinoPlatId(BasicFunctions.getInt(result, "destino_plat_id", null));
			ciudad.setCvePlat(BasicFunctions.getString(result, "cve_plat", null));
			ciudad.setDescripPlat(BasicFunctions.getString(result, "descrip_plat", null));
			ciudad.setCatPaisPlatId(BasicFunctions.getInt(result, "cat_pais_plat_id", null));
			ciudad.setPaisCve(BasicFunctions.getString(result, "pais_cve", null));
			ciudad.setCatPlataformaId(HotelPlataformEnum.toEnum(BasicFunctions.getInt(result, "cat_plataforma_id", null)));
			ciudad.setCatProvinciaCve(BasicFunctions.getString(result, "provincia_cve", null));
			ciudad.setCatProvinciaDesc(BasicFunctions.getString(result, "provincia_desc", null));
			
			ciudad.setTipoDestino(DestinoTypeEnum.toEnum(BasicFunctions.getInt(result, "id_tipo_destino", null)));
			return ciudad;
		}
	}

	public static PaisesRowMapper paisRowMapper = new BusquedaCiudadPaisDao.PaisesRowMapper();
	
	public static class PaisesRowMapper implements RowMapper {
		public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
			PaisInfo pais = new PaisInfo();
			pais.setCatPaisId(BasicFunctions.getInt(result, "cat_pais_id", null));
			pais.setCve(BasicFunctions.getString(result, "cve", null));
			pais.setDescrip(BasicFunctions.getString(result, "descrip", null));
			pais.setPaisPaisPlatId(BasicFunctions.getInt(result, "pais_pais_plat_id", null));
			pais.setCatPaisPlatId(BasicFunctions.getInt(result, "cat_pais_plat_id", null));
			pais.setCvePlat(BasicFunctions.getString(result, "cve_plat", null));
			pais.setDescripPlat(BasicFunctions.getString(result, "descrip_plat", null));
			pais.setCatPlataformaId(BasicFunctions.getInt(result, "cat_plataforma_id", null));
			return pais;
		}
	}

}
