import java.util.*;

class Book {

    int id;
    String title;
    String author;
    boolean issued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }
}

class Library {

    private List<Book> books = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Add Book
    public void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));

        System.out.println("Book added successfully!");
    }

    // View Books
    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            System.out.println("\nBook ID: " + b.id);
            System.out.println("Title: " + b.title);
            System.out.println("Author: " + b.author);
            System.out.println("Status: " + (b.issued ? "Issued" : "Available"));
        }
    }

    // Search Book
    public void searchBook() {

        System.out.print("Enter book title to search: ");
        String search = sc.next();

        for (Book b : books) {
            if (b.title.equalsIgnoreCase(search)) {
                System.out.println("Book Found: " + b.title + " by " + b.author);
                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Issue Book
    public void issueBook() {

        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id && !b.issued) {
                b.issued = true;
                System.out.println("Book issued successfully!");
                return;
            }
        }

        System.out.println("Book not available.");
    }

    // Return Book
    public void returnBook() {

        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id && b.issued) {
                b.issued = false;
                System.out.println("Book returned successfully!");
                return;
            }
        }

        System.out.println("Invalid book ID.");
    }

    // Delete Book
    public void deleteBook() {

        System.out.print("Enter Book ID to delete: ");
        int id = sc.nextInt();

        books.removeIf(b -> b.id == id);

        System.out.println("Book deleted successfully.");
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book (Admin)");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book (Admin)");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    library.addBook();
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    library.searchBook();
                    break;

                case 4:
                    library.issueBook();
                    break;

                case 5:
                    library.returnBook();
                    break;

                case 6:
                    library.deleteBook();
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}