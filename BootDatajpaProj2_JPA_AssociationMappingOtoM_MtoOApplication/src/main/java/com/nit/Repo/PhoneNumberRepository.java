package com.nit.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nit.Entity.PhoneNumber;

import jakarta.persistence.NamedQuery;

public interface PhoneNumberRepository extends JpaRepository<PhoneNumber, Integer> {
	//@Query("SELECT ph.regno,ph.mobno,ph.provider,ph.numberType,p.pid,p.pname,p.addrs FROM PhoneNumber ph INNER JOIN ph.personInfo p")
	@Query("SELECT ph.numberType,ph.provider,ph.mobno,ph.regno,p.pid,p.pname,p.addrs FROM PhoneNumber ph RIGHT JOIN ph.personInfo p")
	public List<Object[]> showJoinsDataChildToParent();
}
