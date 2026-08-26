package com.introductionexamples; 


public class Cricketer {
	static int countryId=91;
	static String countryName="India";
	
	String cricketerName;
	int jerseyNumber;
	public static void main(String[] args) { 
		
		Cricketer[] players=new Cricketer[11];
		
		Cricketer player0=new Cricketer();  
		player0.cricketerName="Rohith Sharma"; 
		player0.jerseyNumber=45;
		
		players[0]=player0;
		
		Cricketer player1=new Cricketer();  
		player1.cricketerName="Virat Kohli"; 
		player1.jerseyNumber=18;
		players[1]=player1;
		
		Cricketer player2=new Cricketer();  
		player2.cricketerName="Arshdeep Singh"; 
		player2.jerseyNumber=2;
		players[2]=player2;
		
		Cricketer player3=new Cricketer();  
		player3.cricketerName="Abhishek Sharma"; 
		player3.jerseyNumber=4;
		players[3]=player3;
		
		Cricketer player4=new Cricketer();  
		player4.cricketerName="Washington Sundar"; 
		player4.jerseyNumber=5;
		players[4]=player4;
		
		Cricketer player5=new Cricketer();  
		player5.cricketerName="Sanju Samson (wk)"; 
		player5.jerseyNumber=9;
		players[5]=player5;
		
		Cricketer player6=new Cricketer();  
		player6.cricketerName="Axar Patel (vc)"; 
		player6.jerseyNumber=20;
		players[6]=player6;
		
		Cricketer player7=new Cricketer();  
		player7.cricketerName="Ishan Kishan (wk)"; 
		player7.jerseyNumber=22;
		players[7]=player7;
		
		Cricketer player8=new Cricketer();  
		player8.cricketerName="Tilak Varma (vc)"; 
		player8.jerseyNumber=25;
		players[8]=player8;
		
		Cricketer player9=new Cricketer();  
		player9.cricketerName="Shubman Gill (c, ODI)"; 
		player9.jerseyNumber=77;
		players[9]=player9;
		
		Cricketer player10=new Cricketer();  
		player10.cricketerName="Jasprit Bumrah"; 
		player10.jerseyNumber=93;
		players[10]=player10;
		
		
		for(Cricketer player:players) { 
			
			System.out.println("**************************");
			System.out.println("CountryId : " +countryId);
			System.out.println("Country Name : " +countryName);
			System.out.println("Cricketer  Name : " +player.cricketerName);
			System.out.println("Jersey Number : " +player.jerseyNumber);
			System.out.println("**************************");
			  
			
		} 
	}

}
