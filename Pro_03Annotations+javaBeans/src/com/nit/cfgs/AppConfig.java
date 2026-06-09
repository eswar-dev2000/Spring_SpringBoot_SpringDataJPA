package com.nit.cfgs;

import java.time.LocalDate;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.nit.beans")
public class AppConfig {
	public AppConfig() {
		System.out.println("AppConfig.AppConfig()");
	}

	@Bean(name = "edate")
	public LocalDate createdate() {
		System.out.println("Appconfig.createDate()");
		return LocalDate.now();
	}

}
