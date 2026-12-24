package com.staticdata;

public class Blocks {
//
//Static blocks:
	
//	Execute when the class is initialized.
//	Execute only once per class initialization.
//	Multiple static blocks execute in the order they appear in the source code.
//	Static variables and static blocks execute in their declaration order.
	
 
 	
// 	Rule: Static variable initializers and static blocks execute in the order 
//		  they are declared in the class
 
	static {
		System.out.println("Static Block3.");
	}
	static {
		System.out.println("Static Block1.");
	}
	static {
		System.out.println("Static Block2.");
	}
	
	 
	
	{
		System.out.println("instance block.");
	}
	public Blocks() {
		System.out.println("constructor");
	}
	
	public static void main(String[] args) {
	 System.out.println("main method.");
	 Blocks sb= new Blocks();
	}

}
