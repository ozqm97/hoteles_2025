package com.contravel;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.core.env.Environment;

import com.contravel.lang.VariablesApp;
import com.contravel.service.dao.hoteldo.SearchQuoteRateHotelDoHttp;
import com.contravel.service.dao.restel.SearchAvailabilityRestelDao;
import com.contravel.service.wshoteles.SearchAvailRest;

@Configuration
@PropertySource({ "classpath:application.properties" })
public class PropertiesConfig {
	@Autowired
	private Environment env;
	
	@Bean
	public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
		return new PropertySourcesPlaceholderConfigurer();
	}

	@PostConstruct
	public void data(){
		
		VariablesApp.WS_LOGIN_IRIS = env.getProperty("iris.url.ws.login");
		VariablesApp.WS_CREDIT_MANAGEMENT = env.getProperty("iris.url.ws.credito");
		VariablesApp.rutaXML = env.getProperty("files.url");
		VariablesApp.pathContravel = env.getProperty("url.pathContravel");
		
		String[] wordsArray = env.getProperty("iris.url.ws.credito").split(",");
		
		SearchAvailabilityRestelDao.keyWords = wordsArray;
		SearchQuoteRateHotelDoHttp.keyWords = wordsArray;
		SearchAvailRest.keyWords = wordsArray;
		
	}
}
