package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.Entity.Doctor;
import com.nit.Repo.IDoctorRepo;
import com.nit.service.IDoctorService;

@SpringBootApplication
public class BootDatajpaProj1CrudRepositoryApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(BootDatajpaProj1CrudRepositoryApplication.class,
				args);
		 IDoctorService bean = ctx.getBean("doctorService", IDoctorService.class);
		try {
			Doctor doctor = new Doctor();
			doctor.setDocName("Joy");
			doctor.setSpecialization("Pandago");
			doctor.setIncome(89000.00);
			String resmsg = bean.registerDoctor(doctor);
			System.out.println(resmsg);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ctx.close();
	}

}
