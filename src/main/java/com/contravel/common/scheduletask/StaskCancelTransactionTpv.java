package com.contravel.common.scheduletask;

import org.apache.log4j.Logger;

import com.contravel.service.CancelTransactionsTpvService;

public class StaskCancelTransactionTpv implements ScheduleTask, Runnable {
	public static final Logger logger = Logger.getLogger(StaskCancelTransactionTpv.class);
	private boolean m_running;
	private Thread m_thread;

	public void run() {
		try{
			m_running = false;
			logger.debug("Cancelar transacciones TPV");
			//Categorias iguala a null y vuelve a consultar los datos
			CancelTransactionsTpvService service = new CancelTransactionsTpvService();
			service.cancelTransactions();

		}catch (Exception e) {
			logger.error("Error en recargar datos de la aplicacion "+e.getMessage());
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
