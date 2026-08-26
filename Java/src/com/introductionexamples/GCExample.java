package com.introductionexamples;

public class GCExample {
	
	static int count=0;
	
	
	{
		count+=1;
	}
	
	
	protected void finalize() {
		
		System.out.println("finalize");
	}
	
	void sample() {
		@SuppressWarnings("unused")
		GCExample osgc=new GCExample();
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GCExample gc1 = new GCExample();
		System.out.println(gc1);
		
		GCExample gc2 = new GCExample();
		System.out.println(gc2);
		
		GCExample gc3 = new GCExample();
		System.out.println(gc3);
		System.out.println(GCExample.count);
		//nullifying 
		gc1=null;
		
		//reassigning
		gc2=gc3;
		
		//out of scope
		gc3.sample();
		
		//anonymous
		new GCExample();
		
		
		
		
		System.gc();

	}

}
