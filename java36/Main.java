import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/practical_db";
        String user = "root";
        String password = "your_password";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(
                     "CREATE TABLE IF NOT EXISTS students (id INT PRIMARY KEY, name VARCHAR(50))");
            System.out.println("The students table was created.");
        }
    }
}
