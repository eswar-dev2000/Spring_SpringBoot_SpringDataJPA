package com.nit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.nit.Repo.IDoctorRepository;
import com.nit.entity.Doctor;

@Service

public class IDoctorServiceImpl implements IDoctorService {
	@Autowired
	private IDoctorRepository iDoctorRepo;

	@Override
	public void showDataThroughPagination(int pageSize) {
		
		
	}

}
