package com.nit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.Entity.Student;
import com.nit.service.StudentService;
@Component
public class Runner implements CommandLineRunner{
	@Autowired
     private StudentService sService;
	@Override
	public void run(String... args) throws Exception {
	/*	Student s1=new Student("A","CORE JAVA",3500.00);
		Student s2=new Student("B","ADV JAVA",3000.00);
		Student s3=new Student("C","HTML CSS",2000.00);
		Student s4=new Student("D","ORACLE",2500.00);
		List<Student> s=List.of(s1,s2,s3,s4);
		try {
			sService.saveAllStudents(s);
		}getStudemt
		catch(Exception e) {
			e.printStackTrace();
		}*/
//		try {
//			Student stu =sService.getStudentid(10);
//			System.out.println(stu);
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			List<Student> s=sService.getStudentIds(11);
//			System.out.println(s);
//			
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
		try {
			List<Student> s1=sService.getStudentIds(List.of(11,12,13));
			System.out.println(s1);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
