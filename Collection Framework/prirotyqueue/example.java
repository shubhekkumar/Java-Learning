package prirotyqueue;

import java.util.PriorityQueue;

public class example {
    public static void main(String[] args) {
        PriorityQueue<Integer> p = new PriorityQueue<>();
        p.add(10);
        p.add(20);
        p.add(30);
        System.out.println(p);
        System.out.println(p.peek());
        p.clear();
        System.out.println(p);

    }
}
