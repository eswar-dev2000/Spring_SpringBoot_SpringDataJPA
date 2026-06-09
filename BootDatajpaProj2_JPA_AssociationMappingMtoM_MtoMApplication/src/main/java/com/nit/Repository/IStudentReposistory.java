package com.nit.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.Entity.Student;

public interface IStudentReposistory extends JpaRepository<Student, Integer> {

}
