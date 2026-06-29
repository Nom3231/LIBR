import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);

        System.out.println("Book added. 2");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("no books available");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public Book findBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }
}