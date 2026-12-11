import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    @FunctionalInterface
    interface Greeting {
        String greet(String name);
    }

    public static void main(String[] args) {
        Greeting greeting = name -> "Hello, " + name;
        System.out.println(greeting.greet("Asha"));

        Predicate<Integer> isPassing = mark -> mark >= 40;
        List<Integer> marks = Arrays.asList(35, 67, 82);
        marks.forEach(mark -> System.out.println(mark + " passed: " + isPassing.test(mark)));
    }
}
