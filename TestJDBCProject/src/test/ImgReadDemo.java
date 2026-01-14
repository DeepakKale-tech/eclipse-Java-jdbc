package test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ImgReadDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
		//1 register driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//2 create connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
		//3 create query
		PreparedStatement pst = con.prepareStatement("select * from imgtable");
		
		ResultSet rs = pst.executeQuery();
		
		if(rs.next())
		{
			Blob b = rs.getBlob(2);
			byte barr[] = b.getBytes(1, (int) b.length());
			
			FileOutputStream output = new FileOutputStream(new File("D:\\DK\\fct_pimpri\\img\\output.jpeg"));
			
			output.write(barr);
			output.close();
		}
		// close connection
		pst.close();
		con.close();
		
		System.out.println("Image read successfully....");
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
