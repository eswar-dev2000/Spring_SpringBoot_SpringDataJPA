package com.nit.Repo;

import org.springframework.data.repository.CrudRepository;

import com.nit.Entity.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Integer> {

}
