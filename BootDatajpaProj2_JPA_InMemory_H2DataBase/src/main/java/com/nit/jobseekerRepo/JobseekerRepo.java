package com.nit.jobseekerRepo;

import org.springframework.data.repository.CrudRepository;

import com.nit.entity.JobSeeker;

public interface JobseekerRepo extends CrudRepository<JobSeeker,Integer>{

}
