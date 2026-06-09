package com.nit.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nit.Entity.Person;

public interface PersonRepository extends JpaRepository<Person,Integer>{
	//@Query("SELECT p FROM .pid, p.pname, p.addrs, ph.regno, ph.mobno, ph.provider, ph.numberType FROM Person p INNER JOIN p.contactDetails ph")
	//@Query("SELECT p.pid,p.pname,p.addrs,ph.regno,ph.mobno,ph.provider,ph.numberType FROM Person p RIGHT JOIN p.contactDetails ph")
	//@Query("SELECT p.pid,p.pname,p.addrs,ph.regno,ph.mobno,ph.provider,ph.numberType FROM Person p LEFT JOIN p.contactDetails ph")
	//@Query("SELECT p.pid,p.pname,p.addrs,ph.regno,ph.mobno,ph.provider,ph.numberType From Person p FULL JOIN p.contactDetails ph ")
	//public List<Object[]> fetchDataUsingJoinsByParent();
}
