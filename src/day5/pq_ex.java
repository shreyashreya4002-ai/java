package day5;

import java.util.Collections;
import java.util.PriorityQueue;
public class pq_ex {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        pq.add(10);
        pq.add(5);
        pq.add(30);
        pq.add(7);
        System.out.println("Top element: " + pq.peek());
    }
}