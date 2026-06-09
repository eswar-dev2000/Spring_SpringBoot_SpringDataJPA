package com.nit.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.nit.BootDatajpaProj1CrudRepositorySavaAll2Application;
import com.nit.Entity.Student;
import com.nit.Repo.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService{

    private final BootDatajpaProj1CrudRepositorySavaAll2Application bootDatajpaProj1CrudRepositorySavaAll2Application;
	@Autowired
	private StudentRepository srepo;

    StudentServiceImpl(BootDatajpaProj1CrudRepositorySavaAll2Application bootDatajpaProj1CrudRepositorySavaAll2Application) {
        this.bootDatajpaProj1CrudRepositorySavaAll2Application = bootDatajpaProj1CrudRepositorySavaAll2Application;
    }

//	@Override
//	public void saveAllStudents(List<Student> student) {
//		srepo.saveAll(student);
//		System.out.println("ALL STUDENTS RECORD IS SAVED SUCCESSULLY");
//	}
//
//	public Student getStudentid(Integer id) {
//		Optional<Student> opt=srepo.findById(id);
//		if(opt.isPresent()) {
//			System.out.println("Student Id is found"+id);
//			return opt.get();
//		}
//		else
//			System.out.println("Student id is not found ");
//		return null;
//	}

	@Override
	public List<Student> getStudentIds(Integer ids) {
List<Student> list=(List<Student>)srepo.findAllById(List.of(ids));
return list;
	}

	
	
	
//	@Override
//	public Student getStudentid(Integer id) {
//		Optional<Student> opt=srepo.findById(id);
//		if(opt.isPresent()) {
//			System.out.println("Student element Found in Details"+id);
//			return opt.get();
//		}
//		else {
//		System.out.println("Student details not found");
//		return null;
//		
//		}
	}

	
