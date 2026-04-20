class Book {
    int id;
    String title;
    String author;

    // Constructor
    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    // Display method
    void display() {
        System.out.println("ID: " + id + ", Title: " + title + ", Author: " + author);
    }
}