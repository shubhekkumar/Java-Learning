package comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee> {

    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public int compareTo(Employee other) {
        return this.salary - other.salary;
    }

    @Override
    public String toString() {
        return name + " - " + salary;
    }
}

public class comparable_example {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Sam", 50000));
        employees.add(new Employee("John", 30000));
        employees.add(new Employee("Alex", 70000));

        Collections.sort(employees);

        System.out.println(employees);
    }
}