package test;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class JdbcDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
			// Register Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			//create Connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
			//create Statement
			Statement stmt = con.createStatement();
			//execute Query
			ResultSet rs = stmt.executeQuery("select * from person");
			
			System.out.println(rs.getRow());
			while(rs.next())
			{
				System.out.println("ID: "+rs.getInt(1)+" Name: "+rs.getString(2)+" Age: "+rs.getInt(3));
			}
			//close connection
			con.close();
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
