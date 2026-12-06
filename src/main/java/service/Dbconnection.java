package service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection {
	
	
	
	public Connection dbcon() {
		Connection con=null;
		 try {
			 Class.forName("com.mysql.cj.jdbc.Driver"); 
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/staffmanagement", "root", "root");
		} catch (SQLException | ClassNotFoundException e) {
			System.out.println(e.getMessage());
		}
		
		return con;
	}
	
	

}    			

