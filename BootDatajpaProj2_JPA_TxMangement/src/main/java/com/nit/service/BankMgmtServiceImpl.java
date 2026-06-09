package com.nit.service;

import java.beans.Transient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.Repo.BankAccountRepo;
import com.nit.entity.BankAccount;

import jakarta.transaction.Transactional;

@Service
public class BankMgmtServiceImpl implements BankMgmtService {
	@Autowired
	private BankAccountRepo accountRepo;

	@Override
	public String openAccount(BankAccount account) {
		account.setCreatedBy(System.getProperty("user.name"));
		long acno = accountRepo.save(account).getAccNo();
		return "Bank Account is Opened Having AccountNumber::" + acno;

	}

	@Override
	public String withdraw(long acno, double amount) {
		BankAccount account = accountRepo.findById(acno).orElseThrow(() -> new RuntimeException("Invaild acno"));
		account.setBalance(account.getBalance() - amount);
		account.setUpdatedBy(System.getProperty("user.name"));
		accountRepo.save(account);
		return amount + "amount is withdraw from the account number ::" + acno;
	}

	@Override
	public BankAccount showAccountDetails(long acno) {
		BankAccount account = accountRepo.findById(acno).orElseThrow(() -> new RuntimeException("Invaild account"));
		return account;
	}

	@Override
	public String deposite(long acno, double amount) {
		BankAccount account = accountRepo.findById(acno).orElseThrow(() -> new RuntimeException("Invaild account"));
		account.setBalance(account.getBalance() + amount);
		account.setUpdatedBy(System.getProperty("user.name"));
		accountRepo.save(account);
		return amount + "amount is deposited into the account number::" + acno;
	}

	@Override
	@Transactional
	public String transferMoney(long srcAcno, long destAcno, double amount) {
		withdraw(srcAcno, amount);
		deposite(destAcno, amount);
		return amount + "amount is transfered from" + srcAcno + "to" + destAcno;
	}

}
