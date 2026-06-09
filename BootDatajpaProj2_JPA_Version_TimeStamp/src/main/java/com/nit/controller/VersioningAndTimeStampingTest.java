package com.nit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.nit.BootDatajpaProj2JpaVersionTimeStampApplication;
import com.nit.Entity.CallerTune;
import com.nit.service.CallerTuneMgmtServiceImpl;

@Component
public class VersioningAndTimeStampingTest implements CommandLineRunner {

    private final BootDatajpaProj2JpaVersionTimeStampApplication bootDatajpaProj2JpaVersionTimeStampApplication;
	
	@Autowired
	private CallerTuneMgmtServiceImpl callertunemgimp;

    VersioningAndTimeStampingTest(BootDatajpaProj2JpaVersionTimeStampApplication bootDatajpaProj2JpaVersionTimeStampApplication) {
        this.bootDatajpaProj2JpaVersionTimeStampApplication = bootDatajpaProj2JpaVersionTimeStampApplication;
    }

	@Override
	public void run(String... args) throws Exception {
		/*try {
			// INSERT

			CallerTune info = new CallerTune("00 antava mama", "puspha");
			System.out.println(callertunemgimp.saveCallerTuneInfo(info));
		} catch (Exception e) {
			e.printStackTrace();
		}*/
		/*try {
			// UPDATE

			System.out.println(callertunemgimp.updateTuneInfoByid(1, "joome jo patahn1", "pathan"));
		} catch (Exception e) {
			e.printStackTrace();
		}*/
		try {
			System.out.println(callertunemgimp.updateTuneInfoByid(2, "Natu Natu", "RRR"));
			System.out.println(callertunemgimp.showCallerTuneDetailsById(1));
		}catch(Exception q) {
			q.printStackTrace();
		}

	}

}
