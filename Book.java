public class Book {


    private int id;
    private String title;
    private String author;
    private boolean borrowed;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.borrowed = false;
    }

    public int getId() {
        return id;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void borrowBook() {
        if (!borrowed) {
            borrowed = true;
            System.out.println(title + " borrowed successfully.");
        } else {
            System.out.println(title + " Book is already borrowed.");
        }
    }

    public void returnBook() {
        if (borrowed) {
            borrowed = false;
            System.out.println(title + " returned successfully.");
        }else {
            System.out.println(title + " was not borrowed.");
        }
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Title: " + title + ", Author: " + author + ", Borrowed: " + borrowed;
    }
}

// Assignment bank system: deposit, withdraw, check balance3