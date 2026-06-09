package com.nit.service;

import com.nit.entity.BankAccount;

public interface BankMgmtService {
public String openAccount(BankAccount account);
public String withdraw(long acno,double amount);
public BankAccount showAccountDetails(long acno);
public String deposite(long acno,double amount);
public String transferMoney(long srcAcno,long destAcno,double amount);
}
