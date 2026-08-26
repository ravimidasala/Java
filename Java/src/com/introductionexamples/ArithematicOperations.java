package com.introductionexamples;

public class ArithematicOperations {
	
	static int a=10;
	static int b=5;
	
	static void addition() {
		ArithematicOperations ao=new ArithematicOperations();
		System.out.println("Addition : "+(a+b));
		ao.substraction();
		
	}
	
	static void multiplication() {
		ArithematicOperations ao = new ArithematicOperations();
		System.out.println("Multiplication : "+(a*b));
		ao.division();
	}
	
	void substraction() {
		multiplication();
		System.out.println("Substraction : "+(a-b));
	}
	
	void division() {
		
		System.out.println("Division : "+(a/5));
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		addition();

	}

}
