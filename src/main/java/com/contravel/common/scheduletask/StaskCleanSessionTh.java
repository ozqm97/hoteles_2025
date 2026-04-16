package com.contravel.common.scheduletask;

import org.apache.log4j.Logger;

import com.contravel.database.logic.HTSSessionesDao;

public class StaskCleanSessionTh implements ScheduleTask, Runnable {
	public static final Logger logger = Logger.getLogger(StaskCleanSessionTh.class);
	private boolean m_running;
	private Thread m_thread;

	public void run() {
		try{
			m_running = false;
			logger.debug("Actividad programada de limpiado Sesiones Th");
			int registros  = HTSSessionesDao.expireRecords();
			logger.debug("Se expiraron "+registros+" registros");
		}catch (Exception e) {
			logger.error("Error en limpiar tabla de hoteles "+e.getMessage());
		}finally{
			m_running = false;
		}
	}
	
	public int execute() {
		if( m_running == false){
			m_running = true;
			m_thread = new Thread(this);
			m_thread.setName(m_thread.getName()+" cleanSessionTh");
			m_thread.start();
		}
		return 0;
	}

	public boolean isAvailable() {
		return !m_running;
	}

}
