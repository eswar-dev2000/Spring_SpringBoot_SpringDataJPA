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
	@Bean(name="itime")
	public LocalTime showTime() {
		System.out.println("ApplicationCfg.showTime()");
		return LocalTime.now();
	}
	@Bean(name="idate")
	public LocalDate showdate() {
		System.out.println("ApplicationCfg.showdate()");
		return LocalDate.now();
	}
	

}
