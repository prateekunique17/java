
import java.util.Scanner;

public class AttendanceAnalysis {

    public static void readAttendance(double[] data, Scanner input) {
        System.out.print("Number of students: ");
        System.out.print("Attendance: ");
        for (int index = 0; index < data.length; index++) {
            data[index] = input.nextDouble();
        }
    }

    public static double calculateAverage(double[] data) {
        double total = 0;
        for (double value : data) {
            total += value;
        }
        return total / data.length;
    }

    public static int countShortage(double[] data, double minimum) {
        int students = 0;
        for (double value : data) {
            if (value < minimum) {
                students++;
            }
        }
        return students;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Number of students: ");
        int size = input.nextInt();

        double[] records = new double[size];

        System.out.print("Attendance: ");
        for (int index = 0; index < size; index++) {
            records[index] = input.nextDouble();
        }

        double avgAttendance = calculateAverage(records);
        int lowAttendance = countShortage(records, 75.0);

        System.out.println();
        System.out.println("CLASS ATTENDANCE");
        System.out.printf("Class Average: %.2f%%%n", avgAttendance);
        System.out.println("Students Below 75%: " + lowAttendance);

        input.close();
    }
}