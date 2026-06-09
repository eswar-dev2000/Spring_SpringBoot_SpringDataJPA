package com.nit.DoctorRepo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nit.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
	 @Query("FROM Doctor WHERE income>=?1 AND income<=?2")
	// @Query("FROM com.nit.entity.Doctor WHERE income>=?1 AND income<=?2")
	//@Query("FROM Doctor doc WHERE doc.income>=?1 AND doc.income<=?2 ")
	//@Query("SELECT doc FROM Doctor doc WHERE doc.income>=?1 AND doc.income<=?2")
	//@Query("FROM Doctor WHERE income>=? AND income<=?") We Are Getting Here Because Of ?
	
	//@Query("From  Doctor WHERE income>=:start AND income<=:end ")
	public List<Doctor> searchDoctorByIncomeRange(double start, double end);
}
