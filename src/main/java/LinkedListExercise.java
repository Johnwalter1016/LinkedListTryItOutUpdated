package com.mycompany.linkedlisttryitout;

import java.util.LinkedList;

public class LinkedListExercise {

    public static void main(String[] args) {

        // Create another LinkedList of fruits
        LinkedList<String> fruits = new LinkedList<>();

        // Add elements
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("cherry");

        // Add "orange" at the beginning
        fruits.addFirst("orange");

        // Print the list
        System.out.println("Fruits: " + fruits);

        // Remove an element
        fruits.remove("banana");
        System.out.println("After removing banana: " + fruits);

        // Get element at index 1
        System.out.println("Element at index 1: " + fruits.get(1));

        // Print the size
        System.out.println("Size of the list: " + fruits.size());
    }
}
