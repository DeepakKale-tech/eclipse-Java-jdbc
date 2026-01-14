package practice;

import java.io.File;
import java.io.FileOutputStream;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PdfRead {
	public static void main(String[] args) {
		try
		{
		//1 register driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//2 create connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
		//3 create query
		PreparedStatement pst = con.prepareStatement("select * from pdftable");
		//4 execute query
		ResultSet rs = pst.executeQuery();
		if(rs.next())
		{
			Blob b = rs.getBlob(2);
			byte []barr = b.getBytes(1, (int)b.length());
			
			FileOutputStream out = new FileOutputStream(new File("D:\\DK\\fct_pimpri\\img\\DKC.pdf"));
			out.write(barr);
			out.close();
		}
		//5 close connection
		pst.close();
		con.close();
		System.out.println("Pdf Store Successfully");
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
