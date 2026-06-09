package com.nit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.entity.BankAccount;
import com.nit.service.BankMgmtService;

@Component
public class LocalMgmtTestRunner implements CommandLineRunner {
	@Autowired
	private BankMgmtService bankService;

	@Override
	public void run(String... args) throws Exception {
		try {
			BankAccount account = new BankAccount("Ramana", "MP", 1000000.00);
			String msg = bankService.openAccount(account);
			System.out.println();

		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			String msg = bankService.withdraw(100000000, 1000.0);
			System.out.println(msg);
			BankAccount account = bankService.showAccountDetails(100000000);
			System.out.println("Account created on::" + account.getCreationTime() + "---------last accessed on"
					+ account.getLastAccessTime() + "-----modified for::" + account.getUpdationCount() + "times");
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			String msg = bankService.deposite(100000000, 5000.0);
			System.out.println(msg);
			BankAccount account = bankService.showAccountDetails(100000000);
			System.out.println("Account created on ::" + account.getCreationTime() + "-----lastly accessed on"
					+ account.getLastAccessTime() + "-----modified for ::" + account.getUpdationCount() + "times");

		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			String msg=bankService.transferMoney(100000004, 100000002, 7000);
			System.out.println(msg);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
