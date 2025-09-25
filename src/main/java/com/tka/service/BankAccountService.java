package com.tka.service;

import com.tka.dao.BankAccountDao;
import com.tka.entity.BankAccount;

public class BankAccountService {
	BankAccountDao dao = new BankAccountDao();

	public String createAccount(BankAccount account) {

		String msg = dao.createAccount(account);

		return msg;
	}

	public BankAccount showAccounts(int id) {
		BankAccount bc = dao.showAccount(id);
		return bc;
	}

	public String deleteAccount(int id) {
		 String msg = dao.deleteAccount(id);
		 return msg;
	}

	public String updateAccount(int id, String newName, double newBalance) {
		String msg = dao.updateAccount(id, newName, newBalance);
		return msg;
	}

}
