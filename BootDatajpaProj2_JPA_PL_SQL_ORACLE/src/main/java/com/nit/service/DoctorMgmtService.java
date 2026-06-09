package com.nit.service;

import java.util.List;

import com.nit.entity.Doctor;

public interface DoctorMgmtService {
	public List<Doctor> showDoctorsByIncomeRange(double start,double end);

}
