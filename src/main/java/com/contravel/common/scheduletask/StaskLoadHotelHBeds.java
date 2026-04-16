package com.contravel.common.scheduletask;

import org.apache.log4j.Logger;

import com.contravel.service.dao.hbeds.HotelsHotelBeds;


public class StaskLoadHotelHBeds implements ScheduleTask, Runnable{
	public static final Logger logger = Logger.getLogger(StaskLoadHotelHBeds.class);
	private boolean m_running;
	private Thread m_thread;

	public void run() {
		try{
			m_running = false;
			System.out.println("ACTUALIZANDO DATOS.....");
			HotelsHotelBeds hoteles = new HotelsHotelBeds();
			hoteles.getHotels();
			

		}catch (Exception e) {
			logger.error("Error en recargar datos de la aplicacion BEDS "+e.getMessage(),e);
		}finally{
			m_running = false;
		}
	}
	
	
	
	public int execute() {
		if( m_running == false){
			m_running = true;
			m_thread = new Thread(this);
			m_thread.setName(m_thread.getName()+" reloadData");
			m_thread.start();
		}
		return 0;
	}

	public boolean isAvailable() {
		return !m_running;
	}

}
