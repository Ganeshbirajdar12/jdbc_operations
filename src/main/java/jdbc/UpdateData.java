package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class UpdateData {
	
	public static void main(String[] args) {
		
		String name , empid;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Updated name : ");
		name = sc.next();
		
		System.out.print("Enter the empid : ");
		empid = sc.next();
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company" ,"root","root");
			
			Statement stmt = con.createStatement();
			String query = "update employee_info set name ='" + name + "' where empid = '" +empid+"'";
			
			stmt.executeUpdate(query);
			System.out.println("Name updated!");
			
		}
		
		catch(Exception e)
		{
			System.out.println(e);
		}

		sc.close();
		
	}

}
