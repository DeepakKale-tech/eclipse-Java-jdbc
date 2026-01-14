package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class BatchProcessingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
			// Register Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//create Connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
			con.setAutoCommit(false);
			
			//create query
			Statement stmt = con.createStatement();
			
			//prepare batch
			stmt.addBatch("insert into person(id,name,age) values (104,'Steve',44)");
			
			stmt.addBatch("insert into person(id,name,age) values (105,'Tony',50)");
			
			//execute query
			stmt.executeBatch();
			//close connection
			con.commit();
			System.out.println("success...");
			con.close();
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
