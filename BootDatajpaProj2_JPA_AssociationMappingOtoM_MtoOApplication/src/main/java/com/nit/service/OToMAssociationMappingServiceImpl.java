package com.nit.service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.Entity.Person;
import com.nit.Entity.PhoneNumber;
import com.nit.Repo.PersonRepository;
import com.nit.Repo.PhoneNumberRepository;

@Service
public class OToMAssociationMappingServiceImpl implements OToMAssociationMgmtService {
	@Autowired
	private PersonRepository pRepo;
	@Autowired
	private PhoneNumberRepository pnRepo;   
//	@Override
//	public List<Object[]> fetchDataUsingParent() {
//		return pRepo.fetchDataUsingJoinsByParent();
//	}
	


@Override
public List<Object[]> fetchChildToParentJoinsData() {
	return pnRepo.showJoinsDataChildToParent();
	
}




	

//	@Override
//	public void addNewChildToParentById(int pid) {
//		Optional<Person> opt = pRepo.findById(pid);
//		if (opt.isPresent()) {
//			Person p = opt.get();
//			Set<PhoneNumber> childs = p.getContactDetails();
//			PhoneNumber ph = new PhoneNumber(7777777777L, "VodaFone", "Personal");
//			ph.setPersonInfo(p);
//			childs.add(ph);
//			pRepo.save(p);
//			System.out.println("New Child is Added to the Exiting childs of a parent");
//		} else {
//			System.out.println(pid + "Person not found for Operation");
//		}
//	}

	/*
	 * @Override public void saveDataUsingChild() { Person p = new Person("ramesh",
	 * "KNL"); PhoneNumber ph1 = new PhoneNumber(7075040386L, "AIRTEL", "PERSONAL");
	 * PhoneNumber ph2 = new PhoneNumber(9052449844L, "Voda", "YMG");
	 * ph1.setPersonInfo(p); ph2.setPersonInfo(p); Set<PhoneNumber> phones = new
	 * HashSet(); phones.add(ph1); phones.add(ph2); p.setContactDetails(phones);
	 * pnRepo.save(ph1); pnRepo.save(ph2);
	 * System.out.println("person and his associated phoneNumber are saved");
	 * 
	 * }
	 */

	/*
	 * @Override public void loadDataUsingParent() { Iterable<Person> it =
	 * pRepo.findAll(); it.forEach(per -> { System.out.println("Parent::" + per);
	 * 
	 * Set<PhoneNumber> childs = per.getContactDetails();
	 * System.out.println("childsCount::" + childs.size()); childs.forEach(ph -> {
	 * System.out.println("ChildsCount::" + ph.getMobno());
	 * 
	 * });
	 * 
	 * }); }
	 */

	/*
	 * @Override public void loadDataUsingChild() { List<PhoneNumber>
	 * childs=pnRepo.findAll(); childs.forEach(ph-> {
	 * System.out.println("Childs::"+ph); Person p=ph.getPersonInfo();
	 * System.out.println("Parent---->"+p); }); }
	 */

	/*
	 * @Override public String deleteByPersonId(int pid) { Optional<Person> opt =
	 * pRepo.findById(pid); if (opt.isPresent()) { pRepo.delete(opt.get()); return
	 * "Person and His phoneNumber is deleted";
	 * 
	 * } return "Person is Not Found"; }
	 */

	/*
	 * @Override public void saveDataUsingParent() { Person p = new Person("VINNY",
	 * "YMG"); PhoneNumber ph1 = new PhoneNumber(9581030016L, "AIRTEL", "PERSONAL");
	 * PhoneNumber ph2 = new PhoneNumber(7075040386L, "VODA", "OFFICE"); PhoneNumber
	 * ph3 = new PhoneNumber(7075029502L, "JIO", "OFFICAL"); ph1.setPersonInfo(p);
	 * ph2.setPersonInfo(p); ph3.setPersonInfo(p); Set<PhoneNumber> phoneset = new
	 * HashSet(); phoneset.add(ph1); phoneset.add(ph2); phoneset.add(ph3);
	 * p.setContactDetails(phoneset); pnRepo.save(ph1); pnRepo.save(ph2);
	 * pnRepo.save(ph3); System.out.
	 * println("Person and his assoicated PhoneNumber are saved (Child to parent");
	 * }
	 */

}
