package com.nit.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.DoctorRepo.DoctorRepository;
import com.nit.entity.Doctor;
@Service
public class DoctorMgmtServiceImpl implements DoctorMgmtService {
@Autowired
private DoctorRepository dRepo;
	@Override
	public List<Doctor> showDoctorByIncomeRange(Double startRange, double endRange) {
				return dRepo.searchDoctorByIncomeRange(endRange, endRange);
	}

}
