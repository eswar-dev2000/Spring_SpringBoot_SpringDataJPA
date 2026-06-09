package com.nit.cfgs;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages="com.nit.beans")
public class ApplicationCfg {
	public ApplicationCfg() {
		System.out.println("ApplicationCfg.ApplicationCfg()");
	}
	@Bean(name="time")
	public LocalTime time() {
		System.out.println("ApplicationCfg.time()::LocalTime Of Application");
		return LocalTime.now();
		
	}
	@Bean(name="date")
	public LocalDate date() {
		System.out.println("ApplicationCfg.date()::LocalDate Of Application");
		return LocalDate.now();	
	}
	
	@Bean(name="date")
	public LocalDate date1() {
		System.out.println("ApplicationCfg.date1():: LocalDate Of Application1");
		return LocalDate.of(2003, 02,8);
	}

}
