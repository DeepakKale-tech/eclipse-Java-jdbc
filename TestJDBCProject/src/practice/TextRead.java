package practice;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TextRead {
	public static void main(String[] args) {
		try
		{
		//1 register driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//2 create connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
		//3 create query
		PreparedStatement pst = con.prepareStatement("select * from texttable");
		//4 execute query
		ResultSet rs = pst.executeQuery();
		if(rs.next())
		{
			String text = rs.getString("text_info");
			FileWriter fw = new FileWriter("D:\\DK\\fct_pimpri\\img\\textfile.txt");
			fw.write(text);
			fw.close();
			
			System.out.println("File read successfully..");
		}
		// close connection
		pst.close();
		con.close();
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
