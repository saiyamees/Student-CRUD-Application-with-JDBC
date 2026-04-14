package Jdbc_Demo;

 import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class PreparedStatement_Demo 
{
	public static void main(String args[]) throws Exception
	{
		  String url = "jdbc:mysql://localhost:3306/Test";
		  String user = "root";
		  String password = "root";
		  
		  Connection con = DriverManager.getConnection(url, user, password);
		  String query = "insert into new_table values(?,?,?,?)";

		  PreparedStatement pst = con.prepareStatement(query);
		  pst.setInt(1, 103);
		  pst.setInt(2, 3);
		  pst.setString(3, "Shubh");
		  pst.setFloat(4, 88);
		    
		  int rows = pst.executeUpdate();
		  
		  System.out.println(rows + " >> inserted ");	    
		  
	}
}
