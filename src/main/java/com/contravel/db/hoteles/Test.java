package com.contravel.db.hoteles;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.contravel.HotelesDBConfig;

public class Test {
	
	@Autowired
	private ParametersHotelesRepository repository;
	
	public Test(com.contravel.utils.JdbcDaoSupportExt test){
		
		System.out.println("inicio");
	}
	
	@PostConstruct
	public void post(){
		
//		ParametersHotelesRepository repository2 = (ParametersHotelesRepository)SpringApplicationContext.getBean("parametersHotelesRepository");
//		
//		ParametersHoteles hotel =  repository.findByNombre("CARGO_SERVICIO_AMEX");
//		
//		System.out.println("test");
		//AnnotationConfigApplicationContext context = SpringApplicationContext.;
						
//		ParametersHoteles h = (ParametersHoteles)SpringApplicationContext.getBean("test");
//		System.out.println(h);
	}
	
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(HotelesDBConfig.class);
		ParametersHotelesRepository h = (ParametersHotelesRepository)context.getBean("parametersHotelesRepository");
		System.out.println(h);
	}

}
