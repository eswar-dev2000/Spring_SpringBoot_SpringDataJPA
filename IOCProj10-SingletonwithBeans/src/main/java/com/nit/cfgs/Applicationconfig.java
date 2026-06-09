package com.nit.cfgs;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages="com.nit.sbeans")

public class Applicationconfig {
	public Applicationconfig() {
		System.out.println("Applicationconfig.Applicationconfig()");
	}
	
	@Bean(name="ldate")

	@Primary
	public LocalDate date() {
		return LocalDate.of(2026,01 , 20);
	}
	
	@Bean(name="ldate1")
	
	public LocalDate date1() {
		return LocalDate.now();
	}
	@Bean(name="ldate2")
	public LocalDate date2() {
		return LocalDate.now();
	}
	@Bean(name="ldate3")
	public LocalDate date3() {
		return LocalDate.now();
	}
	@Bean(name="ltime")
	public LocalTime time() {
		return LocalTime.now();
	}
	
	
	
	

	}


