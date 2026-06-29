import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Library library = new Library();

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("ID: ");

                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Title: ");

                    String title = sc.nextLine();

                    System.out.print("Author :");

                    String author = sc.nextLine();

                    library.addBook( new Book(id, title, author));
                    break;
                case 2:
                    library.displayBooks();
                    break;
                case 3:
                    System.out.print("BookID: ");

                    int borrowId = sc.nextInt();

                    Book book = library.findBook(borrowId);

                    if(book != null) {
                        book.borrowBook();
                    }else {
                        System.out.println("Book not found");
                    }

                    break;
                case 4:
                    System.out.print("BookID: ");

                    int returnId = sc.nextInt();

                    Book b = library.findBook(returnId);

                    if (b != null) {
                        b.returnBook();
                    }else {
                        System.out.println("Book not found.");
                    }
                    break;

                    case 5:
                        System.out.println("Exiting.....");
                        System.exit(0);
                        default:
                            System.out.println("invalid choice. Please try again");
            }
        }
    }
}
