
class Book {
    String bookId;
    String title;
    String author;
    boolean issued;

    public void issueBook() {
        if (issued) {
            System.out.println("Book is already issued.");
        } else {
            issued = true;
            System.out.println("Book issued successfully.");
        }
    }

    public void returnBook() {
        if (!issued) {
            System.out.println("Book is already available.");
        } else {
            issued = false;
            System.out.println("Book returned successfully.");
        }
    }

    public void displayBook() {
        System.out.println("Book Status: " + (issued ? "Issued" : "Available"));
    }
}

