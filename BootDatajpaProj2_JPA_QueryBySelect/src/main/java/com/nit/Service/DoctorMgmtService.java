package com.nit.Service;

import java.util.List;

import com.nit.entity.Doctor;

public interface DoctorMgmtService {
	public List<Doctor> showDoctorByIncomeRange(Double startRange,double endRange);

}
