package com.oops.encapsulation;

public class BanckAccount {
	
	private String accountHolderName;
	private double balance;
	
	public BanckAccount() {
 	}
	
	public String getAccountHolderName() {
		return accountHolderName;
	}
	
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public String toString() {
		return accountHolderName+" | "+balance;
	}

}
