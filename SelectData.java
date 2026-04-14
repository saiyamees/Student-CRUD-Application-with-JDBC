package Jdbc_Demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SelectData 
{
	public static void main(String args[]) throws Exception
	{
		  String url = "jdbc:mysql://localhost:3306/Test";
		  String user = "root";
		  String password = "root";
		  
		  Connection con = DriverManager.getConnection(url, user, password);
		  Statement st = con.createStatement();
		  
		  String query = "select * from new_table";
		  
		  ResultSet data = st.executeQuery(query);
		  //System.out.println(" Id  ,  RollNo  ,  Name  ,  Percentage ");
		  while(data.next())
		  {
			int id = data.getInt(1);
			int roll = data.getInt(2);
			String name = data.getString(3);
			float per = data.getFloat(4);
			//System.out.println(id + " , " + roll + " , " + name + " , " + per);
			//to convert in object
			  Student stud = new Student(id,roll,name,per);
			  System.out.println(stud);
			  
			  List<Student> studentlist = new ArrayList<>();
			  Placement.sendtoPlacement(studentlist);
			  studentlist.add(stud);
			  System.out.println("student size " +studentlist.size());
		  }
	}
}
