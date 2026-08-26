package com.advancedjava.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class IdbcConnector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url="jdbc:mysql://localhost:3306/vcube";
		String user="root";
        String password="root";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			try(Connection con =DriverManager.getConnection(url,user,password);
					 Statement st=con.createStatement();){
				
//				String query="CREATE TABLE ravi ( " +
//                        "id INT PRIMARY KEY, " +
//                        "name VARCHAR(20) " +
//                        ")";
				
				String query="select empno,ename from emp;";
				
//				int count = st.executeUpdate(query);
				
//				executeQuery gives a result set type data
				ResultSet rs = st.executeQuery(query);
				
				while(rs.next()) {
					System.out.println("Employee id: "+rs.getInt("empno"));
					System.out.println("employee name: "+rs.getString("ename"));
					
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
