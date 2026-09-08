package prirotyqueue;
// Follows the fifo principle

import java.util.PriorityQueue;

public class example {
    public static void main(String[] args) {
        PriorityQueue<Integer> p = new PriorityQueue<>();
        p.add(10);
        p.add(20);
        p.add(30);
        p.add(103);
        p.add(230);
        p.add(330);
        p.add(1);
        System.out.println(p);
        System.out.println(p.peek());

        System.out.println(p);
        System.out.println("1st"+p.poll());
        System.out.println("2nd"+p.poll());
        p.clear();


    }
}
