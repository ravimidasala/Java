package com.arrays;

import java.util.Scanner;

public class EvenOrOddBitwise { 
	    
	    int maxOfThree(int a,int b,int c){

	        return  (a>b)?(b>c)?b:c:(a>c)?a:c;
	    }

	    String evenOrNot(int a){

	        return ((a&1)==0)? "Even":"Odd";
	    }

	    void main(){

	         
	    	Scanner sc = new Scanner(System.in);
	    	
	    	System.out.println("Enter a number for even check : ");
	    	int number=sc.nextInt();
	    	
	    	System.out.println("Enter 3 numbers to ckeck max of three:");
	    	int n1=sc.nextInt();
	    	
	    	int n2=sc.nextInt();
	    	
	    	int n3=sc.nextInt();
	        System.out.println(number+" is : " +evenOrNot(number));
	        
	     System.out.println("Maximum ("+n1+n2+n3+" is "+maxOfThree(n1,n2,n3)); 
	     sc.close();
	        
	    }

	

}
