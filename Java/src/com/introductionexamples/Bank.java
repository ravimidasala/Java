package com.introductionexamples;

public class Bank {
	
	static long    accountNumber=63010100120l;
	
	 
	String holderName;
	double balance;
	String ifsc;
	String branchName;
	long accounNumber;
	
	double checkBalance() {
		return balance;
	}
	
	void deposit(double amount) {
		System.out.println("*********DEPOSIT*********");
		 System.out.println("Before Deposit : "+checkBalance());
		balance+=amount;
		System.out.println(amount+" is deposited.");
		System.out.println("After Deposit : "+checkBalance());
		System.out.println("*************************");
	}
	
	void withdraw(double amount) {
		System.out.println("*********WITHDRAW*********");
		System.out.println("Before Withdraw : "+checkBalance());
		if(checkBalance()<amount) {
			System.out.println("Not sufficient Balance in your account");
		}
		balance-=amount;
		System.out.println(amount+" is withdrawn.");
		System.out.println("After Withdraw : "+checkBalance());
		System.out.println("*************************");
	}
	
	
	public Bank(double balance,String holderName,String ifsc,String branchName) {
		
		this.balance=balance;
		this.branchName=branchName;
		this.ifsc=ifsc;
		this.holderName=holderName;
		accountNumber+=1;
			
	}
	
	void userDetails() {
		System.out.println("Account Number : "+Bank.accountNumber);
		System.out.println("Balance Amount : "+ balance);
		System.out.println("Holder Name : "+ holderName);
		System.out.println("IFSC Number : "+ ifsc);
		System.out.println("Branch Name : "+ branchName);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank user1 = new Bank(2500.00,"karnan","2K300C","CNRBNK");
		 user1.userDetails();
		 double amount=2500;
		 user1.deposit(amount); 
		 user1.withdraw(amount);
		 
		
		System.out.println();
		
		Bank user2 = new Bank(10000.00,"mahaan","320006","ADRBNK");
		user2.userDetails();
		amount=3000; 		System.out.println();
		user2.deposit(amount);
		 		System.out.println();
		user2.withdraw(amount);
		
		
		
	}

}
