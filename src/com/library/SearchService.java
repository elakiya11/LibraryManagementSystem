package com.library;

import java.util.ArrayList;

public class SearchService {

    public void searchBookByTitle(ArrayList<Book> books, String title) {

        boolean found = false;

        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                System.out.println("Book Found:");
                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found");
        }
    }
}