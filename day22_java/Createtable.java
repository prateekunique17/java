package day22_java;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Createtable {
	static Scanner sc=new Scanner(System.in);
	
	public static void Createnewtable() throws SQLException {
		String sql="create table student(rollno int ,name varchar(255),opps int,dbms int,fee int)";
		Connection con=new projectDemo().dbconnection();
		Statement st=con.createStatement();
		st.execute(sql);
		
	}
	
	public static void insert() throws SQLException {
		System.out.println("enter rollno");
		int rollno=sc.nextInt();
		System.out.println("enter name");
		String name=sc.nextLine();
		System.out.println("enter marks1");
		int marks1=sc.nextInt();
		System.out.println("enter marks2");
		int marks2=sc.nextInt();
		System.out.println("enter fee");
		int fee=sc.nextInt();
		
		String sql="insert into student values("+rollno+",'"+name+"',"+marks1+","+marks2+","+fee+")";
		Connection con=new projectDemo().dbconnection();
		Statement st=con.createStatement();
		
		st.execute(sql);
		
		
		
		
		
	}

}
