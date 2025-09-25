package com.tka.controller;

import java.util.Scanner;

import com.tka.entity.BankAccount;
import com.tka.service.BankAccountService;
import com.tka.utility.BankAccountUtility;

public class BankAccountController {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BankAccountService service = new BankAccountService();
		BankAccountUtility utility = new BankAccountUtility();
		BankAccount bc = null;
		boolean isContinue = true;
		int id = 0;
		String msg = "";
        System.out.println("--------------Bank Account Management System-------------");
		do {
			System.out.println("=========================================================");
			System.out.println("1. To create new accont.");
			System.out.println("2. Show Account.");
			System.out.println("3. Delete Account.");
			System.out.println("4. Update Account details.");
			System.out.println("0. Exit.");
			int choice = sc.nextInt();
			System.out.println("=========================================================");
			switch (choice) {
			case 1:
				BankAccount bankAccount = utility.takeAccountDetail();
				msg = service.createAccount(bankAccount);
				System.out.println(msg);
				break;
			case 2:
				try {
					System.out.print("Enter the id of account which u want to see : ");
					id = sc.nextInt();
				} catch (Exception e) {
					// e.printStackTrace();
					System.out.println("Enter valid ID.");
				}
				bc = service.showAccounts(id);
				bc.display();
				break;
			case 3:
				try {
					System.out.print("Enter the id of account which u want to delete : ");
					id = sc.nextInt();
				} catch (Exception e) {
					e.printStackTrace();
					System.out.println("Enter valid ID.");
				}
				msg = service.deleteAccount(id);
				System.out.println(msg);
				break;
			case 4:
				try {
					System.out.println("Enter id : ");
					id = sc.nextInt();
					sc.nextLine();
					System.out.println("Enter new name : ");
					String newName = sc.nextLine();
					System.out.println("Enter newBalance : ");
					double newBalance = sc.nextDouble();
					msg = service.updateAccount(id, newName, newBalance);
				} catch (Exception e) {
					e.printStackTrace();
					System.out.println("Enter valid ID.");
				}
				break;
			case 0:
				isContinue = false;
				break;
			default:
				System.out.println("Enter valid number.");
				break;
			}

		} while (isContinue);

		System.out.println("Terminated.........");

	}

}
