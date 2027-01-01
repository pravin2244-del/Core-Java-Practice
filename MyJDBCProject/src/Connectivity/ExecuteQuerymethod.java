package Connectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ExecuteQuerymethod {
	/*
	 * we are uses executequery() method for fire the sql queries from java project
	 * we can use executequery() method for select commands
	 */
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/uss","root","root163248");
		
		String query = "select * from person";
		
		Statement st = con.createStatement();
		
		ResultSet rs = st.executeQuery(query);
		
		while(rs.next())
		{
			System.out.println(rs.getInt("id")+ "==="+rs.getString("name")+"==="+rs.getString("salary"));
		}
		
		System.out.println();
		con.close();
		
	}

}
