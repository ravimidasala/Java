package com.introductionexamples;


class One{
	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		System.out.println("Class One");
	}
	Two t;
	{
		System.out.println("First class instance");
	}
}

class Two{ 
	One o;
	{
		System.out.println("second class instance");
	}
	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		System.out.println("Two Class");
	}
}
public class IslandOfIsolation {

	public static void main(String[] args) {
		 One o1= new One();
		 Two o2= new Two();
		  
		o1.t=o2;
		o2.o=o1;
		 
		o1=null;
		o2=null;
		
		System.gc();

	}

}
