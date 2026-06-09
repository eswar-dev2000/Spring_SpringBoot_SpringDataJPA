package com.nit.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.Entity.CallerTune;
import com.nit.Repo.ICallerTuneRepo;

@Service
public class CallerTuneMgmtServiceImpl implements IcallerTuneMgmtService {
	
	@Autowired
	private ICallerTuneRepo icallertunerepo;
	

	@Override
	public String saveCallerTuneInfo(CallerTune info) {
     Integer idVal=icallertunerepo.save(info).getTuneid();
		return "CallerTune is Saved with the id"+idVal;
     
	}


	@Override
	public String updateTuneInfoByid(Integer id, String tuneName, String MovieName) {
		Optional<CallerTune> opt=icallertunerepo.findById(id);
		if(opt.isPresent()) {
			CallerTune tt=opt.get();
			tt.setTuneName(tuneName);
			tt.setMovieName(MovieName);
			CallerTune tune=icallertunerepo.save(tt);
			return "object is updated for"+tune.getUpdatedCount()+"times....lastly modified on"+tune.getLastUpdatedon()+"....Created on::"+tune.getServiceOn();
			
		}else {
			return "CallerTune Service is not Found";
		}
	}


	@Override
	public CallerTune showCallerTuneDetailsById(Integer id) {
		
		return icallertunerepo.findById(id).orElseThrow(()->new IllegalArgumentException("Caller tune is not found"));
	}
}


