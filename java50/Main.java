import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StreamTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        String fileName = "java50-data.txt";
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Asha got 82 marks.");
        }

        try (FileReader reader = new FileReader(fileName)) {
            StreamTokenizer tokenizer = new StreamTokenizer(reader);
            while (tokenizer.nextToken() != StreamTokenizer.TT_EOF) {
                if (tokenizer.ttype == StreamTokenizer.TT_NUMBER) {
                    System.out.println("Number: " + (int) tokenizer.nval);
                } else if (tokenizer.ttype == StreamTokenizer.TT_WORD) {
                    System.out.println("Word: " + tokenizer.sval);
                } else {
                    System.out.println((char) tokenizer.ttype);
                }
            }
        }
    }
}
