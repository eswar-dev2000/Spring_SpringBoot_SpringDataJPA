package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.Entity.Doctor;
import com.nit.service.IDoctorService;

@SpringBootApplication
public class BootDatajpaProj1CrudRepository2SequenceApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx=SpringApplication.run(BootDatajpaProj1CrudRepository2SequenceApplication.class, args);
		IDoctorService ds=ctx.getBean("doctorService",IDoctorService.class);
		try {
			Doctor doc=new Doctor();
			doc.setDocname("PARAMESH");
			doc.setSpecialization("CHILD");
			doc.setIncome(85000.00);
			String resmsg=ds.registerDoctor(doc);
			System.out.println(resmsg);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		ctx.close();
	}

}
