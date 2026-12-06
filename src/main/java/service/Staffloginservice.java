package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Staffregistermodel;

public class Staffloginservice {
	
	Dbconnection dbcon=new Dbconnection();
	Connection con=dbcon.dbcon();
	String create="create table Staffregistration("
			+ "Staffid varchar(5) primary key,"
			+ "Staffname varchar(50),"
			+ "Staffrole varchar(20),"
			+ "password varchar(10),"
			+ "Email varchar(255)"
			+ ")";

	String select="select Staffid,password from Staffregistration where Staffid=? and password=?";
	public String select(Staffregistermodel mod) {
		String result="invalid id or password";
		try {
			PreparedStatement st=con.prepareStatement(select);
			st.setString(1,mod.getId() );
			st.setString(2, mod.getPassword());
			ResultSet set=st.executeQuery();
			
		if(	set.next()) {
			System.out.println("login successfull");
			result="login successfull";
			return result;
		}
			
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			result=e.getMessage();
			return result;
		}
		
		return result;
	}
}
