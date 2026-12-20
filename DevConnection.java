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
@Profile("dev")
@PropertySource("classpath:application-dev.properties")
public class DevConnection implements IDBConnection{
	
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
		
		HikariConfig cnf = new HikariConfig();
		
		String jdbcUrl ="jdbc:mysql://"+host+":"+port+"/"+dbName;
		cnf.setJdbcUrl(jdbcUrl);
		cnf.setUsername(username);
		cnf.setPassword(password);
		
		return new HikariDataSource(cnf);
	}

}
