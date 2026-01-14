package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PreparedStatementDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
		//1 register driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//2 create connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
		
		//3 create query
		PreparedStatement pst = con.prepareStatement("insert into person values(?,?,?)");
		pst.setInt(1, 104);
		pst.setString(2, "Batman");
		pst.setInt(3, 20);
		
		//4 execute query
		int i = pst.executeUpdate();
		
		System.out.println(i+" Record Inserted");
		
		
		//5 close connection
		con.close();
		
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
