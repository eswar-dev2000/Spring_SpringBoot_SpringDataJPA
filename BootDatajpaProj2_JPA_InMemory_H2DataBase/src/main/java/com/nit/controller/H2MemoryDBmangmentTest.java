package com.nit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.entity.JobSeeker;
import com.nit.service.JobSeekerService;

@Component
public class H2MemoryDBmangmentTest implements CommandLineRunner{
@Autowired
private JobSeekerService jsService;
	@Override
	public void run(String... args) throws Exception {
		System.out.println("===============save Objects operation==============");
		try {
			JobSeeker js1=new JobSeeker(1,"Raja", "HYD", "B.sc", 80000.0);
			JobSeeker js2=new JobSeeker(2,"Rani", "MI", "B.Tech", 100000.0);
			JobSeeker js3=new JobSeeker(3,"Ramu", "AP", "MCA", 90000.0);
			JobSeeker js4=new JobSeeker(4,"Raja", "KA", "BE", 70000.0);

			String msg=jsService.registerJobSeekerAsGroup(List.of(js1,js2,js3,js4));
			System.out.println(msg);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		try {
			System.out.println("+================List Objects Opearation======================");
			jsService.showAllJobSeekers().forEach(System.out::println);
		}catch(Exception e) {
			e.printStackTrace();
		}
		try {
			System.out.println(jsService.findById(1));
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
