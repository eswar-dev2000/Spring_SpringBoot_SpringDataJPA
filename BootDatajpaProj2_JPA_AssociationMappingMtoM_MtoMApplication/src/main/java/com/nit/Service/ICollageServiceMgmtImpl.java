package com.nit.Service;

import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.Entity.Faculty;
import com.nit.Entity.Student;
import com.nit.Repository.IFacultyReposistory;
import com.nit.Repository.IStudentReposistory;

@Service
public class ICollageServiceMgmtImpl implements CollageServiceMgmt {
	@Autowired
	private IStudentReposistory sRepo;
	@Autowired
	private IFacultyReposistory fRepo;

	@Override
	public void saveDataUsingParent() {
		// creating faculty objects
		Faculty f1 = new Faculty("RAJI", "HYD");
		Faculty f2 = new Faculty("RANI", "BNG");
		Faculty f3 = new Faculty("RAMU", "GOA");
		// preparing students objects
		Student s1 = new Student("ESWAR", "YMG", "KVR");
		Student s2 = new Student("RAMANA", "KNL", "NAY");
		Student s3 = new Student("PARAMESH", "KDM", "DES");
		// assign student to faculty
		f1.getStudentInfo().add(s1);
		f1.getStudentInfo().add(s2);
		f1.getStudentInfo().add(s3);
		f2.getStudentInfo().add(s1);
		f2.getStudentInfo().add(s2);
		f3.getStudentInfo().add(s3);
		// assign Faculty to students
		s1.getFacultyinfo().add(f1);
		s1.getFacultyinfo().add(f2);
		s2.getFacultyinfo().add(f3);
		s2.getFacultyinfo().add(f2);
		s3.getFacultyinfo().add(f1);
		s3.getFacultyinfo().add(f2);
		// save dataUsing parent
		fRepo.save(f1);
		fRepo.save(f2);
		fRepo.save(f3);
		System.out.println("Faculties and the associated student Data is stored or Saved");

	}

	@Override
	public void loadDataUsingParent() {
		Iterable<Faculty> if1=fRepo.findAll();
		if1.forEach(faculty->{
			System.out.println("Parent::"+faculty);
			Set<Student> childs=faculty.getStudentInfo();
			childs.forEach(stud->{
				System.out.println("childs::"+stud);
			
		});
		
	});

}

	@Override
	public void deleteDataUsingParent() {
		Optional<Faculty>otp=fRepo.findById(103);
		if(otp.isPresent()) {
			Faculty fac=otp.get();
			Set<Student> childs=fac.getStudentInfo();
			fac.setStudentInfo(null);
			childs.forEach(ch->{
				ch.setFacultyinfo(null);
				
			});
			fRepo.save(fac);
			System.out.println("Faculty is removed from certain Students");
			
		}
		else {
			System.out.println("Faculty not Found");
		}
	}
}
