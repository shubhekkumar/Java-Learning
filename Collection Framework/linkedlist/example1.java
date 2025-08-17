package linkedlist;

import java.util.LinkedList;
import java.util.List;

public class example1 {
    public static void main(String[] args) {
        LinkedList<Integer> A1 = new LinkedList<>();
        A1.add(100);
        A1.add(200);
        System.out.println(A1);
        A1.set(1,300);
        System.out.println(A1);
        System.out.println("Element at index 0 " + A1.get(0));
        LinkedList<Integer> A2 = new LinkedList<>(List.of(20,40,50,60,70));
        System.out.println(A2);
        A2.add(12);
        System.out.println(A2);
        System.out.println(A2.contains(50));
        System.out.println(A2.get(4));
        System.out.println(A2.indexOf(70));
        System.out.println(A2.set(4,80) +" \n"+ A2);
        for (int i = 0; i < A2.size(); i++) {
            System.out.println(A2.get(i));
        }
        System.out.println("Using For Each loop");
        A2.forEach(System.out::println);
        System.out.println("Before Adding at 1st and last ");
        A2.addFirst(0);
        A2.addLast(100);
        for (Integer i : A2) {
            System.out.println(i);
        }
        System.out.println("peak" + A2.peek()); // 0
        System.out.println("poll" +A2.poll());// 0
        System.out.println(A2.contains(20));
//        A2.forEach(System.out::println);

    }
}
