package com.library;

public class Main {

    public static void main(String[] args) {

        LibraryService library = new LibraryService();

        Book b1 = new Book(1, "Java Basics", "James Gosling");
        Book b2 = new Book(2, "Clean Code", "Robert Martin");

        library.addBook(b1);
        library.addBook(b2);

        library.displayBooks();
    }
}