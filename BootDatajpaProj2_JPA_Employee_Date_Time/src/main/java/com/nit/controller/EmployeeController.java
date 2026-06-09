package com.nit.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.enity.Employee;
import com.nit.service.EmployeeService;

@Component
public class EmployeeController implements CommandLineRunner {
	@Autowired
	private EmployeeService eService;

	@Override
	public void run(String... args) throws Exception {
		/*try {
			Employee emp = new Employee(3, "Rahul", "Hr", LocalDate.now(), LocalTime.now(), LocalDateTime.now());
			String res = eService.saveEmployee(emp);
			System.out.println(res);
		} catch (Exception e) {
			e.printStackTrace();
		}*/
	/*try {
		eService.getAllEmployees().forEach(System.out::println);
	} 
	catch(Exception e) {
		e.printStackTrace();
	}*/
	
	}
}
