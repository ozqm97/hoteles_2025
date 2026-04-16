package com.contravel.common.scheduletask.dao;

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
import org.springframework.jdbc.core.RowMapper;

import com.contravel.exceptions.DBDataAccessException;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.JdbcDaoSupportExt;
import com.contravel.utils.SpringApplicationContext;

public class ScheduleTaskDao implements RowMapper {

	public static final Logger logger = Logger.getLogger(ScheduleTaskDao.class);
	private static ScheduleTaskDao SINGLETON_INSTANCE = null;

	
	public final static String FIELD_ID_TAREA_PROGRAMADA = "ID_TAREA_PROGRAMADA";
 	public final static String FIELD_TAREA = "TAREA";
	public final static String FIELD_FECHA_CRON = "FECHA_CRON";
	public final static String FIELD_USUARIO = "USUARIO";
	public final static String FIELD_ESTADO = "ESTADO";
	public final static String FIELD_MENSAJE = "MENSAJE";
	
	private final static String NAME_TABLE = "tareas_programadas";
	
	private final static String ALL_FIELD[] = {  FIELD_ID_TAREA_PROGRAMADA , FIELD_TAREA, FIELD_FECHA_CRON, FIELD_USUARIO, FIELD_ESTADO, FIELD_MENSAJE};
	
	private JdbcDaoSupportExt m_dao;
	
	private static int count = 0;
	
	private ScheduleTaskDao(JdbcDaoSupportExt dao) {
		m_dao = dao;
	}
	
	public JdbcDaoSupportExt getJdbcDao() {
		return m_dao;
	}
	
	public static ScheduleTaskDao getInstance() {
		if (SINGLETON_INSTANCE == null) {
			SINGLETON_INSTANCE = (ScheduleTaskDao) SpringApplicationContext.getBean("scheduleTaskDao");
		}
		return SINGLETON_INSTANCE;
	}
	
	@SuppressWarnings("unchecked")
	public static List<ScheduleTaskVo> getAllActivos() throws DBDataAccessException {
		ScheduleTaskDao dao = getInstance();
		try{			
			String selectCommand = "SELECT * FROM  " + NAME_TABLE + " WHERE " + FIELD_ESTADO + " = 'AC'";
			if(count++ == 5){
				logger.debug(selectCommand);
				count = 0;
			}
			
			List<?> listRow = dao.getJdbcDao().doQuery(selectCommand, dao, false);
			return (List<ScheduleTaskVo>)listRow;
		}
		catch (DBDataAccessException e) {
			logger.error(" ERROR al intentar leer la tabla " + NAME_TABLE, e);
			throw new DBDataAccessException(e, " Fallo al intentar leer la tabla " + NAME_TABLE);
		}
	}
	
	public static boolean updateAttribute( int idTareaProgramada , String field, final Object value ) throws DBDataAccessException{
		final String updateCommand = String.format("UPDATE %s SET %s = ? WHERE %s = %d", NAME_TABLE 
				, field, FIELD_ID_TAREA_PROGRAMADA, idTareaProgramada);

		logger.debug(updateCommand);
		try {
			int rowsAffected = getInstance().getJdbcDao().doUpdate(new PreparedStatementCreator() {
				public PreparedStatement createPreparedStatement(Connection conn) throws SQLException {
					PreparedStatement m_dbStatement = conn.prepareStatement(updateCommand);
					if( value instanceof String ){
						m_dbStatement.setString(1, (String)value);
					}else
						if( value instanceof Date){
							m_dbStatement.setTimestamp(1, new Timestamp(((Date)value).getTime()));
						}else
							if( value instanceof Integer ){
								m_dbStatement.setInt(1, (Integer)value);
							}else
								if( value instanceof Long ){
									m_dbStatement.setLong(1, (Long)value);
								}
					return m_dbStatement;
				}
			}, true);
			return (rowsAffected > 0);
		}
		catch (DataAccessException exception) {
			throw new DBDataAccessException(exception, updateCommand);
		}
	}


	public Object mapRow(ResultSet result, int rowIndex) throws SQLException {
		ScheduleTaskVo tmpvo = new ScheduleTaskVo();
		tmpvo.setEstado(BasicFunctions.getString(result, FIELD_ESTADO, null));
		tmpvo.setFechaCron(BasicFunctions.getString(result, FIELD_FECHA_CRON, null));
		tmpvo.setIdTareasProgramadas(BasicFunctions.getInt(result, FIELD_ID_TAREA_PROGRAMADA, null));
		tmpvo.setMessage(BasicFunctions.getString(result, FIELD_MENSAJE, null));
		tmpvo.setTarea(BasicFunctions.getString(result, FIELD_TAREA, null));
		tmpvo.setUsuario(BasicFunctions.getString(result, FIELD_USUARIO, null));
		return tmpvo;
	}
}
