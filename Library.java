import java.util.ArrayList;

class Library {
    ArrayList<Book> books = new ArrayList<>();

    // Add Book
    void addBook(Book b) {
        books.add(b);
        System.out.println("Book added successfully!");
    }

    // Remove Book
    void removeBook(int id) {
        boolean found = false;

        for (Book b : books) {
            if (b.id == id) {
                books.remove(b);
                System.out.println("Book removed successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }

    // Search Book
    void searchBook(String title) {
        boolean found = false;

        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                b.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }

    // Display Books
    void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            b.display();
        }
    }
}