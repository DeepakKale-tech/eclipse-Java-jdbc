package practice;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class TextStore {

	public static void main(String[] args) {
		try
		{
		//1 register driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//2 create connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadb","root","root");
		//3 create query
		PreparedStatement pst = con.prepareStatement("insert into texttable(name,text_info) values(?,?)");
		pst.setString(1, "textfile");
		FileInputStream in = new FileInputStream(new File("D:\\DK\\fct_pimpri\\img\\textfile.txt"));
		pst.setBinaryStream(2, in);
		//4 execute query
		int i = pst.executeUpdate();
		if(i>0)
		{
			System.out.println("File Saved successfully....");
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
