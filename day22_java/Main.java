package day22_java;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

public class Main {

	public static void main(String[] args) throws SQLException {
		Scanner sc=new Scanner(System.in);
		System.out.println("*********************************************");
		System.out.println("Student manager ment portal");
    	System.out.println("For creating table click 1 ");
    	System.out.println("For creating new student press 2");
    	System.out.println("for show one stundet recored press 3");
    	System.out.println("For showing all student record press 4");
    	System.out.println("For update student record predd 5");
    	System.out.println("For delete student press 6");
    	
    	System.out.println("**********************************************");
    	
    	int s=sc.nextInt();
    	
    	switch(s) {
    	case 1:
    		Createtable.Createnewtable();
    		System.out.println("table created");
    		break;
    	case 2:
    		Createtable.insert();
    		System.out.println("inserted successfully");
    	}

	}

}
