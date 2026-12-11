import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        String fileName = "java49-data.bin";
        byte[] data = {72, 105, 33, 10}; // H, i, ! and a new line
        try (FileOutputStream output = new FileOutputStream(fileName)) {
            output.write(data);
        }

        System.out.println("Reading the bytes back:");
        try (FileInputStream input = new FileInputStream(fileName)) {
            int value;
            while ((value = input.read()) != -1) {
                System.out.print((char) value);
            }
        }
    }
}
