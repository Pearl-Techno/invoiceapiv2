package com.kenscorp.invoiceapiv1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Main Spring Boot Application class for Invoice API v1.
 * 
 * This class bootstraps the application and configures component scanning,
 * entity scanning, and JPA repositories.
 */
@SpringBootApplication
@ComponentScan("com.kenscorp") // Scans for @Component, @Service, etc.
@EntityScan("com.kenscorp") // Scans for JPA entities in this package
@EnableJpaRepositories("com.kenscorp") // Enables Spring Data JPA repositories
public class Invoiceapiv1Application {

	/**
	 * COMMENTED OUT:
	 * If deploying to a servlet container (e.g., Tomcat), you can uncomment
	 * and use SpringBootServletInitializer to configure the application.
	 *
	 * protected SpringApplicationBuilder configure(SpringApplicationBuilder
	 * application) {
	 * return application.sources(Invoiceapiv1Application.class);
	 * }
	 */

	/**
	 * Main method to run the application standalone (e.g., via mvn
	 * spring-boot:run).
	 */
	public static void main(String[] args) {
		SpringApplication.run(Invoiceapiv1Application.class, args);
	}
}