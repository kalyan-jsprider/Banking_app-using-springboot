package com.bank.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.Account;
import com.bank.repo.AccountRepository;

@Service
public class AccountServiceimpl implements AccountService {
  @Autowired
  AccountRepository repo;
	
	@Override
	public Account createAccount(Account account) {
		 Account saved = repo.save(account);
		return saved;
	}

	@Override
	public Account getAccountDetailsByAccountNumber(Long accountNumber) {
		Optional<Account> account = repo.findById(accountNumber);
		if (account.isEmpty()) {
			throw new RuntimeException("Account is not present");
		}
		Account account_found=account.get();
		return account_found;
		// TODO Auto-generated method stub
	}

	@Override
	public List<Account> getAllAccountDetails() {
		List<Account>loa=repo.findAll();
		
		// TODO Auto-generated method stub
		return loa;
	}

	@Override
	public Account depositAmount(Long accountnumber, Double Amount) {
		Optional<Account> account = repo.findById(accountnumber);
		if (account.isEmpty()) {
			throw new RuntimeException("Account not present");
		}
		Account accountPresent=account.get();
		Double totalBalance= accountPresent.getAccount_balance()+ Amount;
		accountPresent.setAccount_balance(totalBalance);
		repo.save(accountPresent);
		return accountPresent;
		
	}

	@Override
	public Account withdrawAmount(Long accountnumber, Double Amount) {
		Optional<Account> account = repo.findById(accountnumber);
		if (account.isEmpty()) {
			throw new RuntimeException("Account not present");
		}
		Account accountPresent=account.get();
		Double accountBalance =accountPresent.getAccount_balance()-Amount;
		accountPresent.setAccount_balance(accountBalance);
		repo.save(accountPresent);
		return accountPresent;
	}

	@Override
	public void closeAccount(Long accountNumber) {
		getAccountDetailsByAccountNumber(accountNumber);
		repo.deleteById(accountNumber);
		
	}

}
