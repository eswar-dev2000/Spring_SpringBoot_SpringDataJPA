package com.nit.cfgs;

import java.time.LocalDateTime;
import java.time.LocalTime;

import com.nit.Student;

public class StudentDetails {

	private Student student;
	
		
		private int age;
		public  StudentDetails(Student stu,int age) {
			this.student=stu;
		     this.age=age;
	      System.out.println("StudentDetails.StudentDetails()");
		
		}
		
		
		public void setAge(int age) {
			this.age = age;
		}
		public String generateWishMessage(String user) {
			System.out.println("WishMessageGenerator.generateWishMessage()");
			int hour=time.getHour();
			System.out.println(LocalDateTime.now());
			if(hour<12)
				return "GOOD MORNING" +user;
			else if(hour<16)
				return "GOOD AFTERNOON"+user+age;
			else if(hour<20)
				return "GOOD EVENING "+user+" "+age;
			else
				return "GOOD NIGHT"+user;
		}

	}

