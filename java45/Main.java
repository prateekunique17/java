import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Asha", "Ravi", "Mina");
        Stream<String> pipeline = names.stream()
                .filter(name -> {
                    System.out.println("Checking: " + name);
                    return name.length() > 3;
                });
        System.out.println("Nothing has been checked yet.");
        pipeline.forEach(System.out::println);
    }
}
