import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        String sourceName = "java51-source.txt";
        String copyName = "java51-copy.txt";
        try (FileOutputStream output = new FileOutputStream(sourceName)) {
            output.write("Hello! This file will be copied.".getBytes("UTF-8"));
        }

        byte[] buffer = new byte[1024];
        try (FileInputStream input = new FileInputStream(sourceName);
             FileOutputStream output = new FileOutputStream(copyName)) {
            int bytesRead;
            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
            }
        }
        System.out.println("Copied the file. Check " + copyName);
    }
}
