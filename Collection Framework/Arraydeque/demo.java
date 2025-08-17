package Arraydeque;

import java.util.ArrayDeque;

public class demo {
    public static void main(String[] args) {
        ArrayDeque<Integer> arr =new  ArrayDeque<>();
        arr.offerLast(10);
        arr.offerLast(20);
        arr.offerFirst(10);
        arr.offerFirst(15);
        arr.forEach((x)-> System.out.println(x));
        System.out.println(arr);

    }
}
