package comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Sam", 50000));
        employees.add(new Employee("John", 30000));
        employees.add(new Employee("Alex", 70000));

        System.out.println("Original:");
        System.out.println(employees);

        Comparator<Employee> salaryComparator = new Comparator<Employee>() {

            @Override
            public int compare(Employee e1, Employee e2) {
                return e1.salary - e2.salary;
            }
        };

        Collections.sort(employees, salaryComparator);

        System.out.println("By Salary:");
        System.out.println(employees);
        System.out.println("Salary in descending order");
        employees.sort(
                Comparator.comparing((Employee e) -> e.salary).reversed()
        );
        System.out.println(employees);

        Comparator<Employee> nameComparator = new Comparator<Employee>() {

            @Override
            public int compare(Employee e1, Employee e2) {
                return e1.name.compareTo(e2.name);
            }
        };

        Collections.sort(employees, nameComparator);

        System.out.println("By Name:");
        System.out.println(employees);
    }
}