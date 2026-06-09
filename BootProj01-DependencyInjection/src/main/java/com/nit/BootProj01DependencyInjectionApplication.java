package com.nit;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nit.sbeans.SeasonFinder;

@SpringBootApplication
public class BootProj01DependencyInjectionApplication {

	@Bean("dt")
	public LocalDate cddate() {
		return LocalDate.now();
	}
	
	
	public static void main(String[] args) {
		
		
		//get IOC container by bootstapping the application
		ApplicationContext ctx=SpringApplication.run(BootProj01DependencyInjectionApplication.class, args);
		//get Target apring bean calss obj
		SeasonFinder finder=ctx.getBean("sf",SeasonFinder.class);
		//invoking b.method
		String result=finder.findSeansonName();
		System.out.println("Season Name:-"+result);
		//close the container
		((ConfigurableApplicationContext) ctx).close();
	}

}
