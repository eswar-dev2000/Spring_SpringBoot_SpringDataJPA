package com.nit.Repo;

import org.springframework.data.repository.CrudRepository;

import com.nit.Entity.Doctor;

public interface IDoctorRepo extends CrudRepository<Doctor,Integer> {

}
