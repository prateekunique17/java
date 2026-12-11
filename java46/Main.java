import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 2, 5, 8, 3, 10, 2);
        List<Integer> result = numbers.stream()
                .filter(number -> number % 2 == 0) // Keep even numbers
                .map(number -> number * number)    // Square each number
                .distinct()                        // Remove repeats
                .sorted()                          // Put them in order
                .skip(1)                           // Skip the first one
                .limit(2)                          // Keep only two
                .collect(Collectors.toList());
        System.out.println("Numbers: " + numbers);
        System.out.println("Result: " + result);
    }
}
