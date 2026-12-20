package com.vichet.inventory.Configuration.DataBase;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
public class DatabaseConfiguration {
	
	
	@Value("${server.db.host}")
	private String hostName;
	@Value("${server.db.port}")
	private String port;
	@Value("${server.db.dbName}")
	private String dbName;
	@Value("${server.db.password}")
	private String password;
	@Value("${server.db.username}")
	private String username;
	@Value("${server.db.pool-size}")
	private int poolSize;
	@Value("${server.db.connection-timeout}")
	private int connectionTimeOut;
	
	
	@Bean
	public DataSource dataSource() {
		
		HikariConfig cnf=new HikariConfig();
		String jdbcUrl="jdbc:mysql://"+hostName+":"+port+"/"+dbName;
		System.out.println(jdbcUrl);
		
		cnf.setJdbcUrl(jdbcUrl);
		cnf.setUsername(username);
		cnf.setPassword(password);
		cnf.setMaximumPoolSize(poolSize);
		cnf.setConnectionTimeout(connectionTimeOut);
		
		
		
		return new HikariDataSource(cnf);
	}

}
