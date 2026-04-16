package com.contravel.common.scheduletask;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;

import org.apache.log4j.Logger;
import org.springframework.scheduling.annotation.Scheduled;

import com.contravel.common.scheduletask.dao.ScheduleTaskDao;
import com.contravel.common.scheduletask.dao.ScheduleTaskVo;

/**
 * 
 * @author 
 * Clase encargada de mandar a ejecutar las tareas que se encuentran programadas en la tabla DPR_TAREAS_PROGRAMADAS
 * 
 */

public class ScheduleTaskManager {
	public static final Logger logger = Logger.getLogger(ScheduleTaskManager.class);

	private int logCounter = 10;
	
	public static String ST_LOADER_CACHE = "CARGAR_CACHE";
	public static String ST_ACTUALIZAR_BD = "ACTUALIZAR_BD";
	public static String CRON_INSTANT_EXECUTE = "AL_INSTANTE";
	public static String ST_LIMPIAR_TABLA_HOTEL = "LIMPIAR_TABLA_HOTEL";

	private HashMap<String, ScheduleTask> m_hashScheculdeTask;

	public ScheduleTaskManager(){
		m_hashScheculdeTask = new HashMap<String, ScheduleTask>();
	}
	
	public void setScheduleTaskMap(HashMap<String, ScheduleTask> hashScheculdeTask){
		m_hashScheculdeTask = hashScheculdeTask;
	}

/** FORMATO CRON

.---------------- minuto (0 - 59) 
|  .------------- hora (0 - 23)
|  |  .---------- día del mes (1 - 31)
|  |  |  .------- mes (1 - 12) O jan,feb,mar,apr ... (los meses en ingl�s)
|  |  |  |  .---- día de la semana (0 - 6) (Domingo=0 o 7) O sun,mon,tue,wed,thu,fri,sat (los d�as en ingl�s) 
|  |  |  |  |
*  *  *  *  *  comando para ser ejecutado

*/

	private boolean match( int t, String cronvalue){
		if( cronvalue.equals("*")) return true;
		if( !cronvalue.contains("/")){
			return Integer.parseInt(cronvalue) == t ;
		}
		String sp[] = cronvalue.split("/");
		if( sp.length != 2 ) return false;
		int numerator = Integer.parseInt(sp[0]);
		int denominator = Integer.parseInt(sp[ 1 ]);
		if( denominator == 0 ) return false;
		return t % denominator == numerator;
	}


	private boolean validateCron( String formatCron, Calendar currentTime){
		if( formatCron.equals(CRON_INSTANT_EXECUTE )) return true;
		String values[] = formatCron.split(" ");
		if( values.length != 5){
			logger.error("Existe una tarea programado con un fromato cron erroneo.");
			return false;
		}
		int hour = currentTime.get(Calendar.HOUR_OF_DAY);
		int minute = currentTime.get(Calendar.MINUTE);
		int dayweek = currentTime.get(Calendar.DAY_OF_WEEK);
		int daymont = currentTime.get(Calendar.DAY_OF_MONTH);
		int mont = currentTime.get(Calendar.MONTH);
		return match(minute, values[ 0 ]) && match(hour, values[ 1 ]) && match(daymont, values[ 2 ]) 
		&& match(mont, values[ 3 ]) && match(dayweek, values[ 4 ]);
	}

	@Scheduled(fixedDelay = 60000)
	public void execute(){
		try{
			if ( (logCounter++ >= 10) ? (logCounter=0) == 0: false)
				logger.info("Ejecutandose ScheduleTaskManager (10) times");
			Calendar currentTime = Calendar.getInstance();  
			currentTime.setTimeInMillis(System.currentTimeMillis());
			ArrayList<ScheduleTaskVo> listScheduleTaks = (ArrayList<ScheduleTaskVo>) ScheduleTaskDao.getAllActivos();
			for( ScheduleTaskVo st : listScheduleTaks ){
				try{
					if ( validateCron(st.getFechaCron(), currentTime) ){
						logger.info("Tarea a procesar: " + st.getTarea()+" "+st.getFechaCron());
						ScheduleTask task = m_hashScheculdeTask.get( st.getTarea() );
						if( task == null ){
							logger.error(" La tarea " + st.getTarea() + " no esta definida ");
							continue;
						}else {
							synchronized ( task ) {
								if( task.isAvailable()){
									task.execute();
								}
							}
						}
						if( st.getFechaCron().equalsIgnoreCase(CRON_INSTANT_EXECUTE)){
							ScheduleTaskDao.updateAttribute(st.getIdTareasProgramadas(), ScheduleTaskDao.FIELD_ESTADO, "EJ");
						}
					}
				}catch (Exception e) {
					e.printStackTrace();
					logger.error(" Exeption SchelduleTaskManager Message:" + e.getMessage() + " Cause:  " + e.getCause());
				}
			}
		}catch (Exception e) {
			logger.error(" Exeption SchelduleTaskManager Message: "+e.getMessage());
			e.printStackTrace();
		}
	}
}
