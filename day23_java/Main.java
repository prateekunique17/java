package day23_java;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class Main {
	public static void main(String[] args) throws SQLException{
//	table of resultset executequery =select ;
//	int executeupdate =insert update delete create drop
//	boolean execute =execute sql statement 
		
		
		String sql="insert into evaluation values('ram',5,'G1',25)";
		Connection c=connect.Connect();
		Statement s=c.createStatement();
		s.executeUpdate(sql);
		
		
		
	}
	
}
