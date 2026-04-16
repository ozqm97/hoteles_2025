package com.contravel.email;


import org.apache.log4j.Logger;

import com.contravel.common.scheduletask.ScheduleTask;


public class StaskSendMail implements ScheduleTask, Runnable {
	public static final Logger logger = Logger.getLogger(StaskSendMail.class);
	private boolean m_running;
	private Thread m_thread;
	private boolean m_active;
	
	public StaskSendMail() {
		m_active = true;
	}
	
	public StaskSendMail(boolean active) {
		m_active = active;
	}

	public void run() {
		try{
			m_running = false;
			logger.debug("Actividad programada envio de e-mails");
			new MailSenderExecuter().sendEnqueuedMail();
		}catch (Exception e) {
			logger.error("Error en envio mails hoteles "+e.getMessage());
		}finally{
			m_running = false;
		}
	}
	
	public int execute() {
		if( !m_running && m_active){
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
