import java.util.Arrays;
import java.util.List;

public class Main {
    private static double sum(List<? extends Number> values) {
        double total = 0;
        for (Number value : values) {
            total += value.doubleValue();
        }
        return total;
    }

    private static void addSampleValues(List<? super Integer> destination) {
        destination.add(10);
        destination.add(20);
    }

    public static void main(String[] args) {
        List<Double> decimals = Arrays.asList(1.5, 2.5, 3.0);
        System.out.println("Sum of numbers: " + sum(decimals));

        List<Number> numbers = new java.util.ArrayList<>();
        addSampleValues(numbers);
        System.out.println("Numbers added to the list: " + numbers);
    }
}
