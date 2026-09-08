package Arraylist;

import java.util.ArrayList;
import java.util.List;

public class example1 {
    public static void main(String[] args) {
        ArrayList<Integer> A1 = new ArrayList<>(20);
        A1.add(100);
        A1.add(200);
        A1.add(0,10);
        System.out.println(A1);
        ArrayList <Integer> A2 = new ArrayList<>(List.of(45,54,34,436,434,44));
        A1.set(1,300);
        A1.addAll(1,A2);
        System.out.println(A1);
//        System.out.println("Element at index 0 " + A1.get(0));
//        ArrayList<Integer> A2 = new ArrayList<>(List.of(20,40,50,60,70));
//        System.out.println(A2);
//        A2.add(12);
//        System.out.println(A2);
//        System.out.println(A2.contains(50));
//        System.out.println(A2.get(4));
//        System.out.println(A2.indexOf(70));
//        System.out.println(A2.set(4,80) +" \n"+ A2);
//        for (int i = 0; i < A2.size(); i++) {
//            System.out.println(A2.get(i));
//        }
//        System.out.println("Using For Each loop");
//        A2.forEach(System.out::println);
//        for (Integer i : A2) {
//            System.out.println(i);
//        }


    }
}
