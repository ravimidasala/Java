package com.introductionexamples;

public class SampleExample { 
	
	static SampleExample se = new SampleExample();
	
	void method1() { 
		System.out.println("Method1 called.");
	}
	
	static void method2() {
		se.method1();
		System.out.println("Method2 called.");
	}
	
	void method3() {
		method2();
		System.out.println("Method3 called.");
	}
	
	static void method4() {
		se.method3();
		System.out.println("Method4 called.");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SampleExample.method4();

	}

}
