
import java.util.Scanner;



public class TrainingCentreFeeAttendanceSystem {

    static final int SESSIONS = 7;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Learner ID: ");
        String id = sc.next();

        System.out.print("Name: ");
        String name = sc.next();

        System.out.print("Course fee: ");
        double courseFee = sc.nextDouble();

        System.out.print("Amount paid: ");
        double amountPaid = sc.nextDouble();

        int[] attendance = new int[SESSIONS];
        System.out.print("Attendance (" + SESSIONS + " sessions, 1=present 0=absent): ");
        for (int i = 0; i < SESSIONS; i++) {
            attendance[i] = sc.nextInt();
        }

        Learner learner = new Learner(id, name, courseFee, amountPaid, attendance);

        System.out.println();
        learner.displayReport();

        sc.close();
    }
}