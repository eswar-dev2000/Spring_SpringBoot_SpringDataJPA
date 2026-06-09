package com.nit.service;

import java.util.Optional;

import com.nit.entity.MarriageSeeker;

public interface MarriageMgmtService {
	//public String registerMarriageSeeker(MarriageSeeker seeker);

	public Optional<MarriageSeeker> searchSeekerById(int id);

}
