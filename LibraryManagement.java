import java.util.ArrayList;
import java.util.Scanner;

class Book {

    String title;
    boolean issued;

    public Book(String title) {
        this.title = title;
        issued = false;
    }
}

class Library {

    ArrayList<Book> books = new ArrayList<>();

    public void addBook(String title) {
        books.add(new Book(title));
        System.out.println("Book Added Successfully.");
    }

    public void searchBook(String title) {

        for (Book b : books) {

            if (b.title.equalsIgnoreCase(title)) {

                if (b.issued)
                    System.out.println("Book Found but Issued.");
                else
                    System.out.println("Book Available.");

                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    public void issueBook(String title) {

        for (Book b : books) {

            if (b.title.equalsIgnoreCase(title) && !b.issued) {
                b.issued = true;
                System.out.println("Book Issued.");
                return;
            }
        }

        System.out.println("Book Cannot Be Issued.");
    }

    public void returnBook(String title) {

        for (Book b : books) {

            if (b.title.equalsIgnoreCase(title) && b.issued) {
                b.issued = false;
                System.out.println("Book Returned.");
                return;
            }
        }

        System.out.println("Book Not Found or Already Returned.");
    }

    public void displayBooks() {

        System.out.println("\nLibrary Status");

        for (Book b : books) {

            System.out.println(b.title + " --> " + (b.issued ? "Issued" : "Available"));
        }
    }
}

public class LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        int choice;

        do {

            System.out.println("\n1.Add Book");
            System.out.println("2.Search Book");
            System.out.println("3.Issue Book");
            System.out.println("4.Return Book");
            System.out.println("5.Display Books");
            System.out.println("6.Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book Name: ");
                    library.addBook(sc.nextLine());
                    break;

                case 2:
                    System.out.print("Enter Book Name: ");
                    library.searchBook(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Enter Book Name: ");
                    library.issueBook(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter Book Name: ");
                    library.returnBook(sc.nextLine());
                    break;

                case 5:
                    library.displayBooks();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}