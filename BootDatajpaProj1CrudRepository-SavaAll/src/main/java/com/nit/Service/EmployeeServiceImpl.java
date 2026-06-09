package com.nit.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.Entity.Employee;
import com.nit.Repo.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepository repo;

	
	@Override
	public boolean checkEmployeeExists(Integer id) {
        repo.existsById(id);
		
		return repo.existsById(id);
	}

	/*
	 * @Override public String deleteAllEmployee() { Iterable<Employee>
	 * list=repo.findAll(); repo.deleteAll(); return "Deleted Successfully"+list; }
	 */

	/*
	 * @Override public void deleteByEmploeeId(Integer id) { repo.deleteById(id); }
	 */

	/*
	 * @Override public long getEmployeeCount() {
	 * 
	 * return repo.count(); }
	 */

	/*
	 * @Override public List<Employee> getAllEmployees() { List<Employee>
	 * list=(List<Employee>)repo.findAll();
	 * 
	 * return list; }
	 */

	/*@Override
	public void saveAllEmployees(List<Employee> employees) {
		repo.saveAll(employees);
		System.out.println("All Employees saved successfully");
	}*/

	/*public Employee getEmployeeById(Integer id) {
		Optional<Employee> opt = repo.findById(id);
		if (opt.isPresent()) {
			return opt.get();
		} else {
			throw new RuntimeException("Employee is not Found");
		}*/

}
