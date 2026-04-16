package com.contravel.common.scheduletask;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

public class TimeCounter implements Runnable {
	public static final Logger logger = Logger.getLogger(TimeCounter.class);
	private boolean m_running;
	private Thread m_thread;
	
	private HttpSession session;
	
	private String user;
	private String agency;
	private List<TimeCounter> sessionList;
	private String detail;

	public TimeCounter(HttpSession session, String user, List<TimeCounter> sessionList) {
		this.session = session;
		this.user = user;
		this.sessionList = sessionList;
	}

	public void run() {
		try{
			//m_running = false;
			logger.debug("Contador tiempo session:"+user);
			//int registros  = HConHotelesDao.cleanTable();
			//logger.debug("Se eliminaron "+registros+" registros");
			
			long count = 0;
			
			long last = session.getLastAccessedTime();
			
			Thread.sleep(1000);
			
			do{
				last = session.getLastAccessedTime();
				
				count = session.getMaxInactiveInterval() - ((System.currentTimeMillis() - last)/1000);
				
				if(count < 100){
					logger.debug(user+":"+m_thread.getName()+" : "+count+" seg");
				}
				
				
//				long start, end, took;
//				
//				start = System.currentTimeMillis();
				
				if(count > 120){
					Thread.sleep(210*1000);
				}else if(count >= 52){
					Thread.sleep(40*1000);
				}else if(count > 2){
					Thread.sleep(10*1000);
				}
				
//				end = System.currentTimeMillis();
//				took = end -start;
//				
//				System.out.println ("Took: " + took);
				
				
			}while(count > 2);
			
			logger.debug("Finaliza session:"+m_thread.getName());
			
		}catch (Exception e) {
			logger.error("Error al ejecutar conteo "+user+" "+e.getMessage());
		}finally{
			m_running = false;
			sessionList.remove(this);
		}
	}
	
	public int execute() {
		if( m_running == false){
			m_running = true;
			sessionList.add(this);
			m_thread = new Thread(this);
			m_thread.setName(user+":"+m_thread.getName()+" countSession");
			m_thread.start();
		}
		return 0;
	}

	public boolean isAvailable() {
		return !m_running;
	}
	
	public long getSeconds(){
		
		long count = 0;
		
		try{
		
			long last = session.getLastAccessedTime();
			
			count = session.getMaxInactiveInterval() - ((System.currentTimeMillis() - last)/1000);
		
		
		}catch (Exception e) {
			logger.error("Error al obtener conteo "+user+" "+e.getMessage());
		}
		
		return count;
	}
	
	public String getName(){
		if(m_thread != null){
			return m_thread.getName();
		}
		
		return "";
	}

	public String getDetail() {
		return detail;
	}

	public void setDetail(String detail) {
		this.detail = detail;
	}

	public String getAgency() {
		return agency;
	}

	public void setAgency(String agency) {
		this.agency = agency;
	}
	
	

}
