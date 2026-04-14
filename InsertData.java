package Jdbc_Demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertData 
{
	public static void main(String args[]) throws Exception
	{
		  String url = "jdbc:mysql://localhost:3306/Test";
		  String user = "root";
		  String password = "root";
		  
		  Connection con = DriverManager.getConnection(url, user, password);
		  Statement st = con.createStatement();
		  
		  String query = "insert into new_table values(102,2,'Sattu',77)";
		  
		  int rows = st.executeUpdate(query);
		  
		  System.out.println(rows + " >> inserted ");
		  
	}
}
