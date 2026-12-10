package day22_java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class projectDemo {
	String url="jdbc:mysql://localhost:3306/hindustan";
	String username="root";
	String password="Abhijeet@3243";
	Connection dbconnection() throws SQLException{
		return DriverManager.getConnection(url,username,password);
	}
	
	
	
	

}
