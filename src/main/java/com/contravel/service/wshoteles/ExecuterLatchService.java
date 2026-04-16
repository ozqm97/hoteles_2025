package com.contravel.service.wshoteles;

import java.util.concurrent.CountDownLatch;

import org.apache.log4j.Logger;

import com.contravel.lang.Chronometer;
import com.contravel.managed.BusquedaHotel;

public class ExecuterLatchService implements Runnable {
	
	public static final Logger logger = Logger.getLogger( ExecuterLatchService.class);

	private CountDownLatch latch;
	private String name;
	private boolean m_running;
	private Thread m_thread;
	private BusquedaHotel managed;
	
	public ExecuterLatchService(CountDownLatch startLatch, String name) {
		super();
		this.latch = startLatch;
		this.name = name;
	}

	public void run() {
		try {
			
			// Going to wait until the signal is being fired.
			logger.debug("Inicio: "+name);
			Chronometer crono = new Chronometer();
			
			managed.busqueda();
			System.out.println("Fin busqueda");
			
			latch.countDown();
			logger.debug("Finaliza, en espera BusquedaHotel.busqueda():"+(crono.getTimeInMillis()/1000d)+"seg.");
			this.latch.await();
			
		} catch (Exception e) {
			logger.debug(e.getMessage(), e);
		}finally{
			m_running = false;
		}
	}
	
	public int execute() {
		if( m_running == false){
			m_running = true;
			m_thread = new Thread(this);
			m_thread.setName(name+":"+m_thread.getName());
			m_thread.start();
		}
		return 0;
	}

	public boolean isAvailable() {
		return !m_running;
	}

	public BusquedaHotel getManaged() {
		return managed;
	}

	public void setManaged(BusquedaHotel managed) {
		this.managed = managed;
	}
}
