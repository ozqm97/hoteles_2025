package com.contravel.common.scheduletask.dao;

public class ScheduleTaskVo {
    private Integer m_idTareasProgramadas;
    private String m_tarea;
    private String m_fechaCron;
    private String m_usuario;
    private String m_estado;
    private String m_message;
    
	public Integer getIdTareasProgramadas() { return m_idTareasProgramadas; }
	public void setIdTareasProgramadas(Integer mIdTareasProgramadas) { m_idTareasProgramadas = mIdTareasProgramadas; }
	public String getTarea() { return m_tarea; }
	public void setTarea(String mTarea) { m_tarea = mTarea; }
	public String getFechaCron() { return m_fechaCron; }
	public void setFechaCron(String mFechaCron) { m_fechaCron = mFechaCron; }
	public String getUsuario() {return m_usuario; }
	public void setUsuario(String mUsuario) { m_usuario = mUsuario; }
	public String getEstado() { return m_estado; }
	public void setEstado(String mEstado) { m_estado = mEstado; }
	public String getMessage() { return m_message; }
	public void setMessage(String mMessage) { m_message = mMessage; }
    
}
