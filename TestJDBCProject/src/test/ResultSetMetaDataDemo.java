package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

public class ResultSetMetaDataDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
			// Register Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//create Connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
			
			//create query
			PreparedStatement pst = con.prepareStatement("select * from person");
			
			//execute Query
			ResultSet rs = pst.executeQuery();
			
			ResultSetMetaData rsmd = rs.getMetaData();
			
			System.out.println("Get Table Name: "+rsmd.getTableName(1));
			System.out.println("Total No. columns: "+rsmd.getColumnCount());
			System.out.println("Name of 1st Column: "+rsmd.getColumnName(1));
			System.out.println("Type of column: "+rsmd.getColumnTypeName(1));
			//close connection
			con.close();
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
