package com.patterns; 
public class PatternWithName {
	
	void main() {
		
		String name="kohli";
		
		char[][] arr=new char[5][5];
		
		int n=arr.length;
		char cha='a';
		
		for(int i=0;i<n;i++) {
			
			for(int j=0;j<n;j++) {
				
				 if(i==0  && (j==0||j==n-1)) {
					 arr[i][j]=name.charAt(i);
				 }else if(i==1 && (j==1 || j==n-2)) {
					 arr[i][j]=name.charAt(i);

				 }else if(i==n/2 && j==n/2) {
					 arr[i][j]=name.charAt(i);

				 }else if(i==3 && (j==1 || j==n-2)) {
					 arr[i][j]=name.charAt(i);

				 }else if(i==4 && (j==0||j==n-1)) {
					 arr[i][j]=name.charAt(i);

				 }else {
					 arr[i][j]=cha;
					 cha++;

				 }
					 
				
			}
			
		}
		
 		for(char[] ch:arr) {
			for(char c:ch) {
				System.out.print(c+" ");
			}
			System.out.println();
		}
		
	}

}
