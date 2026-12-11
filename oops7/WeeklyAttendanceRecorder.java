import java.util.Scanner;

public class WeeklyAttendanceRecorder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] attendance = new int[7];
        int present = 0;

        System.out.println("Enter attendance for 7 days (1 = Present, 0 = Absent)");

        for (int i = 0; i < 7; i++) {

            while (true) {
                System.out.print("Day " + (i + 1) + ": ");
                attendance[i] = sc.nextInt();

                if (attendance[i] == 0 || attendance[i] == 1)
                    break;

                System.out.println("Invalid input! Enter only 0 or 1.");
            }

            if (attendance[i] == 1)
                present++;
        }

        int absent = 7 - present;
        double percentage = (present * 100.0) / 7;

        System.out.println("\nWEEKLY ATTENDANCE REPORT");

        for (int i = 0; i < 7; i++) {
            System.out.println("Day " + (i + 1) + ": " +
                    (attendance[i] == 1 ? "Present" : "Absent"));
        }

        System.out.println("Present Days : " + present);
        System.out.println("Absent Days  : " + absent);
        System.out.printf("Attendance   : %.2f%%\n", percentage);

        sc.close();
    }
}
