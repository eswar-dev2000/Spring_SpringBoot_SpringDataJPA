package com.nit.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.BankAccount;

public interface BankAccountRepo extends JpaRepository<BankAccount,Long> {

}
