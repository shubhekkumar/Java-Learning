package SET;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class Linkedhash {
    public static void main(String[] args) {
        LinkedHashSet<Integer> num= new LinkedHashSet<>();
        num.add(100);
        num.add(20);
        num.add(100);
        num.add(300);
        num.add(200);
        System.out.println(num);
        LinkedHashSet<String> str= new LinkedHashSet<>();
        str.add("shubhek");
        str.add("shubhek4");
        str.add("shubhek2");
        str.add("shubhek1");
        System.out.println(str);
    }
}
