import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) throws IOException {
        String fileName = "java52-students.csv";
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName))) {
            writer.write("id,name,mark");
            writer.newLine();
            writer.write("1,Asha,88");
            writer.newLine();
            writer.write("2,Ravi,91");
            writer.newLine();
        }

        System.out.println("Students in the CSV file:");
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(fileName))) {
            String row;
            reader.readLine(); // Skip the heading row
            while ((row = reader.readLine()) != null) {
                String[] columns = row.split(",", -1);
                if (columns.length != 3) {
                    throw new IOException("Invalid CSV row: " + row);
                }
                System.out.println(columns[0] + " " + columns[1] + " " + columns[2]);
            }
        }
    }
}
