package SET;

import java.util.TreeSet;

public class treeset {
    public static void main(String[] args) {
        TreeSet <Integer> num = new TreeSet<>();
        num.add(100);
        num.add(300);
        num.add(200);
        num.add(400);
        num.add(500);
        num.add(300);
        num.add(500);
        System.out.println(num);
        System.out.println(num.first());
        System.out.println(num.last());
        System.out.println(num.higher(200));
        System.out.println(num.lower(500));




    }
}
