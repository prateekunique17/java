import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final class Student {
        private final int id;
        private final String name;
        private final int mark;

        Student(int id, String name, int mark) {
            this.id = id;
            this.name = name;
            this.mark = mark;
        }

        @Override
        public String toString() {
            return id + ", " + name + ", " + mark;
        }
    }

    private static Student parseStudent(String row) {
        String[] columns = row.split(",", -1);
        if (columns.length != 3) {
            throw new IllegalArgumentException("Please enter id, name, and mark: " + row);
        }
        int id = Integer.parseInt(columns[0].trim());
        String name = columns[1].trim();
        int mark = Integer.parseInt(columns[2].trim());
        if (id <= 0 || name.isEmpty() || mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Check the student details: " + row);
        }
        return new Student(id, name, mark);
    }

    public static void main(String[] args) throws IOException {
        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(Paths.get("java53-students.csv"))) {
            String row;
            reader.readLine(); // Skip the heading row
            while ((row = reader.readLine()) != null) {
                students.add(parseStudent(row));
            }
        }
        System.out.println("Imported students:");
        students.forEach(System.out::println);
    }
}
