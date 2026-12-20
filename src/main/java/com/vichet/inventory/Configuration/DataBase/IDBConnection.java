package com.vichet.inventory.Configuration.DataBase;

import javax.sql.DataSource;

import org.springframework.context.annotation.Configuration;

@Configuration
public interface IDBConnection {

	
	DataSource dataSource();
	
}
