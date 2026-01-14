package test;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class AreaofCircle {

	public static void main(String[] args) {
		try
		{
		//1 register driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//2 create connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
		//3 create query
		CallableStatement cst = con.prepareCall("{? = call area_of_circle(?)}");
		cst.registerOutParameter(1, Types.DOUBLE);
		cst.setDouble(2, 4.5);
		//4 execute query
		cst.execute();
		System.out.println("Area of Circle for radius 4.5 :"+cst.getDouble(1));
		//5 close connection
		con.close();
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
