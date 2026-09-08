package MAP;

import java.util.HashMap;
import java.util.Map;

public class Hashmap {
    public static void main(String[] args) {
        Map<Integer,String> employees = new HashMap<>();
        employees.put(101, "Sam");
        employees.put(102, "John");
        employees.put(103, "Alex");
        employees.put(104, "Rahul");
        System.out.println(employees);
        System.out.println(employees.get(103));
        employees.put(102, "Amit");
        System.out.println(employees);
        System.out.println(employees.containsKey(104));
        employees.remove(101);
        System.out.println(employees);
        employees.put(103, "Alexx");
        System.out.println(employees);
        for(Integer key: employees.keySet()){
            System.out.println(key + "->"+ employees.get(key));
        }
        for (String value : employees.values()){
            System.out.println(value);
        }

        for(Map.Entry<Integer,String> entry : employees.entrySet()){
            System.out.println(entry.getKey()+"->"+entry.getValue());
        }

        employees.forEach((key,value)->{
            System.out.println(key+"->"+value);
        });

    }
}
