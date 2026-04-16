package com.contravel.common.scheduletask;

import org.apache.log4j.Logger;

public class StaskCleanHotelesBD implements ScheduleTask, Runnable {
	public static final Logger logger = Logger.getLogger(StaskCleanHotelesBD.class);
	private boolean m_running;
	private Thread m_thread;

	public void run() {
		try{
			m_running = false;
			logger.debug("Actividad programada de limpiado de hoteles");
			//int registros  = HConHotelesDao.cleanTable();
			//logger.debug("Se eliminaron "+registros+" registros");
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
			m_thread.setName(m_thread.getName()+" cleanHotel");
			m_thread.start();
		}
		return 0;
	}

	public boolean isAvailable() {
		return !m_running;
	}

}
