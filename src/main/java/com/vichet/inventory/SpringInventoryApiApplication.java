package com.vichet.inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringInventoryApiApplication {

	public static void main(String[] args) {
		
		SpringApplication app = new SpringApplication(SpringInventoryApiApplication.class);
		
		app.setAdditionalProfiles("prod");
		ConfigurableApplicationContext context = app.run(args);
		
		
		
		for(String name:context.getBeanDefinitionNames()) {
			if(name.contains("org.")) continue;
			System.out.println(name);
		}

		
	}

}
