
import java.util.Scanner;

public class LibraryBookStatus {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Book book = new Book();

        System.out.print("Book ID: ");
        book.bookId = sc.nextLine();

        System.out.print("Title: ");
        book.title = sc.nextLine();

        System.out.print("Author: ");
        book.author = sc.nextLine();
        book.issued = false;

        System.out.println();
        book.issueBook();
        book.displayBook();

        System.out.println();
        book.returnBook();
        book.displayBook();

        sc.close();
    }
}