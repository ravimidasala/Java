package com.introductionexamples;

public class InstanceCalling {
	
	static {
		InstanceCalling ic = new InstanceCalling();
		ic.method1();
		ic.method2();
		ic.method3();
		ic.method4();
		}
		
	void method1() {
		System.out.println("Method1 called");
	}
	
	void method2() {
		System.out.println("Method2 called");
	}
	void method3() {
		System.out.println("Method3 called");
	}
	void method4() {
		System.out.println("Method4 called");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
