import java.util.Scanner;

public class QuizResponseEvaluation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int QUESTIONS = 10;
        char[] answerKey = new char[QUESTIONS];
        char[] responses = new char[QUESTIONS];

        System.out.print("Answer key: ");
        for (int i = 0; i < QUESTIONS; i++) {
            answerKey[i] = sc.next().charAt(0);
        }

        System.out.print("Student responses (use X for unattempted): ");
        for (int i = 0; i < QUESTIONS; i++) {
            responses[i] = sc.next().charAt(0);
        }

        int correct = 0, incorrect = 0, unattempted = 0;

        for (int i = 0; i < QUESTIONS; i++) {
            if (responses[i] == 'X') {
                unattempted++;
            } else if (responses[i] == answerKey[i]) {
                correct++;
            } else {
                incorrect++;
            }
        }

        System.out.println();
        System.out.println("QUIZ RESULT");
        System.out.println("Correct Answers: " + correct);
        System.out.println("Incorrect Answers: " + incorrect);
        System.out.println("Unattempted: " + unattempted);

        sc.close();
    }
}