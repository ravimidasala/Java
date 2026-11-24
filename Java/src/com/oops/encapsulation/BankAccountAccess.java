package com.oops.encapsulation;

 
public class BankAccountAccess {

	public static void main(String[] args) {
 
		BanckAccount ba = new BanckAccount();
		
		ba.setAccountHolderName("Baththa");
		ba.setBalance(0.0);
		
		System.out.println(ba.getAccountHolderName());
		System.out.println(ba.getBalance());
 		
	}

}
