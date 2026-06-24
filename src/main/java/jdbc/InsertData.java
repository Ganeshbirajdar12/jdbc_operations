package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class InsertData {
	public static void main(String[] args) {
		
		String empid , name,address;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the Empid : ");
		empid = sc.next();
		
		System.out.print("Enter the name of employee : ");
		name = sc.next();
		
		System.out.print("Enter the address of Employee : ");
		address = sc.next();
		
		
		// database connection
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company","root","root");
			
			Statement stmt = con.createStatement();
			String query = "insert into employee_info values('"+ empid +"','" +name+ "','"+address+"')";
			stmt.executeUpdate(query);
			System.out.println("data Inserted successfully");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		sc.close();
	}

}
