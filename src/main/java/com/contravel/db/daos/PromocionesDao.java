package com.contravel.db.daos;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class PromocionesDao implements RowMapper {

	private static PromocionesDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_NAME = "HTS_PROMOCIONES";
	
	
	private JdbcDaoSupportExt m_dao;
	
	private PromocionesDao(JdbcDaoSupportExt dao) throws DBDataAccessException{
		m_dao = dao;
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static PromocionesDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (PromocionesDao)SpringApplicationContext.getBean("instancePromocionesDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static List<PromocionesVo> getPromociones() throws DBDataAccessException{
		PromocionesDao dao = getInstance();
		String query = "SELECT * FROM "+TABLE_NAME;
		try {
			List<?> result = dao.getJdbcDao().doQuery(query, dao, false);
			return (List<PromocionesVo>)result;
		} catch (DataAccessException e) {
			throw new DBDataAccessException(e, query);
		}
	}
	
	@Override
	public Object mapRow(ResultSet result, int arg1) throws SQLException {
		// TODO Auto-generated method stub
		
		PromocionesVo promociones = new PromocionesVo();
		promociones.setId(BasicFunctions.getInt(result, "id", null));
		promociones.setDestination(BasicFunctions.getString(result, "destination", null));
		promociones.setHb_id(BasicFunctions.getString(result, "hb_id", null));
		promociones.setHotel_name(BasicFunctions.getString(result, "hotel_name", null));
		promociones.setH_and_s(BasicFunctions.getString(result, "h_and_s", null));
		promociones.setTripadvisor_rating(BasicFunctions.getString(result, "tripadvisor_rating", null));
		promociones.setHotels_sellings_points(BasicFunctions.getString(result, "hotels_selling_points", null));
		
		return promociones;
	}

}
