package com.nit.Repo;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
//import org.springframework.data.repository.ListCrudRepository;

import com.nit.Entity.Student;

public interface StudentRepository extends CrudRepository<Student, Integer>{

	

}
