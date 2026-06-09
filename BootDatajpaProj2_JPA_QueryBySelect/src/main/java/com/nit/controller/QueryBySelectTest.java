package com.nit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.Service.DoctorMgmtService;
import com.nit.Service.DoctorMgmtServiceImpl;
import com.nit.entity.Doctor;

@Component
public class QueryBySelectTest implements CommandLineRunner {
	@Autowired
	private DoctorMgmtService dService;

	@Override
	public void run(String... args) throws Exception {
		dService.showDoctorByIncomeRange(70000.0, 87000.0).forEach(System.out::println);

	}

}
