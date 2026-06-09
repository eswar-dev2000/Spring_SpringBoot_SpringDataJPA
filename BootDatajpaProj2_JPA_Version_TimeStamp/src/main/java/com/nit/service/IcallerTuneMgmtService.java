package com.nit.service;

import com.nit.Entity.CallerTune;

public interface IcallerTuneMgmtService {
	public String saveCallerTuneInfo(CallerTune info);
	public String updateTuneInfoByid(Integer id,String tuneName,String MovieName);
    public CallerTune showCallerTuneDetailsById(Integer id);

}
