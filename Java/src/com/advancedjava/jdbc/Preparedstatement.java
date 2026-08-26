package com.advancedjava.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class Preparedstatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/vcube";
		String user="root";
        String password="root";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			try(Connection con =DriverManager.getConnection(url,user,password);
					Statement s = con.createStatement(); ){
				 
				
				
				
				
				String query="INSERT INTO ravi "+"(id,name) "+"values(?,?);";
				PreparedStatement pre= con.prepareStatement(query);
				 pre.setInt(1,101); 
				 pre.setString(2,"ravi");
				 
//				ResultSet rs = st.executeQuery(query);
				 int c=pre.executeUpdate();
				 
				 System.out.println(c+"rows updated");
				 
				 query="SELECT * FROM ravi";
				 ResultSet rs = s.executeQuery(query);
				 
				
				while(rs.next()) {
					System.out.println("Employee id: "+rs.getInt("id"));
					System.out.println("employee name: "+rs.getString("name"));
					
				}
				
			} 
			
		}catch (ClassNotFoundException e) {
			System.err.println("MySQL Driver not found: " + e.getMessage());
		} catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }

	}

}
