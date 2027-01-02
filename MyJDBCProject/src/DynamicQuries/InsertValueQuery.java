package DynamicQuries;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertValueQuery {
	/*
	 * dynamic queris code
	 * for dynamic queries we can used PreparedStament interface
	 * 
	 */
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/uss", "root", "root163248");
		
		Scanner scan = new Scanner(System.in);
		
		PreparedStatement stmt = con.prepareStatement("Insert into Student Values(?,?,?);");
		
		System.out.println("enter the id:");
		stmt.setInt(1, scan.nextInt());
		
		System.out.println("Enter the Student name:");
		stmt.setString(2, scan.next());
		
		System.out.println("enter the class:");
		stmt.setString(3,scan.next());
		
		System.out.println("no.of rows affected:"+stmt.executeUpdate());
		/*
		 * this code's added valued you can see on mysql uss database and 
		 * student table.
		 */
		
		con.close();
		scan.close();
	}

}
