package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.sbeans.Employee;

@SpringBootApplication
public class BootProj08BulkInjectionByUsingYmlFileApplication {

    private final Employee employee;

    BootProj08BulkInjectionByUsingYmlFileApplication(Employee employee) {
        this.employee = employee;
    }

	public static void main(String[] args) {
		//creating ioc container
	  ConfigurableApplicationContext ctx=	SpringApplication.run(BootProj08BulkInjectionByUsingYmlFileApplication.class, args);
	  //getting sbeans
	  Employee emp1=ctx.getBean("employee",Employee.class);
	  System.out.println(emp1);
		
	}

}
