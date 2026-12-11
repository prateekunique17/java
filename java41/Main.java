import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Main {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/practical_db";
        String user = "root";
        String password = "your_password";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM students");
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                System.out.println(results.getInt("id") + " " + results.getString("name"));
            }
        }
    }
}
