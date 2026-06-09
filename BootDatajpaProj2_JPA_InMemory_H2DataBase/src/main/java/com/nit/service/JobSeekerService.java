package com.nit.service;

import java.util.List;

import com.nit.entity.JobSeeker;

public interface JobSeekerService {
	public String registerJobSeekerAsGroup(List<JobSeeker> list);
	public Iterable<JobSeeker> showAllJobSeekers();
	public JobSeeker findById(int id);
}
