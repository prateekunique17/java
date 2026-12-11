import java.util.Arrays;
import java.util.List;

public class Main {
    private static void printName(String name) {
        System.out.println(name.toUpperCase());
    }

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Asha", "Ravi", "Mina");
        System.out.println("Using a lambda:");
        names.forEach(name -> printName(name));
        System.out.println("Using a method reference (shorter):");
        names.forEach(Main::printName);
    }
}
