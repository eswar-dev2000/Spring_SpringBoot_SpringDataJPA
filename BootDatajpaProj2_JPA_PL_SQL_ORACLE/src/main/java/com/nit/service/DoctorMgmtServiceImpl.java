package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.object.StoredProcedure;
import org.springframework.stereotype.Service;

import com.nit.Repo.DoctorRepository;
import com.nit.entity.Doctor;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
@Service
public class DoctorMgmtServiceImpl implements DoctorMgmtService{
	
	@Autowired
	private EntityManager manager;
	

	@Override
	public List<Doctor> showDoctorsByIncomeRange(double start, double end) {
		 StoredProcedureQuery query=manager.createStoredProcedureQuery("P_GET-DOCTORS_BY_INCOME_",Doctor.class);
		 query.registerStoredProcedureParameter(1,Double.class,ParameterMode.IN);
		 query.registerStoredProcedureParameter(2,Double.class,ParameterMode.IN);
		 query.registerStoredProcedureParameter(3,Object.class,ParameterMode.REF_CURSOR);
		 query.setParameter(1, start);
		 query.setParameter(2, end);
		 List<Doctor>list=query.getResultList();
		 
		return list;
	}

}
