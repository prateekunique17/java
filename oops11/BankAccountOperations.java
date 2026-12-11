
import java.util.Scanner;


public class BankAccountOperations {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount();

        System.out.print("Account number: ");
        account.accountNumber = sc.nextInt();

        System.out.print("Holder: ");
        account.holderName = sc.next();

        System.out.print("Opening balance: ");
        account.balance = sc.nextDouble();

        System.out.print("Deposit: ");
        double depositAmount = sc.nextDouble();
        account.deposit(depositAmount);

        System.out.print("Withdrawal: ");
        double withdrawAmount = sc.nextDouble();
        account.withdraw(withdrawAmount);

        System.out.println();
        account.displayAccount();

        sc.close();
    }
}