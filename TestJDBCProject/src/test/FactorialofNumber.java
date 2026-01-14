package test;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class FactorialofNumber {

	public static void main(String[] args) {
		try
		{
		//1 register driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//2 create connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
		//3 create query
		CallableStatement cst = con.prepareCall("{call fact_of_no(?,?)}");
		cst.setInt(1, 5);
		cst.registerOutParameter(2, Types.INTEGER);
		//4 execute query
		cst.execute();
		System.out.println("Factorial of 5 :"+cst.getInt(2));
		//5 close connection
		con.close();
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
