package com.nit.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.EmployeeReposistory.EmployeeCollectionReposistory;

import com.nit.entiy.EmployeeCollection;
@Service
public class EmployeeMgmtServiceImpl implements EmployeeMgmtService{
  @Autowired
  private EmployeeCollectionReposistory eRepo;
  
	@Override
	public String registerEmployee(EmployeeCollection emp) {
		int idVal=eRepo.save(emp).getEid();
		return "Employee obj is saved with id value::"+idVal;
		
		
	}

}
