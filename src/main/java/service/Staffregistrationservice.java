package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import model.Staffregistermodel;

public class Staffregistrationservice {
	Dbconnection db=new Dbconnection();
	Connection con=db.dbcon();
	
	
	String create="create table Staffregistration("
			+ "Staffid varchar(5) primary key,"
			+ "Staffname varchar(50),"
			+ "Staffrole varchar(20),"
			+ "password varchar(10),"
			+ "Email varchar(255)"
			+ ")";
	public void create() {
		
		try {
			Statement st=con.createStatement();
			st.executeUpdate(create);
		} catch (SQLException e) {
		System.out.println(e.getMessage());
		}
	
	}
	
	String insert="insert into Staffregistration values(?,?,?,?,?)";
	
	public String insert(Staffregistermodel rm) {
		String result="Register failed....!";
		try {
			PreparedStatement ps=con.prepareStatement(insert);
			ps.setString(1,rm.getId());
			ps.setString(2,rm.getName());
			ps.setString(3,rm.getRole());
			ps.setString(4,rm.getPassword());
			ps.setString(5,rm.getEmail());
			int row=ps.executeUpdate();
			if(row==1) {
				System.out.println("successfully inserted");
				result="Register succesfully ...!";
			}
			
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			result=e.getMessage();
		}
		
		return result;
	}
	

//public static void main(String args[]) {
//	Staffregistrationservice sr=new Staffregistrationservice();
//	sr.create();
//}
}
