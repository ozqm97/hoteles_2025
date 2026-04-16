package com.contravel.utils;


import java.util.Calendar;

/**
 * Clase que actua como un cronometro. Ideal para medir tiempos de ejecución de codigos o hilos. 
 * @author GMT
 */

public class Chronometer {
	public long m_iLastStart;
	public long m_iTimeElapsed; // Time acumulado que se ha cronometrado en ejecuciones previas.
	public long m_iTimeStarted; // Tiempo de arranque de la ultima ejecución.
	
	/**
	 * Constructor para inicial un cronometro
	 * @param bStartNow Indica si el cronometro hara un start() durante el constructor 
	 */
	public Chronometer(boolean bStartNow) {
		m_iTimeElapsed = 0;
		m_iLastStart = m_iTimeStarted = bStartNow ? System.currentTimeMillis() : 0; 
	}
	
	/**
	 * Constructor que hace un start() al cronometro.
	 */
	public Chronometer() {
		this(true);
	}
	
	/**
	 * Constructor que hace un start() al cronometro.
	 */
	public Chronometer(long timeStart) {
		m_iTimeElapsed = 0;
		m_iLastStart = m_iTimeStarted = timeStart;
	}
	
	/**
	 * Metodo que indica si el cronometro esta en ejecucion.
	 * @return <code>true</code> si el cronometro esta en ejecución, <code>false</code> en otro caso.
	 */
	public boolean isRunning() {
		return (m_iTimeStarted > 0);
	}
	
	/**
	 * Metodo que regresa un <code>Calendar</code> de la fecha/hora del arranque del ultimo <code>start()</code>.
	 * @return <code>null</code> si no se ha hecho un <code>start()</code>, en otro el <code>Calendar</code> de la fecha/hora<br>
	 * del últim o <code>start()</code>.
	 */
	public long getLastStartInMiliseconds() {
		return m_iLastStart;
	}
	
	public String getStringLastStart() {
		if (m_iLastStart <= 0) return "";
		Calendar c = Calendar.getInstance();
		c.setTimeInMillis(m_iLastStart);
		return String.format("%02d/%02d/%04d %02d:%02d:%02d", c.get(Calendar.DAY_OF_MONTH), c.get(Calendar.MONTH) + 1, c.get(Calendar.YEAR),
				c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), c.get(Calendar.SECOND));
	}
	
	public Calendar getCalendarLastStart() {
		if (m_iLastStart <= 0) return null;
		Calendar c = Calendar.getInstance();
		c.setTimeInMillis(m_iLastStart);
		return c;
	}
	
	/**
	 * Metodo que detiene el cronometro. Posteriormente se puede continuar con el conteo con el metodo <code>resume()</code>.
	 * @see <i>resume()</i>
	 */
	public void stop() {
		if (isRunning()) m_iTimeElapsed += Math.max(0, System.currentTimeMillis() - m_iTimeStarted);
		m_iTimeStarted = 0;
	}
	
	/**
	 * Metodo que resume la ejecución en caso de que este detenido el cronometro. En caso de que la variable <code>bReset<code>
	 * sea <code>true</code> cancela el previo arranque y lo vuelve a iniciar.  
	 * @param bReset Variable que indica si forza o no a reiniciar la ultima ejecucion.
	 */
	public void resume(boolean bReset) {
		if (!isRunning() || bReset)
			m_iTimeStarted = System.currentTimeMillis();
	}
	
	/**
	 * Metodo que reinicia los totalizadores parciales a cero y da inicio al conteo.
	 */
	public void start() {
		m_iTimeElapsed = 0;
		m_iLastStart = m_iTimeStarted = System.currentTimeMillis();
	}
	
	/**
	 * Metodo que cancela el últim o start() en caso de que el cron�metro est� en ejecución.
	 */
	public void cancel() {
		m_iTimeStarted = 0;
	}
	
	/**
	 * Metodo que regresa el tiempo total acumulado en previos conteos, incluyendo el conteo parcial del ultimo arranque<br>
	 * si es que esta en ejecucion
	 * @return
	 */
	public long getTimeInMillis() {
		if (!isRunning()) 
			return m_iTimeElapsed;
		long timeNow = System.currentTimeMillis(); 
		if (timeNow < m_iTimeStarted)
			m_iTimeStarted = timeNow;
		return m_iTimeElapsed + (timeNow - m_iTimeStarted);
	}
}