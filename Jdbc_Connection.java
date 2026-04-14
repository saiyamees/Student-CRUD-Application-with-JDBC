package Jdbc_Demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Jdbc_Connection {

	public static void main(String args[]) throws Exception
	{
		  String url = "jdbc:mysql://localhost:3306/Test";
		  String user = "root";
		  String password = "root";
		  
		  Connection con = DriverManager.getConnection(url, user, password);
		  System.out.println("Connection done");
	}
}
