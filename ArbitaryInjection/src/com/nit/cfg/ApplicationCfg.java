package com.nit.cfg;


import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
@Configuration
@ComponentScan(basePackages="com.nit.beans")
public class ApplicationCfg {

	public ApplicationCfg() {
		System.out.println("ApplicationCfg.ApplicationCfg()");
	}

	@Bean(name = "itime")
	public LocalTime create() {
		System.out.println("ApplicationCfg.create()::Application Time");
		return LocalTime.now();
	}

	@Bean(name = "idate")
	public LocalDate date() {
		System.out.println("ApplicationCfg.date():: Application Date");
		return LocalDate.now();
	}

}
