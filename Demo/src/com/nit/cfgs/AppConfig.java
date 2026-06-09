package com.nit.cfgs;

import java.time.LocalTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
@Configuration
@ComponentScan(basePackages="com.nit.beans")
public class AppConfig {
	public AppConfig() {
		System.out.println("AppConfig.AppConfig()");
	}
	@Bean(name="itime")
	public LocalTime createTime() {
		System.out.println("AppConfig.createTime()");
		return LocalTime.now();
	}

}
