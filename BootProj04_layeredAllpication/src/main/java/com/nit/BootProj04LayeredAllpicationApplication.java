package com.nit;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.controller.PayrollOperationsController;
import com.nit.model.Employee;

@SpringBootApplication
public class BootProj04LayeredAllpicationApplication {

	public static void main(String[] args) {
		//creating IOC container
		ConfigurableApplicationContext ctx=SpringApplication.run(BootProj04LayeredAllpicationApplication.class, args);
	//get Controller class obj ref
		PayrollOperationsController controller=(PayrollOperationsController) ctx.getBean("payroll",PayrollOperationsController.class);
		//invoke the b.methods
		try {
			List<Employee>list=controller.showAllEmployeesByDesgs("CLERK","MANGER","SALESMAN");
			//process the results
			list.forEach(emp->{
				System.out.println(emp);
			});
			}//try
		catch(Exception e) {
			e.printStackTrace();
		
		}
		//close container
		
	ctx.close();
		}// main

}// class
