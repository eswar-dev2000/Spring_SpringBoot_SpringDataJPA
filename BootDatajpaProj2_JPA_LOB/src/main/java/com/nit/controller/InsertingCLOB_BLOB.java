package com.nit.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.nit.BootDatajpaProj2JpaLobApplication;
import com.nit.entity.MarriageSeeker;
import com.nit.service.MarriageMgmtService;

@Component
public class InsertingCLOB_BLOB implements CommandLineRunner {

    

	@Autowired
	private MarriageMgmtService mService;

   
	
	@Override
	public void run(String... args) throws Exception {
		/*Scanner scn = new Scanner(System.in);
		System.out.println("ENter Your Id :");
		int id = scn.nextInt();scn.nextLine();
		System.out.println("Enter Person Name:-");
		String Name = scn.nextLine();
		
		System.out.println("Enter Person Address");
		String Addrs = scn.nextLine();
	
		System.out.println("Enter a photo Path Address:");
		String photo = scn.nextLine();
		
		System.out.println("Enter a Bio path Address");
		String bio = scn.nextLine();
		
		System.out.println("Are You Indain..?(TRUE/");
		boolean indian = scn.nextBoolean();
		// preparing btye[] representing photo contant
		//InputStream is = new FileInputStream(photo);
		FileInputStream is = new FileInputStream(photo);
		byte[] photoData = new byte[is.available()];
		photoData = is.readAllBytes();
		// preparing char[] representing biodata fileContant
		File file = new File(bio);
		FileReader reader = new FileReader(file);
		char[] bioDataContant = new char[(int) file.length()];
		reader.read(bioDataContant);
		
		
		
		// prepare ENtity class obj
		MarriageSeeker seeker = new MarriageSeeker(
		        id, Name, Addrs,
		        LocalDateTime.of(2000, 6, 10, 10, 50),
		        photoData,
		        bioDataContant,
		        indian
		);		System.out.println(mService.registerMarriageSeeker(seeker));
		System.out.println("==============================================");*/
       //Retriving Data 
		Optional<MarriageSeeker> opt=mService.searchSeekerById(2);
		if(opt.isPresent()) {
			MarriageSeeker seeker1=opt.get();
			System.out.println(seeker1.getId()+"       "+seeker1.getName()+"        "+seeker1.isIndian());
			FileOutputStream fos=new FileOutputStream("retrieve_photo.jepg");
			fos.write(seeker1.getPhoto());
			fos.flush();
			FileWriter writer=new FileWriter("Retrieve_biodata.txt");
			writer.write(seeker1.getBiodata());
			writer.flush();
			fos.close();
			writer.close();
			System.out.println("LOB are Rretrieved");
		}else {
			System.out.println("Records are Not Found");
		}
	}

}
