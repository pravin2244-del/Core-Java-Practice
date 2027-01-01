package Connectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ExecuteUpdateMethod {
	/*
	 * executeupdate() method is used for fire the sql queries.
	 * we can use executeupdate() method for insert,update, delete operation
	 * that means the queries which affectc rows
	 */
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException
	{
		//  1).Register the driver
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		// 2).Open the mysql connection
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/uss", "root","root163248");
		
		String query = "insert into Student values(21,'pravin','Tybsc')";
		
		Statement st = con.createStatement();
		
		int rows = st.executeUpdate(query);
		
		System.out.println("rows affected:"+rows);
		
		System.out.println();
		
		con.close();
		
		/*
		 * this codes actual output you can see on mysql inside the uss db 
		 * student tabel .....
		 */
		
		 

    }
	
}
