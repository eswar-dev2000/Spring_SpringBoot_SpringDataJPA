package com.nit.cfgs;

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
	public LocalTime createtime() {
		System.out.println("ApplicationCfg.createtime()");
		return LocalTime.now();
	}
	@Bean(name="idate")
	public LocalDate createdate() {
		System.out.println("ApplicationCfg.createdate()");
		return LocalDate.now();
	}
	

}
