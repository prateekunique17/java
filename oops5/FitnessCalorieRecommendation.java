
import java.util.Scanner;

public class FitnessCalorieRecommendation {

    public static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

    public static String getBMICategory(double bmi) {

        if (bmi < 18.5)
            return "Underweight";
        else if (bmi < 25)
            return "Normal";
        else if (bmi < 30)
            return "Overweight";
        else
            return "Obese";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Enter Height (m): ");
        double height = sc.nextDouble();

        double bmi = calculateBMI(weight, height);

        System.out.println("\nFITNESS REPORT");
        System.out.printf("BMI: %.2f\n", bmi);
        System.out.println("Category: " + getBMICategory(bmi));
        System.out.println("Recommendation: Maintain regular exercise and balanced diet.");

        sc.close();
    }
}