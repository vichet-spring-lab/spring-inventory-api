package com.vichet.inventory;

import javax.sql.DataSource;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.zaxxer.hikari.HikariDataSource;

@SpringBootApplication
public class SpringInventoryApiApplication {

	public static void main(String[] args) {
		
		ConfigurableApplicationContext context= SpringApplication.run(SpringInventoryApiApplication.class, args);
	      
	        

		
	}

}
