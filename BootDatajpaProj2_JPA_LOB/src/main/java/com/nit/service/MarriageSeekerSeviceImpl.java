package com.nit.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.Repo.MarriageSeekerRepository;
import com.nit.entity.MarriageSeeker;

@Service
public class MarriageSeekerSeviceImpl implements MarriageMgmtService {
	@Autowired
	private MarriageSeekerRepository mRepo;

	
	@Override
	public Optional<MarriageSeeker> searchSeekerById(int id) {
		
		return mRepo.findById(id);
	}

	/*@Override
	public String registerMarriageSeeker(MarriageSeeker seeker) {

		return "Marriage Seeker Info is saved with id value" + mRepo.save(seeker).getId();
	}*/

}
