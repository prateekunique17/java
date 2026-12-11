
import java.util.Scanner;

class Session {
    String subject;
    String time;
    String instructor;
    String hall;

    // Complete constructor
    public Session(String subject, String time, String instructor, String hall) {
        this.subject = subject;
        this.time = time;
        this.instructor = instructor;
        this.hall = hall;
    }

    // Subject and time only
    public Session(String subject, String time) {
        this(subject, time, "Not Assigned", "Not Assigned");
    }

    // Subject only
    public Session(String subject) {
        this(subject, "Not Assigned", "Not Assigned", "Not Assigned");
    }

    public void displaySession() {
        System.out.println("SESSION DETAILS");
        System.out.println("Topic: " + this.subject);
        System.out.println("Duration: " + this.time);
        System.out.println("Trainer: " + this.instructor);
        System.out.println("Room: " + this.hall);
    }
}

public class TrainerSessionPlanner {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Topic: ");
        String subject = input.nextLine().trim();

        System.out.print("Duration: ");
        String time = input.nextLine().trim();

        System.out.print("Trainer: ");
        String instructor = input.nextLine().trim();

        System.out.print("Room: ");
        String hall = input.nextLine().trim();

        Session training = new Session(subject, time, instructor, hall);

        System.out.println();
        training.displaySession();

        input.close();
    }
}