import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/practical_db";
        String user = "root";
        String password = "your_password";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT id, name FROM students")) {
            while (results.next()) {
                System.out.println(results.getInt("id") + " " + results.getString("name"));
            }
        }
    }
}
