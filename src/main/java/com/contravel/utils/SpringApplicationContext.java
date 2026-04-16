package com.contravel.utils;

import org.apache.log4j.Logger;
import org.quartz.Scheduler;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringApplicationContext implements ApplicationContextAware {
	public static final Logger logger = Logger.getLogger( SpringApplicationContext.class );
	private static ApplicationContext CONTEXT;
	private static String[] ApplicationContextFiles = new String[0];
	
	public static void setApplicationContextFiles(String[] files) {
		ApplicationContextFiles = (files == null) ? new String[0] : files;
	}

	public void setApplicationContext(ApplicationContext context) throws BeansException {
		CONTEXT = context;
	}

	public synchronized static Object getBean(String beanName) {
		try {
			if (CONTEXT == null) {
				ApplicationContext context = new ClassPathXmlApplicationContext(ApplicationContextFiles);
				return context.getBean(beanName);
			}
			return CONTEXT.getBean(beanName);
		}
		catch (Exception e) {
			logger.error("Error: "+e,e);
			return null;
		}
	}
	
	public void destroy()
	{
		try
		{
			// Get a reference to the Scheduler and shut it down
			System.out.println("Invocando destroy schedulerFactory");
			
			Scheduler scheduler = (Scheduler) SpringApplicationContext.getBean("schedulerFactory");
			scheduler.shutdown(true);
			
			// Sleep for a bit so that we don't get any errors
			Thread.sleep(1000);
			
			
		}catch (Exception e){
			e.printStackTrace();
		}
	}
	
	
}