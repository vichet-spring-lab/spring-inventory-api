package com.vichet.inventory.Configuration.DataBase;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.PropertySource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
@Profile("staging")
@PropertySource("classpath:application-staging.properties")
public class StagingConnection implements IDBConnection{
	
	
	@Value("${server.db.host}")
	private String host;
	@Value("${server.db.port}")
	private String port;
	@Value("${server.db.dbName}")
	private String dbName;
	@Value("${server.db.username}")
	private String username;
	@Value("${server.db.password}")
	private String password;
	
	
	
	@Bean
	@Override
	public DataSource dataSource() {
		// TODO Auto-generated method stub
		
		String jdbc="jdbc:mysql://"+host+":"+port+"/"+dbName;
		System.out.println(jdbc);
		HikariConfig cnf = new HikariConfig();
		cnf.setJdbcUrl(jdbc);
		cnf.setUsername(username);
		cnf.setPassword(password);
		
		
		
		return new HikariDataSource(cnf);
	}

}
