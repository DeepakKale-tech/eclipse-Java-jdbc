package practice;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class PdfStore {
	public static void main(String[] args) {
		try
		{
		//1 register driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//2 create connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
		//3 create query
		PreparedStatement pst = con.prepareStatement("insert into pdftable(name,pdf_file) values (?,?)");
		pst.setString(1, "Deepak");
		FileInputStream input = new FileInputStream(new File("D:\\DK\\fct_pimpri\\img\\DKC.pdf"));
		pst.setBinaryStream(2, input);
		//4 execute query
		int rs = pst.executeUpdate();
		//display result
		if(rs > 0)
		{
			System.out.println("Data Inserted Successfull...");
		}
		//5 close connection
		input.close();
		pst.close();
		con.close();
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
