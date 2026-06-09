package com.nit.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.Service.CollageServiceMgmt;

@Component
public class ManyTOManyAssciationMapping implements CommandLineRunner {
	@Autowired
	private CollageServiceMgmt cService;

	@Override	public void run(String... args) throws Exception {
//		try {
//			cService.saveDataUsingParent();
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//	}
//	try {
//		cService.loadDataUsingParent();
//		
//	}catch(Exception e) {
//		e.printStackTrace();
//	}
		try {
			cService.deleteDataUsingParent();
		}catch(Exception e) {
			e.printStackTrace();
		}
	
	
}
}
