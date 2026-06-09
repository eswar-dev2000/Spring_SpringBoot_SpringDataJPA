package com.nit.runner;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.service.OToMAssociationMgmtService;

@Component
public class Runner implements CommandLineRunner {
	@Autowired
	private OToMAssociationMgmtService service;

	@Override
	public void run(String... args) throws Exception {
		//service.saveDataUsingParent();
		//service.saveDataUsingChild();
		// service.loadDataUsingParent();
		// service.loadDataUsingChild();
		 //service.deleteByPersonId(8);
		//service.addNewChildToParentById(6);
//		service.fetchDataUsingParent().forEach(row->{
//			for (Object val:row) {
//				System.out.print(val+"  ");
//		
//			}System.out.println();
//		});
//		
		service.fetchChildToParentJoinsData().forEach(row->
		{
			System.out.println(Arrays.toString(row));
			});
		
		
	}

}
