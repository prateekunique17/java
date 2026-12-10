package day21_java;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class DBConnectionTest {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		String url="jdbc:mysql://localhost:3306/India";
		String username="root";
		String password="prateekunique17";
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(
				url,username,password);
//		String sql="insert into student values(3,'Amnol',95,96,1000)";
		String read="select * from student";
		Statement s=con.createStatement();
//		s.execute(sql);
		s.execute(read);

	}

}
