package com.tka.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "BankAccount", schema = "batch407")
public class BankAccount {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(unique = true, nullable = false)
	private String accountNum;
	@Column(nullable = false)
	private String accHolderName;
	
	private double balance;
	@Column(nullable = false)
	private String accType;
	@Column(nullable = false)
	private String createdAt;
	@Column(nullable = false)
	private String branch;
	@Column(nullable = false)
	private String IFCCode;

	public BankAccount() {
		super();
	}

	public BankAccount(int id, String accountNum, String accHolderName, double balance, String accType,
			String createdAt, String branch, String iFCCode) {
		super();
		this.id = id;
		this.accountNum = accountNum;
		this.accHolderName = accHolderName;
		this.balance = balance;
		this.accType = accType;
		this.createdAt = createdAt;
		this.branch = branch;
		IFCCode = iFCCode;
	}

	public BankAccount(String accountNum, String accHolderName, double balance, String accType, String createdAt,
			String branch, String iFCCode) {
		super();
		this.accountNum = accountNum;
		this.accHolderName = accHolderName;
		this.balance = balance;
		this.accType = accType;
		this.createdAt = createdAt;
		this.branch = branch;
		IFCCode = iFCCode;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAccountNum() {
		return accountNum;
	}

	public void setAccountNum(String accountNum) {
		this.accountNum = accountNum;
	}

	public String getAccHolderName() {
		return accHolderName;
	}

	public void setAccHolderName(String accHolderName) {
		this.accHolderName = accHolderName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public String getAccType() {
		return accType;
	}

	public void setAccType(String accType) {
		this.accType = accType;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getIFCCode() {
		return IFCCode;
	}

	public void setIFCCode(String iFCCode) {
		IFCCode = iFCCode;
	}

	public void display() {

		System.out.println("ID : "+id);
		System.out.println("Account number : "+accountNum);
		System.out.println("Account Holder name : "+accHolderName);
		System.out.println("Balance : "+balance);
		System.out.println("Account Type : "+accType);
		System.out.println("created At : "+createdAt);
		System.out.println("Branch : "+branch);
		System.out.println("IFC Code : "+IFCCode);

	}
}
