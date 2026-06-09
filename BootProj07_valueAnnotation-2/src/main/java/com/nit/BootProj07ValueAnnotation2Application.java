package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.sbeans.PatientInfo;

@SpringBootApplication
public class BootProj07ValueAnnotation2Application {

	public static void main(String[] args) {
		//Creating IOC container
		ConfigurableApplicationContext ctx=SpringApplication.run(BootProj07ValueAnnotation2Application.class, args);
		//getting patientINfo
		PatientInfo patient=ctx.getBean("pInfo",PatientInfo.class);
		System.out.println(patient);
		ctx.close();
	}

}
