package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.sbeans.Employee;

@SpringBootApplication
public class BootProj07BulkMultipleproperotiesInjecton2Application {

	public static void main(String[] args) {
		//creating IOC Contantiner
		ConfigurableApplicationContext ctx=SpringApplication.run(BootProj07BulkMultipleproperotiesInjecton2Application.class, args);
		//geting Bean
		Employee emp=ctx.getBean("employee",Employee.class);
		System.out.println(emp);
		
	}

}
