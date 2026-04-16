package com.contravel.database.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;
	
public class FacilitiesDao implements RowMapper {
	
	public static final Logger logger = Logger.getLogger( FacilitiesDao.class );

	private static FacilitiesDao SINGLETON_INSTANCE = null;
	
	private static final String TABLE_FACILITY = "hbeds_facilities";
	private static final String TABLE_FACILITY_GROUPS = "hbeds_facility_groups";
	
	private static final String FIELD_ID_FACILITY = "ID_FACILITY";
	private static final String FIELD_CODE = "CODE";
	private static final String FIELD_GROUP_CODE = "GROUP_CODE";
	private static final String FIELD_TYPOLOGY_CODE = "TYPOLOGY_CODE";
	private static final String FIELD_DESCRIPCION = "DESCRIPCION";
	
	private static final String FIELD_GROUP_ID = "GROUP_ID";
	private static final String FIELD_CODE_GROUP = "CODE_GROUP";
	private static final String FIELD_DESCRIPCION_GROUP = "DESCRIPCION_GROUP";
	

	private static final String[] ALL_FIELDS_FACILITY = {FIELD_CODE,FIELD_GROUP_CODE,FIELD_TYPOLOGY_CODE,FIELD_DESCRIPCION};
	
	private static final String[] ALL_FIELDS_GROUP = {FIELD_CODE_GROUP,FIELD_DESCRIPCION_GROUP};
	
	private JdbcDaoSupportExt m_dao;
	
	private FacilitiesDao(JdbcDaoSupportExt dao) throws DBDataAccessException {
		m_dao = dao;
		//refresh();
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}

	public static FacilitiesDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (FacilitiesDao)SpringApplicationContext.getBean("facilitiesDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static Map<String, FacilitiesVo> searchAll() {
		FacilitiesDao dao = getInstance();
		String query = String.format("SELECT * FROM %s f INNER JOIN %s g on f.%s = g.%s ",
				TABLE_FACILITY, TABLE_FACILITY_GROUPS, FIELD_GROUP_CODE, FIELD_CODE_GROUP);
		
//		select * from destinations des
//		inner join destination_ids did on des.DESTINATIONCODE = did.DESTINATIONCODE
//		where  des.COUNTRYCODE = "MX" and did.LANGUAGECODE = 'CAS';
		
		try {
			List<?> vResult = dao.getJdbcDao().doQuery(query, dao, false);
			if(vResult != null && !vResult.isEmpty()){
				HashMap<String, FacilitiesVo> facMap = new HashMap<String, FacilitiesVo>();
				for(FacilitiesVo facility:(List<FacilitiesVo>)vResult){
					facMap.put(facility.getCode()+"_"+facility.getGroupCode(), facility);
				}
				
				return facMap;
			}else{
				return null;
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();
			return null;
		}
	}
	
	public static boolean insertFacility(final FacilitiesVo facility ){
		String fields = BasicFunctions.concat(ALL_FIELDS_FACILITY, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?, ?, ?) ", 
				TABLE_FACILITY);
		logger.debug("INSERT INTO "+TABLE_FACILITY+" for ="  +facility);

		try {
//			DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd",new Locale("ES"));
//			final Date checkin = (Date)formatter.parse(fchCheckin);
//			final Date checkout = (Date)formatter.parse(fchCheckout);
			
			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				//DecimalFormat df = new DecimalFormat("#.##");
				int i=1;
				statement.setInt(i++, facility.getCode());
				statement.setInt(i++, facility.getGroupCode());
				statement.setString(i++, facility.getTypologyCode());
				statement.setString(i++, facility.getDescription());
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en reservaciones: "+exception,exception);
			return false;
		}
		
	}
	
	public static boolean insertGroup(final FacilitiesVo facility ){
		String fields = BasicFunctions.concat(ALL_FIELDS_GROUP, ",");
		final String updateCommand = String.format("INSERT INTO  %s  ("+fields+") VALUES (?, ?) ", 
				TABLE_FACILITY_GROUPS);
		logger.debug("INSERT INTO "+TABLE_FACILITY_GROUPS+" for ="  +facility);

		try {
//			DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd",new Locale("ES"));
//			final Date checkin = (Date)formatter.parse(fchCheckin);
//			final Date checkout = (Date)formatter.parse(fchCheckout);
			
			
			int rowsAffected = getInstance().m_dao.doUpdate(new PreparedStatementCreator() {
			public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
				PreparedStatement statement = conn.prepareStatement(updateCommand);
				//DecimalFormat df = new DecimalFormat("#.##");
				int i=1;
				statement.setInt(i++, facility.getGroupCode());
				statement.setString(i++, facility.getDescriptionGroup());
				return statement;
				}
			}, true);
			return (rowsAffected > 0);
		}catch (Throwable exception) {
			logger.error("Exception al escribir en reservaciones: "+exception,exception);
			return false;
		}
		
	}
	
	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		FacilitiesVo facility = new FacilitiesVo();
		
		facility.setIdFacility(BasicFunctions.getInt(result, FIELD_ID_FACILITY, 0));
		facility.setCode(BasicFunctions.getInt(result, FIELD_CODE, 0));
		facility.setGroupCode(BasicFunctions.getInt(result, FIELD_CODE_GROUP, 0));
		
		facility.setDescription( BasicFunctions.getString(result, FIELD_DESCRIPCION, null));
		facility.setDescriptionGroup( BasicFunctions.getString(result, FIELD_DESCRIPCION_GROUP, null));
		
		return facility;
	}
}
