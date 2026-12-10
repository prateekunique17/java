package day23_java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connect {
	static String url="jdbc:mysql://localhost:3306/lab1";
	static String username="root";
	static String password="Abhijeet@3243";
	
	static Connection Connect() throws SQLException{
		return DriverManager.getConnection(url,username,password);
	}
	
	
}
