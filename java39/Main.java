import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Main {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/practical_db";
        String user = "root";
        String password = "your_password";
        String sql = "SELECT name FROM students WHERE id = ?";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, 1);
            try (ResultSet results = statement.executeQuery()) {
                while (results.next()) {
                    System.out.println("Student name: " + results.getString("name"));
                }
            }
        }
    }
}
