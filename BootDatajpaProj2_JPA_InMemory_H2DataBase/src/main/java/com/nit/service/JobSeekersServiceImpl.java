package com.nit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.JobSeeker;
import com.nit.jobseekerRepo.JobseekerRepo;

@Service
public class JobSeekersServiceImpl implements JobSeekerService {
 @Autowired
 private JobseekerRepo jsRepo;
	@Override
	public String registerJobSeekerAsGroup(List<JobSeeker> list) {
		System.out.println("JobSeekerMgmtServiceImpl.resigsterJobSeekerAsGroup()");
		Iterable<JobSeeker> savedjs=jsRepo.saveAll(list);
		return list.size()+"jobSeeker are saved";
	}
	@Override
	public Iterable<JobSeeker> showAllJobSeekers() {
		System.out.println("JobSeekerMgmtServiceImpl.showAllJobSeeker()");
		return jsRepo.findAll();
	}
	@Override
	public JobSeeker findById(int id) {
		System.out.println("JobSeekerMgmtServiceImpl.findById()");
		Optional<JobSeeker> otp=jsRepo.findById(id);
		if(otp.isPresent()) {
			return otp.get();
		}else
			throw new IllegalArgumentException ("Id is not Found");
	} 

}
