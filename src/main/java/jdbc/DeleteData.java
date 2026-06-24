package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class DeleteData {
	public static void main(String[] args) {
		String id;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter empid to delete record ");
		id = sc.next();
		
		
		// database connection
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company","root","root");
			
			String query = "delete from employee_info where empid ='"+id+"'";
			Statement stmt = con.createStatement();
			stmt.executeUpdate(query);
			System.out.println("Record deleted!");
			
		
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		sc.close();
	}

}
