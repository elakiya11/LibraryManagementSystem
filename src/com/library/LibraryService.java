package com.library;

import java.util.ArrayList;

public class LibraryService {

    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void displayBooks() {
        for (Book book : books) {
            book.displayBook();
            System.out.println("----------------");
        }
    }
}