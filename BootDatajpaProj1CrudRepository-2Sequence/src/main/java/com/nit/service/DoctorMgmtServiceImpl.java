package com.nit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.DoctorRepo.IDoctorRepo;
import com.nit.Entity.Doctor;
@Service("doctorService")
public class DoctorMgmtServiceImpl implements IDoctorService {
	@Autowired
	private IDoctorRepo doctorRepo;

	@Override
	public String registerDoctor(Doctor doctor) {
		System.out.println("doc id(before save::" + doctor.getDocid());
		Doctor doc = doctorRepo.save(doctor);
		return "Doctor obj is saved with id value" + doc.getDocid();
	}

}
