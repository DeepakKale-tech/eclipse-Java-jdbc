package test;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class CallableStatementDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
		//1 register driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//2 create connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
		
		//3 create query
		CallableStatement cst = con.prepareCall("{call delete_from_person(?)}");
		cst.setInt(1,104);
		
		//4 execute query
		cst.execute();
		System.out.println(" Record Deleted Successfully");
		
		
		//5 close connection
		con.close();
		
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
