package Jdbc_Demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdateData 
{
	public static void main(String args[]) throws Exception
	{
		  String url = "jdbc:mysql://localhost:3306/Test";
		  String user = "root";
		  String password = "root";
		  
		  Connection con = DriverManager.getConnection(url, user, password);
		  Statement st = con.createStatement();
		  
		  String query = "update new_table set name = 'Sam' where name = 'Sattu'";
		  
		  int rows = st.executeUpdate(query);
		  
		  System.out.println(rows + " >> updated ");
		  
	}
}
