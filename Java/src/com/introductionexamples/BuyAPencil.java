package com.introductionexamples;

public class BuyAPencil {
	
	 static int totalpencilsBuy(int amount,int unitCost) {
		 return amount/unitCost;
	 }
	 
	 static int remainingAmount(int amount,int unitCost) {
		 return amount%unitCost;
	 }
	
	public static void main(String[] args) {
		 
		int amount=100;
		int unitCost=7;  
		System.out.println("User Buys : "+totalpencilsBuy(amount, unitCost)+" Pencils");
		System.out.println("After buying "+totalpencilsBuy(amount, unitCost)+" pencils  remains ₹"
		+remainingAmount(amount,unitCost));
		

	}

}
