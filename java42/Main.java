import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Main {
    static class Student {
        int id;
        String name;
        Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return id + " " + name;
        }
    }

    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/practical_db";
        String user = "root";
        String password = "your_password";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM students");
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Student student = new Student(
                        results.getInt("id"), results.getString("name"));
                System.out.println("Student: " + student);
            }
        }
    }
}
