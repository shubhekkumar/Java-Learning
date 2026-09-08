package MAP;

import java.util.Map;
import java.util.TreeMap;
// key is soted
public class Treemap {
    public static void main(String[] args) {

        Map<Integer, String> employees = new TreeMap<>();

        employees.put(104, "Rahul");
        employees.put(101, "Sam");
        employees.put(103, "Alex");
        employees.put(102, "John");

        System.out.println(employees);
    }
}