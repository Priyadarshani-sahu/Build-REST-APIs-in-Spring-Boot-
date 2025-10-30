package com.springApi.LearingRestAPIs;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;

@SpringBootApplication
public class LearingRestApIsApplication {

	public static void main(String[] args) {
		SpringApplication.run(LearingRestApIsApplication.class, args);
	}

	@Bean
	CommandLineRunner testConnection(DataSource dataSource) {
		return args -> {
			try {
				String url = dataSource.getConnection().getMetaData().getURL();
				String user = dataSource.getConnection().getMetaData().getUserName();
				System.out.println(" Successfully connected to database!");
				System.out.println(" URL: " + url);
				System.out.println(" User: " + user);
			} catch (Exception e) {
				System.out.println(" Database connection failed!");
				e.printStackTrace();
			}
		};
	}
}
