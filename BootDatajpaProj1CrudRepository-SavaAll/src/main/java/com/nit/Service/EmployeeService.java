package com.nit.Service;

import java.util.List;

import com.nit.Entity.Employee;

public interface EmployeeService {
	//public void saveAllEmployees(List<Employee> employees);

	// public Employee getEmployeeById(Integer id);
	// public List<Employee> getAllEmployees();
	// public long getEmployeeCount();
	// public void deleteByEmploeeId(Integer id);
	// public String deleteAllEmployee();
	public boolean checkEmployeeExists(Integer id);
}
