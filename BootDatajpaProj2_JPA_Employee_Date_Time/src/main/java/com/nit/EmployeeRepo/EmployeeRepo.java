package com.nit.EmployeeRepo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nit.enity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
	@Query(nativeQuery = true, value = "SELECT YEAR(CURRENT_TIMESTAMP)-YEAR(DOB)FROM EMPLOYEE WHERE DESG=:job")
	public List<Integer> getEmployeeAgesByDesg(String job);
}
