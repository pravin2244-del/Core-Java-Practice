package Connectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CheckSqlconnection 
{
	public static void main(String[] args) throws ClassNotFoundException, SQLException
	 {
		System.out.println("Rohit");
				
		Class.forName("com.mysql.cj.jdbc.Driver");
				
		System.out.println("virat");
				
		Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/pravin","root","root163248");
				
		System.out.println("pravin");
	}

}

	


