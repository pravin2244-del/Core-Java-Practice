package Connectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ExecuteUpdatemethodfordeleteop {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/uss", "root", "root163248");
		
		String query = "delete from Student where id=2";
		
		Statement st = con.createStatement();
		
		int rows = st.executeUpdate(query);
		
		System.out.println("No.of rows updated:"+rows);
		
		//System.out.println();
		
		con.close();
		
	}

}
