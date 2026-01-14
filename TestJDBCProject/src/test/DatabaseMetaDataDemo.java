package test;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseMetaDataDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
			// Register Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//create Connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
			
			//create query
			DatabaseMetaData dbmd = con.getMetaData();
			
			System.out.println("Driver Name: "+dbmd.getDriverName());
			System.out.println("Driver Version: "+dbmd.getDriverVersion());
			System.out.println("Database Name: "+dbmd.getDatabaseProductName());
			System.out.println("Database version: "+dbmd.getDatabaseProductVersion());
			
			//close connection
			con.close();
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
