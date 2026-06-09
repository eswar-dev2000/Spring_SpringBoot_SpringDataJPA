package com.nit.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.Entity.Faculty;

public interface IFacultyReposistory extends JpaRepository<Faculty, Integer> {

}
