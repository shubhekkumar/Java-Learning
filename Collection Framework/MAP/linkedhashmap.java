package MAP;
import java.util.LinkedHashMap;
import java.util.Map;
// it maintain order
public class linkedhashmap {
    public static void main(String[] args) {

        Map<Integer, String> employees = new LinkedHashMap<>();

        employees.put(101, "Sam");
        employees.put(102, "John");
        employees.put(103, "Alex");
        employees.put(104, "Rahul");

        System.out.println(employees);
    }
}