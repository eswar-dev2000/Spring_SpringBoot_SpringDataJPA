package com.nit;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.controller.PayrollOperationsController;
import com.nit.model.Employee;

@SpringBootApplication
public class BootProj04LayeredAllpicationApplication {

    private final PayrollOperationsController payroll;

    BootProj04LayeredAllpicationApplication(PayrollOperationsController payroll) {
        this.payroll = payroll;
    
    }
	public static void main(String[] args) {
		//creating IOC container
		ConfigurableApplicationContext ctx=SpringApplication.run(BootProj04LayeredAllpicationApplication.class, args);
	//get Controller class obj ref
		PayrollOperationsController controller=(PayrollOperationsController) ctx.getBean("payroll",PayrollOperationsController.class);
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter name:-");
		String name=scn.nextLine();
		System.out.println("Enter Desg:-");
		String desg=scn.next();
		System.out.println("Enter Salary:-");
		double salary=scn.nextDouble();
		System.out.println("Enter DeptNo:-(10,20,30,40..................)");
		int deptno=scn.nextInt();
		//creating Employee class Object
		Employee emp=new Employee();
		emp.setEname(name);
		emp.setJob(desg);
		emp.setDeptno(deptno);
		emp.setSalary(salary);
		//invoke the b.methods
		try {
			List<Employee> resultMsg=controller.showAllEmployeesByDesgs("CLERK","HR","SALESMAN");
			System.out.println(resultMsg);
			}
		
		catch(Exception e) {
			e.printStackTrace();
		
		}
		//close container
		
	ctx.close();
		}// main

}// class
