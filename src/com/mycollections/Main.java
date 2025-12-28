/**
 * Java program to use interface Queue. Object of PriorityQueue sorts elements based on priorities of smallest
 * and biggest elements.
 */
package com.mycollections;

import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating object of PriorityQueue
        Queue<String> myQueue = new PriorityQueue<>();

        // Printing true / false if myQueue is empty
        System.out.println("Empty: " + myQueue.isEmpty());

        // Adding elements to myQueue
        myQueue.add("McCafe");
        myQueue.add("Starbucks");
        myQueue.add("DB");
        myQueue.add("Trolsch");

        // Display myQueue
        System.out.println("Queue: " + myQueue);

        // Printing the first element of myQueue
        System.out.println("First element: " + myQueue.peek());

        // Printing true / false if myQueue is empty
        System.out.println("Empty: " + myQueue.isEmpty());

        // Showing a head of the queue and deleting it
        System.out.println("Empty: " + myQueue.poll());

        // Display myQueue
        System.out.println("Queue: " + myQueue);

        // Printing the first element of myQueue
        System.out.println("First element: " + myQueue.peek());

    }
}