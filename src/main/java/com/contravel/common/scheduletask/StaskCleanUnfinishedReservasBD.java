package com.contravel.common.scheduletask;

import org.apache.log4j.Logger;

public class StaskCleanUnfinishedReservasBD implements ScheduleTask, Runnable {
	public static final Logger logger = Logger.getLogger(StaskCleanUnfinishedReservasBD.class);
	private boolean m_running;
	private Thread m_thread;

	public void run() {
		try{
			m_running = false;
			logger.debug("Actividad programada de limpiado de reservaciones no terminadas");
			//HConReservationsDao.deleteReservasByStatus(StatusReservaEnum.STATUS_ACTIVE);
		}catch (Exception e) {
			logger.error("Error en limpiar reservaciones no terminadas "+e.getMessage());
		}finally{
			m_running = false;
		}
	}
	
	public int execute() {
		if( m_running == false){
			m_running = true;
			m_thread = new Thread(this);
			m_thread.setName(m_thread.getName()+" cleanReservas");
			m_thread.start();
		}
		return 0;
	}

	public boolean isAvailable() {
		return !m_running;
	}

}
