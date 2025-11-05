package org.gfg;
import java.util.*;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        Queue<Integer> q = new PriorityQueue<>(Comparator.reverseOrder());
        q.add(10);
        q.add(3);
        q.add(5);
        q.add(7);
        q.poll();
        System.out.println(q.peek());
    }
}
