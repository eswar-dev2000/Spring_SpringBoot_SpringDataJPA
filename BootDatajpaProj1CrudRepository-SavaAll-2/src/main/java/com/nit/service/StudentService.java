package com.nit.service;

import java.util.List;

import com.nit.Entity.Student;

public interface StudentService {
	
public void saveAllStudents(List<Student> student);

//public Student getStudentid(Integer id);
//public Student getStudentids(Integer id);
//public Student getStudentid(Integer id);
//public List<Student> getStudentIds(List<Integer> list);

List<Student> getStudentIds(Integer ids);
}
