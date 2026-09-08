package groupby;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Employee {
    String name;
    String department;
    int salary;

    Employee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " - " + department + " - " + salary;
    }

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Sam", "IT", 50000),
                new Employee("John", "HR", 40000),
                new Employee("Alex", "IT", 70000),
                new Employee("Rahul", "HR", 45000),
                new Employee("Amit", "Sales", 35000)
        );
        Map<String, List<Employee>> groupedEmployees =
                employees.stream()
                        .collect(Collectors.groupingBy(e -> e.department));
        groupedEmployees.forEach((department, employeeList) -> {
            System.out.println(department + " -> " + employeeList);
        });

        System.out.println("group by salary");
        Map<Integer, List<Employee>> grouped =
                employees.stream()
                        .collect(Collectors.groupingBy(e -> e.salary));
        groupedEmployees.forEach((name, salary) -> {
            System.out.println(name + " -> " + salary);
        });

        System.out.println("groupingBy() + counting()");
        Map<String, Long> countByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                e -> e.department,
                                Collectors.counting()
                        ));
        System.out.println(countByDepartment);


    }
}
