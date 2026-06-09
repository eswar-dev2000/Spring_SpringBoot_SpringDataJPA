package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.sbeans.Company;

@SpringBootApplication
public class BootProj07BulkproperotiesInjectonApplication {

	public static void main(String[] args) {
		//creating IOC container
	ConfigurableApplicationContext ctx=	SpringApplication.run(BootProj07BulkproperotiesInjectonApplication.class, args);
	//getting beans
	Company company=ctx.getBean("comp",Company.class);
	System.out.println(company);
	}

}
