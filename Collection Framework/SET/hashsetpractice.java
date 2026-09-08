package SET;

import java.util.HashMap;
import java.util.HashSet;

public class hashsetpractice {
    public static void main(String[] args) {
        HashSet<Integer> num= new HashSet<>()  ;
        num.add(100);
        num.add(20);
        num.add(100);
        num.add(100);
        num.add(300);
        num.add(200);
        System.out.println(num);
        HashSet<String> str= new HashSet<>();
        str.add("shubhek");
        str.add("shubhek4");
        str.add("shubhek2");
        str.add("shubhek1");
        System.out.println(str);
    }
}
