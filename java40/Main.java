import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/practical_db";
        String user = "root";
        String password = "your_password";
        String insertSql = "INSERT INTO students VALUES (?, ?)";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS students "
                    + "(id INT PRIMARY KEY, name VARCHAR(50))");
            statement.executeUpdate("DELETE FROM students WHERE id=1");

            try (PreparedStatement insert = connection.prepareStatement(insertSql)) {
                insert.setInt(1, 1);
                insert.setString(2, "Asha");
                insert.executeUpdate();
            }
            statement.executeUpdate("UPDATE students SET name='Ravi' WHERE id=1");
            try (ResultSet result = statement.executeQuery("SELECT * FROM students")) {
                while (result.next()) {
                    System.out.println(result.getInt("id") + " " + result.getString("name"));
                }
            }
            statement.executeUpdate("DELETE FROM students WHERE id=1");
            System.out.println("Student added, changed, shown, and deleted.");
        }
    }
}
