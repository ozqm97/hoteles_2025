package com.contravel;

import java.util.Properties;

import javax.annotation.PreDestroy;
import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
		basePackages = "com.contravel.db.admin", 
		entityManagerFactoryRef = "adminEntityManagerFactory", 
		transactionManagerRef = "adminTransactionManager")
public class AdminDBConfig {

	private Logger logger = Logger.getLogger(AdminDBConfig.class);
	private EntityManagerFactory emf;

	@Bean
	public LocalContainerEntityManagerFactoryBean adminEntityManagerFactory(@Qualifier("dataSourceAdmin") DataSource adminDS) {
		HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
		vendorAdapter.setGenerateDdl(false);

		LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
		factory.setJpaVendorAdapter(vendorAdapter);
		factory.setPackagesToScan("com.contravel.db.admin");
		factory.setDataSource(adminDS);
		
		 Properties prop = new Properties();
		 prop.setProperty("hibernate.show_sql", "false");
		 prop.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL5InnoDBDialect");
		 factory.setJpaProperties(prop);

		return factory;
	}

	@Bean
	public PlatformTransactionManager adminTransactionManager(@Qualifier("adminEntityManagerFactory") EntityManagerFactory factory) {
		emf = factory;
		return new JpaTransactionManager(factory);
	}

	@PreDestroy
	public void closeEMF() {
		logger.debug("Cerrando conexion");
		emf.close();
	}
}
