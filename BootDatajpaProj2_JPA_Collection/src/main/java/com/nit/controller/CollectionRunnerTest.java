package com.nit.controller;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.Service.EmployeeMgmtService;

import com.nit.entiy.EmployeeCollection;
@Component
public class CollectionRunnerTest implements CommandLineRunner {
@Autowired
private EmployeeMgmtService eService;
	@Override
	public void run(String... args) throws Exception {
		try {
			List<String> friendsList=List.of("RAMANA","PARAMESH","ESHWAR");
			Set<Long> phoneList=Set.of(9581030016L,7075029502L,7075040386L);
			Map<String,String> idDetailsMap=Map.of("AADHAR","3231RAMANA","PASSPORT","518360ABCD");
			EmployeeCollection emp1=new EmployeeCollection("Ramana","BNG",friendsList,phoneList,idDetailsMap);
			String msg=eService.registerEmployee(emp1);
			System.out.println(msg);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
