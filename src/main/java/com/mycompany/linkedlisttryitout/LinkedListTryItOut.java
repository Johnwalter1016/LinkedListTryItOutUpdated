package com.mycompany.linkedlisttryitout;

import java.util.LinkedList;

public class LinkedListTryItOut {

    public static void main(String[] args) {

        // Create a LinkedList
        LinkedList<String> books = new LinkedList<>();

        // Add elements to the list
        books.add("Harry Potter");
        books.add("The Hobbit");
        books.add("Sherlock Holmes");

        // addFirst(): Add element at the beginning
        books.addFirst("True Crime");

        // Display the LinkedList
        System.out.println("Books in the list: " + books);

        // get(): Get element by index
        System.out.println("Book at index 1: " + books.get(1));

        // remove(): Remove an element
        books.remove("The Hobbit");

        // Display list after removal
        System.out.println("After removing The Hobbit: " + books);

        // size(): Get the size of the LinkedList
        System.out.println("Number of books: " + books.size());
    }
}
