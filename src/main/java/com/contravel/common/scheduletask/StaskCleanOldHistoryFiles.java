package com.contravel.common.scheduletask;

import java.io.File;
import java.util.Date;

import org.apache.log4j.Logger;


public class StaskCleanOldHistoryFiles implements ScheduleTask, Runnable {
	public static final Logger logger = Logger.getLogger(StaskCleanOldHistoryFiles.class);
	private boolean m_running;
	private Thread m_thread;

	public void run() {
		try{
			m_running = false;
			logger.debug("Actividad programada de borrado de Archivos historicos antiguos");

			long antigueda = 60*60*24*15; // quince dias
	        //Obtenemos la ruta del directorio
	        File directorio = new File( "xmlHistorico/"); //actualizar ruta

	        //Cargamos los ficheros
	        File[] ficheros = directorio.listFiles();

	        //Obtenemos la fecha actual
	        Date fechaActual = new Date();

	        //Recorremos todos los ficheros
	        for (int x = 0; x < ficheros.length; x++){
	            //Obtenemos la fecha de últim a modificación del fichero
	            Date fechaFichero = new Date(ficheros[x].lastModified());
	            //Comparamos con la actual
	            long dif = fechaActual.getTime() - fechaFichero.getTime();
	            long difSegundos = dif / 1000;
	            //Si el fichero tiene m�s de los segundos de antFicheros lo borramos
	            if (difSegundos > antigueda){
	            	logger.debug("borrando archivo:"+ficheros[x].getName());
	                ficheros[x].delete();
	            }
	        }
		}catch (Exception e) {
			logger.error("Error en borrado de Archivos historicos antiguos "+e.getMessage());
		}finally{
			m_running = false;
		}
	}
	
	public int execute() {
		if( m_running == false){
			m_running = true;
			m_thread = new Thread(this);
			m_thread.setName(m_thread.getName()+" cleanHistoric");
			m_thread.start();
		}
		return 0;
	}

	public boolean isAvailable() {
		return !m_running;
	}

}
