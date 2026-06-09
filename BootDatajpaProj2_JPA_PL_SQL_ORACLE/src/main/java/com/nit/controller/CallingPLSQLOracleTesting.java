package com.nit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

import com.nit.service.DoctorMgmtService;

public class CallingPLSQLOracleTesting implements CommandLineRunner {
	@Autowired
	private DoctorMgmtService dservice;

	@Override
	public void run(String... args) throws Exception {
		dservice.showDoctorsByIncomeRange(10000, 20000).forEach(System.out::println);

	}

}
