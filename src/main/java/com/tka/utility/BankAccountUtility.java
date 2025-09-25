package com.tka.utility;

import java.util.Scanner;

import com.tka.entity.BankAccount;

public class BankAccountUtility {
	Scanner scanner = new Scanner(System.in);

	public BankAccount takeAccountDetail() {
		System.out.print("Enter Account Number: ");
		String accountNumber = scanner.nextLine();

		System.out.print("Enter Account Holder Name: ");
		String accountHolderName = scanner.nextLine();

		System.out.print("Enter Account Balance: ");
		double accountBalance = Double.parseDouble(scanner.nextLine());

		System.out.print("Enter Account Type (e.g., Savings/Current): ");
		String accountType = scanner.nextLine();

		System.out.print("Enter Created Date (YYYY-MM-DD): ");
		String createdAt = scanner.nextLine();

		System.out.print("Enter Branch: ");
		String branch = scanner.nextLine();

		System.out.print("Enter IFSC Code: ");
		String ifscCode = scanner.nextLine();

		BankAccount bankAccount = new BankAccount(accountNumber, accountHolderName, accountBalance, accountType,
				createdAt, branch, ifscCode);

		return bankAccount;
	}
	
	

}
