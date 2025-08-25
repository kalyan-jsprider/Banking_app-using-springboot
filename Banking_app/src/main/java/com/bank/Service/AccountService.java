package com.bank.Service;

import java.util.List;

import com.bank.entity.Account;

public interface AccountService {
	public Account createAccount(Account account);
	public Account getAccountDetailsByAccountNumber(Long accountNumber);
	public List<Account>getAllAccountDetails();
	public Account depositAmount(Long accountnumber,Double Amount);
	public Account withdrawAmount(Long accountnumber,Double Amount);
	public void closeAccount(Long accountNumber);
	

}
