package Connectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class executemethodinjdbc {
	
	/*
	 * you can used executemethod for both select and no.of rows affected operation
	 */
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/uss","root","root163248");
		
        String query = "insert into Student values(2,'sakshi','tybcs')";
		
		Statement st = con.createStatement();
		
		boolean result = st.execute(query);
		
		System.out.println(result);
		
		/*
		 * for select query = true
		 * for no.of rows query = false
		 */
		
		if(result==true)
		{
			ResultSet set = st.getResultSet();
			
			while(set.next())
			{
				System.out.println(set.getInt("id")+ "==="+set.getString("name")+"==="+set.getString("salary"));
				
				System.out.println("================================");
			}
		}
		
		else
		{
			System.out.println("NO.of rows updated:"+st.getUpdateCount());
		}
		
	}

}
