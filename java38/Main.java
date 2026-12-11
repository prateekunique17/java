import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/practical_db";
        String user = "root";
        String password = "your_password";
        String sql = "INSERT INTO students VALUES (?, ?)";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement cleanup = connection.createStatement();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            cleanup.executeUpdate("DELETE FROM students WHERE id = 1");
            statement.setInt(1, 1);
            statement.setString(2, "Asha");
            statement.executeUpdate();
            System.out.println("Student added.");
        }
    }
}
