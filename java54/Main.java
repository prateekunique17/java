import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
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
    }

    private static Student parse(String row) throws IOException {
        String[] columns = row.split(",", -1);
        if (columns.length != 3) {
            throw new IOException("Please enter id, name, and mark: " + row);
        }
        try {
            int id = Integer.parseInt(columns[0].trim());
            String name = columns[1].trim();
            int mark = Integer.parseInt(columns[2].trim());
            if (id <= 0 || name.isEmpty() || mark < 0 || mark > 100) {
                throw new IOException("Check the student details: " + row);
            }
            return new Student(id, name, mark);
        } catch (NumberFormatException exception) {
            throw new IOException("The id and mark must be numbers: " + row, exception);
        }
    }

    public static void main(String[] args) throws IOException {
        Path inputPath = Paths.get("java54-input.csv");
        Path outputPath = Paths.get("java54-report.csv");
        List<Student> students = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(inputPath)) {
            String row;
            reader.readLine(); // Skip the heading row
            while ((row = reader.readLine()) != null) {
                students.add(parse(row));
            }
        }

        try (BufferedWriter writer = Files.newBufferedWriter(outputPath)) {
            writer.write("id,name,mark,result");
            writer.newLine();
            for (Student student : students) {
                writer.write(student.id + "," + student.name + "," + student.mark
                        + "," + (student.mark >= 40 ? "PASS" : "FAIL"));
                writer.newLine();
            }
        }
        System.out.println("Saved " + students.size() + " students in " + outputPath);
    }
}
