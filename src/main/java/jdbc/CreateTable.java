package jdbc;

import java.sql.*;
import java.sql.DriverManager;

public class CreateTable {
	
	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company","root","root");
			
			Statement stmt = con.createStatement();
			String query = "create table employee_info(empid varchar(100), name varchar(200),address varchar(230))";
			stmt.executeUpdate(query);
			System.out.println("Table Created Successfully");
		}
		
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
