/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author alysamiller
 */


import java.util.PriorityQueue;

public class PriorityQueueTime {
    public static void main(String[] args) {
        // Create a priority queue with a custom comparator
        PriorityQueue<Time1> pq = new PriorityQueue<>(new Time1());
        
        // Add five Time1 objects
        pq.add(new Time1(12, 45, 30)); // Should be 12:45:30 PM
        pq.add(new Time1(3, 20, 15)); // Should be 3:20:15 AM
        pq.add(new Time1(19, 5, 50)); // Should be 7:05:50 PM
        pq.add(new Time1(8, 10, 5)); // Should be 8:10:05 AM
        pq.add(new Time1(23, 59, 59)); // Should be 11:59:59
        
        // Display the times in priority order
        while (!pq.isEmpty()) {
            System.out.println(pq.poll().toUniversalString());
        }
    }
}
