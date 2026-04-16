package com.contravel.common.scheduletask;

public interface ScheduleTask {
    
	public boolean isAvailable();
	public int execute(); 
}
