package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.EmployeeRepo.EmployeeRepo;
import com.nit.enity.Employee;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
  private EmployeeRepo employeeRepo;
	@Override
	public String saveEmployee(Employee dateTime) {
		int idVal=employeeRepo.save(dateTime).getENo();
		return "Employee Object is saved with the id Value::"+idVal;
		
	}

	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepo.findAll();
	}

	

}
