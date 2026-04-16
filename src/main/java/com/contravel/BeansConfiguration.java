package com.contravel;


import javax.annotation.PostConstruct;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.contravel.db.hoteles.ParametersHoteles;

@Configuration
@EnableScheduling
@ImportResource({"classpath*:*Context.xml"})
public class BeansConfiguration {

	
	@PostConstruct
	public void loadPropertys() {
		//ResponseCookie.ResponseCookieBuilder
		//ResponseCookieBuilder.
	}
	
	@Bean
	public ParametersHoteles test(){
		return new ParametersHoteles();
	}
	
//	@Bean
//	public CookieSerializer cookieSerializer() {
//		DefaultCookieSerializer serializer = new DefaultCookieSerializer();
//		serializer.setCookieName("JSESSIONID"); 
//		serializer.setCookiePath("/"); 
//		serializer.setDomainNamePattern("^.+?\\.(\\w+\\.[a-z]+)$"); 
//		return serializer;
//	}
	
	@Bean
	public WebMvcConfigurer corsConfigurer() {
		System.out.println("Iniciando spring mvc");
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/**")
						.allowedOrigins("*")
						.allowedMethods("*")
						.allowedHeaders("*");
			}
		};
		
	}
}
