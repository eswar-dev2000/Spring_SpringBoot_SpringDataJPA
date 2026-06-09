package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.nit.dao.IEmployeeDAO;
import com.nit.model.Employee;
@Service("empService")
public class EmployeeServiceImpl implements IEmployeeService{
	@Autowired
	@Qualifier("empMySQLDAO")
private IEmployeeDAO dao;

	@Override
	public List<Employee> fetchAllEmployeesByDesgs(String desg1, String desg2, String desg3) throws Exception {
		//convert into desg to uppercase letters
		//use dao
		List<Employee>list=dao.getEmployeeByDesgs(desg1,desg2,desg3);//b.logic methods
		return list;
	}//method close

}//class
